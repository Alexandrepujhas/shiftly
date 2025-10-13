import api from './api';

export const timesheetService = {
  punch: async (punchType, location) => {
    const response = await api.post('/api/v1/timesheet/punch', {
      punchType,
      location
    });
    return response.data;
  },

  getHistory: async (page = 1, size = 10) => {
    const response = await api.get(`/api/v1/timesheet/history?page=${page}&size=${size}`);
    return response.data;
  },

  getStatus: async () => {
    const response = await api.get('/api/v1/timesheet/status');
    return response.data;
  },
};






