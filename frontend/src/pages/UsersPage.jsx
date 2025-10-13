import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import { userService } from '../services/userService';
import './UsersPage.css';

const UsersPage = () => {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showModal, setShowModal] = useState(false);
  const [editingUser, setEditingUser] = useState(null);
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    role: 'EMPLOYEE',
    department: '',
    phone: ''
  });
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  useEffect(() => {
    fetchUsers();
  }, []);

  const fetchUsers = async () => {
    try {
      setLoading(true);
      const response = await userService.getAll();
      if (response.success) {
        setUsers(response.data);
      }
    } catch (error) {
      console.error('Erro ao carregar usuários:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const handleOpenModal = (user = null) => {
    if (user) {
      setEditingUser(user);
      setFormData({
        name: user.name,
        email: user.email,
        role: user.role,
        department: user.department || '',
        phone: user.phone || ''
      });
    } else {
      setEditingUser(null);
      setFormData({
        name: '',
        email: '',
        role: 'EMPLOYEE',
        department: '',
        phone: ''
      });
    }
    setShowModal(true);
  };

  const handleCloseModal = () => {
    setShowModal(false);
    setEditingUser(null);
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingUser) {
        await userService.update(editingUser.id, formData);
        alert('✅ Usuário atualizado com sucesso!');
      } else {
        await userService.create(formData);
        alert('✅ Usuário criado com sucesso!');
      }
      handleCloseModal();
      fetchUsers();
    } catch (error) {
      alert('❌ Erro ao salvar usuário');
      console.error(error);
    }
  };

  const handleDelete = async (userId, userName) => {
    if (window.confirm(`Tem certeza que deseja excluir ${userName}?`)) {
      try {
        await userService.delete(userId);
        alert('✅ Usuário excluído com sucesso!');
        fetchUsers();
      } catch (error) {
        alert('❌ Erro ao excluir usuário');
        console.error(error);
      }
    }
  };

  const getRoleBadge = (role) => {
    const badges = {
      'ADMIN': <span className="badge admin">👑 Admin</span>,
      'MANAGER': <span className="badge manager">👔 Gerente</span>,
      'EMPLOYEE': <span className="badge employee">👤 Funcionário</span>
    };
    return badges[role] || <span className="badge">{role}</span>;
  };

  return (
    <div className="users-container">
      <header className="users-header">
        <div className="header-left">
          <button onClick={() => navigate('/dashboard')} className="btn-back">
            ← Voltar
          </button>
          <h1>👥 Gestão de Usuários</h1>
        </div>
        <div className="user-info">
          <span className="user-name">👤 {user?.name || 'Usuário'}</span>
          <button onClick={handleLogout} className="btn-logout">🚪 Sair</button>
        </div>
      </header>

      <main className="users-content">
        <div className="actions-bar">
          <div className="search-box">
            <input type="text" placeholder="🔍 Buscar usuário..." className="search-input" />
          </div>
          <button onClick={() => handleOpenModal()} className="btn-add">
            ➕ Novo Usuário
          </button>
        </div>

        {loading ? (
          <div className="loading">⏳ Carregando...</div>
        ) : (
          <div className="users-grid">
            {users.map((u) => (
              <div key={u.id} className="user-card">
                <div className="user-avatar">
                  {u.name.charAt(0).toUpperCase()}
                </div>
                <div className="user-details">
                  <h3>{u.name}</h3>
                  <p className="user-email">📧 {u.email}</p>
                  {u.department && <p className="user-dept">🏢 {u.department}</p>}
                  <div className="user-role">{getRoleBadge(u.role)}</div>
                </div>
                <div className="user-actions">
                  <button 
                    onClick={() => handleOpenModal(u)} 
                    className="btn-edit"
                    title="Editar"
                  >
                    ✏️
                  </button>
                  <button 
                    onClick={() => handleDelete(u.id, u.name)} 
                    className="btn-delete"
                    title="Excluir"
                  >
                    🗑️
                  </button>
                </div>
              </div>
            ))}
          </div>
        )}
      </main>

      {/* Modal */}
      {showModal && (
        <div className="modal-overlay" onClick={handleCloseModal}>
          <div className="modal-content" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header">
              <h2>{editingUser ? '✏️ Editar Usuário' : '➕ Novo Usuário'}</h2>
              <button onClick={handleCloseModal} className="btn-close">✕</button>
            </div>
            <form onSubmit={handleSubmit} className="modal-form">
              <div className="form-group">
                <label>Nome Completo *</label>
                <input
                  type="text"
                  name="name"
                  value={formData.name}
                  onChange={handleInputChange}
                  required
                  placeholder="João Silva"
                />
              </div>
              
              <div className="form-group">
                <label>Email *</label>
                <input
                  type="email"
                  name="email"
                  value={formData.email}
                  onChange={handleInputChange}
                  required
                  placeholder="joao@shiftly.com"
                />
              </div>
              
              <div className="form-group">
                <label>Cargo *</label>
                <select name="role" value={formData.role} onChange={handleInputChange} required>
                  <option value="EMPLOYEE">Funcionário</option>
                  <option value="MANAGER">Gerente</option>
                  <option value="ADMIN">Administrador</option>
                </select>
              </div>
              
              <div className="form-group">
                <label>Departamento</label>
                <input
                  type="text"
                  name="department"
                  value={formData.department}
                  onChange={handleInputChange}
                  placeholder="TI, RH, Vendas..."
                />
              </div>
              
              <div className="form-group">
                <label>Telefone</label>
                <input
                  type="tel"
                  name="phone"
                  value={formData.phone}
                  onChange={handleInputChange}
                  placeholder="(11) 98765-4321"
                />
              </div>
              
              <div className="modal-actions">
                <button type="button" onClick={handleCloseModal} className="btn-cancel">
                  Cancelar
                </button>
                <button type="submit" className="btn-save">
                  {editingUser ? 'Atualizar' : 'Criar'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default UsersPage;






