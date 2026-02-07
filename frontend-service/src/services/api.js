import axios from 'axios';

// API base URLs - use same origin as frontend (nginx will proxy to API Gateway)
const API_BASE_URL = window.location.origin + '/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add request interceptor to include auth token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = token;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Auth API
export const authAPI = {
  login: (credentials) => api.post('/auth/login', credentials),
  register: (userData) => api.post('/auth/register', userData),
  logout: () => api.post('/auth/logout'),
  validateToken: () => api.get('/auth/validate'),
};

// Order API
export const orderAPI = {
  createOrder: (orderData) => api.post('/orders', orderData),
  getOrderById: (id) => api.get(`/orders/${id}`),
  getAllOrders: () => api.get('/orders'),
  getOrdersByPlant: (plantId) => api.get(`/orders/plant/${plantId}`),
  getOrdersBySupplier: (supplierId) => api.get(`/orders/supplier/${supplierId}`),
  getOrdersByStatus: (status) => api.get(`/orders/status/${status}`),
  updateOrderStatus: (id, status) => api.put(`/orders/${id}/status`, null, { params: { status } }),
  deleteOrder: (id) => api.delete(`/orders/${id}`),
};

// Delivery API
export const deliveryAPI = {
  createDelivery: (deliveryData) => api.post('/deliveries', deliveryData),
  getDeliveryById: (id) => api.get(`/deliveries/${id}`),
  getAllDeliveries: () => api.get('/deliveries'),
  updateDeliveryStatus: (id, status) => api.put(`/deliveries/${id}/status`, null, { params: { status } }),
};

// Return Goods API
export const returnGoodsAPI = {
  createReturnGoods: (returnData) => api.post('/return-goods', returnData),
  getReturnGoodsById: (id) => api.get(`/return-goods/${id}`),
  getAllReturnGoods: () => api.get('/return-goods'),
  updateReturnGoodsStatus: (id, status) => api.put(`/return-goods/${id}/status`, null, { params: { status } }),
};

// Complaint API
export const complaintAPI = {
  createComplaint: (complaintData) => api.post('/complaints', complaintData),
  getComplaintById: (id) => api.get(`/complaints/${id}`),
  getAllComplaints: () => api.get('/complaints'),
  updateComplaintStatus: (id, status) => api.put(`/complaints/${id}/status`, null, { params: { status } }),
};

// Restaurant API
export const restaurantAPI = {
  createRestaurant: (restaurantData) => api.post('/api/restaurants', restaurantData),
  getRestaurantById: (id) => api.get(`/api/restaurants/${id}`),
  getAllRestaurants: () => api.get('/api/restaurants'),
  updateRestaurant: (id, restaurantData) => api.put(`/api/restaurants/${id}`, restaurantData),
  deleteRestaurant: (id) => api.delete(`/api/restaurants/${id}`),
};

// Supplier API
export const supplierAPI = {
  createSupplier: (supplierData) => api.post('/api/suppliers', supplierData),
  getSupplierById: (id) => api.get(`/api/suppliers/${id}`),
  getAllSuppliers: () => api.get('/api/suppliers'),
  updateSupplier: (id, supplierData) => api.put(`/api/suppliers/${id}`, supplierData),
  deleteSupplier: (id) => api.delete(`/api/suppliers/${id}`),
};

// Product API
export const productAPI = {
  createProduct: (productData) => api.post('/api/products', productData),
  getProductById: (id) => api.get(`/api/products/${id}`),
  getAllProducts: () => api.get('/api/products'),
  updateProduct: (id, productData) => api.put(`/api/products/${id}`, productData),
  deleteProduct: (id) => api.delete(`/api/products/${id}`),
};

export default api;

