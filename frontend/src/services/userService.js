import api from './api';

export const userService = {
  getAll: async (page = 1, size = 10) => {
    const response = await api.get(`/api/v1/users?page=${page}&size=${size}`);
    return response.data;
  },

  getById: async (id) => {
    const response = await api.get(`/api/v1/users/${id}`);
    return response.data;
  },

  create: async (userData) => {
    const response = await api.post('/api/v1/users', userData);
    return response.data;
  },

  update: async (id, userData) => {
    const response = await api.put(`/api/v1/users/${id}`, userData);
    return response.data;
  },

  delete: async (id) => {
    const response = await api.delete(`/api/v1/users/${id}`);
    return response.data;
  },
};






