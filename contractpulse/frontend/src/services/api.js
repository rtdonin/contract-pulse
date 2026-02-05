import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export const authService = {
  register: (data) => api.post('/auth/register', data),
  login: (data) => api.post('/auth/login', data),
};

export const opportunityService = {
  search: (params) => api.get('/opportunities/search', { params }),
  getById: (id) => api.get(`/opportunities/${id}`),
};

export const favoriteService = {
  getAll: () => api.get('/favorites'),
  add: (opportunityId, notes) => api.post('/favorites', { opportunityId, notes }),
  delete: (id) => api.delete(`/favorites/${id}`),
};

export default api;