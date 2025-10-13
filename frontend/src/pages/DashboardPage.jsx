import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import api from '../services/api';
import InstallPWA from '../components/InstallPWA';
import './DashboardPage.css';

const DashboardPage = () => {
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);
  const [punchLoading, setPunchLoading] = useState(false);
  const [message, setMessage] = useState('');
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  useEffect(() => {
    fetchStats();
  }, []);

  const fetchStats = async () => {
    try {
      const response = await api.get('/api/v1/dashboard/stats');
      if (response.data.success) {
        setStats(response.data.data);
      }
    } catch (error) {
      console.error('Erro ao carregar estatísticas:', error);
    } finally {
      setLoading(false);
    }
  };

  const getLocation = () => {
    return new Promise((resolve, reject) => {
      if (!navigator.geolocation) {
        reject(new Error('Geolocalização não suportada'));
        return;
      }
      
      const timeoutId = setTimeout(() => {
        reject(new Error('Timeout ao obter localização'));
      }, 5000); // 5 segundos de timeout
      
      navigator.geolocation.getCurrentPosition(
        (position) => {
          clearTimeout(timeoutId);
          resolve({
            latitude: position.coords.latitude,
            longitude: position.coords.longitude
          });
        },
        (error) => {
          clearTimeout(timeoutId);
          reject(error);
        },
        {
          enableHighAccuracy: false, // Mudado para false para ser mais rápido
          timeout: 5000,
          maximumAge: 30000 // Aceita localização com até 30 segundos de idade
        }
      );
    });
  };

  const handlePunch = async (punchType) => {
    setPunchLoading(true);
    setMessage('📍 Obtendo sua localização...');

    let location = null;

    try {
      // Tentar obter localização real
      location = await getLocation();
      setMessage('✅ Localização obtida! Registrando ponto...');
    } catch (error) {
      console.warn('Erro ao obter localização:', error);
      
      // Usar localização mock se falhar
      setMessage('⚠️ Usando localização padrão (GPS indisponível)...');
      location = {
        latitude: -23.5505, // São Paulo (padrão)
        longitude: -46.6333
      };
    }

    try {
      // Registrar ponto (com localização real ou mock)
      const response = await api.post('/api/v1/timesheet/punch', {
        punchType,
        location
      });

      if (response.data.success) {
        const typeLabels = {
          'ENTRY': 'Entrada',
          'EXIT': 'Saída',
          'BREAK_START': 'Início do Intervalo',
          'BREAK_END': 'Fim do Intervalo'
        };
        setMessage(`✅ ${typeLabels[punchType]} registrada com sucesso!`);
        // Atualizar estatísticas
        setTimeout(() => fetchStats(), 500);
      } else {
        setMessage(`❌ ${response.data.message}`);
      }
    } catch (error) {
      setMessage('❌ Erro ao registrar ponto. Verifique se o backend está rodando.');
      console.error('Erro:', error);
    } finally {
      setPunchLoading(false);
      // Limpar mensagem após 5 segundos
      setTimeout(() => setMessage(''), 5000);
    }
  };

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const getPunchTypeLabel = (type) => {
    const labels = {
      'ENTRY': { icon: '🟢', text: 'ENTRADA' },
      'EXIT': { icon: '🔴', text: 'SAÍDA' },
      'BREAK_START': { icon: '☕', text: 'INÍCIO INTERVALO' },
      'BREAK_END': { icon: '✅', text: 'FIM INTERVALO' }
    };
    return labels[type] || { icon: '', text: type };
  };

  if (loading) {
    return (
      <div className="dashboard-container">
        <div className="loading">⏳ Carregando...</div>
      </div>
    );
  }

  return (
    <div className="dashboard-container">
      <header className="dashboard-header">
        <h1>🏢 Shiftly Pro</h1>
        <div className="user-info">
          <span className="user-name">👤 {user?.name || 'Usuário'}</span>
          <button onClick={handleLogout} className="btn-logout">🚪 Sair</button>
        </div>
      </header>

      <nav className="quick-nav">
        <button onClick={() => navigate('/dashboard')} className="nav-btn active">
          🏠 Dashboard
        </button>
        <button onClick={() => navigate('/history')} className="nav-btn">
          📋 Histórico
        </button>
        <button onClick={() => navigate('/users')} className="nav-btn">
          👥 Usuários
        </button>
      </nav>

      <main className="dashboard-content">
        <h2>📊 Dashboard Geral</h2>
        
        <div className="stats-grid">
          <div className="stat-card">
            <div className="stat-value">{stats?.totalEmployees || 0}</div>
            <div className="stat-label">Total de Funcionários</div>
          </div>
          
          <div className="stat-card success">
            <div className="stat-value">{stats?.activeToday || 0}</div>
            <div className="stat-label">Ativos Hoje</div>
          </div>
          
          <div className="stat-card warning">
            <div className="stat-value">{stats?.onBreak || 0}</div>
            <div className="stat-label">Em Intervalo</div>
          </div>
          
          <div className="stat-card danger">
            <div className="stat-value">{stats?.absent || 0}</div>
            <div className="stat-label">Ausentes</div>
          </div>
        </div>

        {message && (
          <div className={`message-banner ${message.includes('✅') ? 'success' : message.includes('⚠️') ? 'warning' : 'error'}`}>
            {message}
          </div>
        )}

        <div className="section">
          <h3>⏰ Registrar Ponto</h3>
          <p className="section-subtitle">
            {navigator.geolocation 
              ? '📍 Localização será capturada automaticamente' 
              : '⚠️ Localização não disponível (será usado localização padrão)'}
          </p>
          <div className="punch-buttons">
            {['ENTRY', 'EXIT', 'BREAK_START', 'BREAK_END'].map((type) => {
              const label = getPunchTypeLabel(type);
              return (
                <button
                  key={type}
                  onClick={() => handlePunch(type)}
                  disabled={punchLoading}
                  className={`btn-punch ${type.toLowerCase().replace('_', '-')}`}
                >
                  {punchLoading ? '⏳' : label.icon} {label.text}
                </button>
              );
            })}
          </div>
        </div>

        <div className="section">
          <h3>📋 Atividade Recente</h3>
          <div className="activity-list">
            <div className="activity-item">
              <span className="activity-user">João Silva</span>
              <span className="activity-action">Entrada</span>
              <span className="activity-time">08:00</span>
            </div>
            <div className="activity-item">
              <span className="activity-user">Maria Santos</span>
              <span className="activity-action">Saída</span>
              <span className="activity-time">17:30</span>
            </div>
          </div>
        </div>
      </main>

      <InstallPWA />
    </div>
  );
};

export default DashboardPage;
