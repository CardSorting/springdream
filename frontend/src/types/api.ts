export interface ProductImage {
  id: number;
  url: string;
  altText?: string;
}

export interface Product {
  id: number;
  title: string;
  description: string;
  price: number;
  slug: string;
  isMockup: boolean;
  categoryId: number;
  images: ProductImage[];
  createdAt: string;
  updatedAt: string;
}

export interface Category {
  id: number;
  name: string;
  description?: string;
  createdAt: string;
  updatedAt: string;
}

export interface ApiResponse<T> {
  data: T;
  message?: string;
}

export interface PaginatedResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
  first: boolean;
  last: boolean;
  numberOfElements: number;
  empty: boolean;
}