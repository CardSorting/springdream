import axios from 'axios';
import { Product, Category, PaginatedResponse } from '@/types/api';

const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api';

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const productApi = {
  getAllProducts: async (page = 0, size = 10, sortBy = 'id', sortDir = 'asc') => {
    const response = await apiClient.get<PaginatedResponse<Product>>(`/products?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },

  getMockupProducts: async (page = 0, size = 10, sortBy = 'id', sortDir = 'asc') => {
    const response = await apiClient.get<PaginatedResponse<Product>>(`/products/mockups?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },

  getRegularProducts: async (page = 0, size = 10, sortBy = 'id', sortDir = 'asc') => {
    const response = await apiClient.get<PaginatedResponse<Product>>(`/products/regular?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },

  getProductById: async (id: number) => {
    const response = await apiClient.get<Product>(`/products/${id}`);
    return response.data;
  },

  getProductBySlug: async (slug: string) => {
    const response = await apiClient.get<Product>(`/products/slug/${slug}`);
    return response.data;
  },

  searchProducts: async (query: string, page = 0, size = 10, sortBy = 'id', sortDir = 'asc') => {
    const response = await apiClient.get<PaginatedResponse<Product>>(`/products/search?title=${encodeURIComponent(query)}&page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },

  getProductsByCategory: async (categoryId: number, page = 0, size = 10, sortBy = 'id', sortDir = 'asc') => {
    const response = await apiClient.get<PaginatedResponse<Product>>(`/products/category/${categoryId}?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },

  getMockupsByCategory: async (categoryId: number, page = 0, size = 10, sortBy = 'id', sortDir = 'asc') => {
    const response = await apiClient.get<PaginatedResponse<Product>>(`/products/category/${categoryId}/mockups?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },

  getRegularProductsByCategory: async (categoryId: number, page = 0, size = 10, sortBy = 'id', sortDir = 'asc') => {
    const response = await apiClient.get<PaginatedResponse<Product>>(`/products/category/${categoryId}/regular?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },
};

export const categoryApi = {
  getAllCategories: async () => {
    const response = await apiClient.get<Category[]>('/categories');
    return response.data;
  },

  getCategoryById: async (id: number) => {
    const response = await apiClient.get<Category>(`/categories/${id}`);
    return response.data;
  },
};