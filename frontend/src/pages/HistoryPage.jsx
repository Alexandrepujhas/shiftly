import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import { timesheetService } from '../services/timesheetService';
import './HistoryPage.css';

const HistoryPage = () => {
  const [history, setHistory] = useState([]);
  const [loading, setLoading] = useState(true);
  const [page, setPage] = useState(1);
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  useEffect(() => {
    fetchHistory();
  }, [page]);

  const fetchHistory = async () => {
    try {
      setLoading(true);
      const response = await timesheetService.getHistory(page, 10);
      if (response.success) {
        setHistory(response.data);
      }
    } catch (error) {
      console.error('Erro ao carregar histórico:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const getPunchIcon = (type) => {
    const icons = {
      'ENTRY': '🟢',
      'EXIT': '🔴',
      'BREAK_START': '☕',
      'BREAK_END': '✅'
    };
    return icons[type] || '⏰';
  };

  const getPunchLabel = (type) => {
    const labels = {
      'ENTRY': 'Entrada',
      'EXIT': 'Saída',
      'BREAK_START': 'Início Intervalo',
      'BREAK_END': 'Fim Intervalo'
    };
    return labels[type] || type;
  };

  const getStatusBadge = (status) => {
    if (status === 'APPROVED') return <span className="badge success">✅ Aprovado</span>;
    if (status === 'PENDING') return <span className="badge warning">⏳ Pendente</span>;
    if (status === 'REJECTED') return <span className="badge danger">❌ Rejeitado</span>;
    return <span className="badge">{status}</span>;
  };

  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('pt-BR');
  };

  const formatTime = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleTimeString('pt-BR', { hour: '2-digit', minute: '2-digit' });
  };

  return (
    <div className="history-container">
      <header className="history-header">
        <div className="header-left">
          <button onClick={() => navigate('/dashboard')} className="btn-back">
            ← Voltar
          </button>
          <h1>📋 Histórico de Pontos</h1>
        </div>
        <div className="user-info">
          <span className="user-name">👤 {user?.name || 'Usuário'}</span>
          <button onClick={handleLogout} className="btn-logout">🚪 Sair</button>
        </div>
      </header>

      <main className="history-content">
        <div className="filters-section">
          <div className="filters">
            <input type="date" className="filter-input" placeholder="Data inicial" />
            <input type="date" className="filter-input" placeholder="Data final" />
            <select className="filter-select">
              <option value="">Todos os tipos</option>
              <option value="ENTRY">Entrada</option>
              <option value="EXIT">Saída</option>
              <option value="BREAK_START">Início Intervalo</option>
              <option value="BREAK_END">Fim Intervalo</option>
            </select>
            <button className="btn-filter">🔍 Filtrar</button>
            <button className="btn-export">📥 Exportar</button>
          </div>
        </div>

        {loading ? (
          <div className="loading">⏳ Carregando...</div>
        ) : (
          <div className="history-table-container">
            <table className="history-table">
              <thead>
                <tr>
                  <th>Data/Hora</th>
                  <th>Tipo</th>
                  <th>Localização</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {history.map((record, index) => (
                  <tr key={index}>
                    <td>
                      <div className="datetime">
                        <span className="date">{formatDate(record.timestamp)}</span>
                        <span className="time">{formatTime(record.timestamp)}</span>
                      </div>
                    </td>
                    <td>
                      <span className="punch-type">
                        {getPunchIcon(record.type)} {getPunchLabel(record.type)}
                      </span>
                    </td>
                    <td>
                      <span className="location">
                        📍 {record.location?.latitude?.toFixed(4)}, {record.location?.longitude?.toFixed(4)}
                      </span>
                    </td>
                    <td>{getStatusBadge(record.status)}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}

        <div className="pagination">
          <button 
            onClick={() => setPage(p => Math.max(1, p - 1))} 
            disabled={page === 1}
            className="btn-page"
          >
            ← Anterior
          </button>
          <span className="page-info">Página {page}</span>
          <button 
            onClick={() => setPage(p => p + 1)}
            className="btn-page"
          >
            Próxima →
          </button>
        </div>
      </main>
    </div>
  );
};

export default HistoryPage;






