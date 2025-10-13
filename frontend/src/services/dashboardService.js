import api from './api';

export const dashboardService = {
  getStats: async () => {
    const response = await api.get('/api/v1/dashboard/stats');
    return response.data;
  },

  getRecentActivity: async () => {
    const response = await api.get('/api/v1/dashboard/recent-activity');
    return response.data;
  },

  getAlerts: async () => {
    const response = await api.get('/api/v1/dashboard/alerts');
    return response.data;
  },
};






