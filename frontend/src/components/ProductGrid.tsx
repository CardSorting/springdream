'use client';

import { useEffect, useState } from 'react';
import { Product, Category, PaginatedResponse } from '@/types/api';
import { productApi, categoryApi } from '@/lib/api';
import ProductCard from './ProductCard';

export default function ProductGrid() {
  const [products, setProducts] = useState<Product[]>([]);
  const [categories, setCategories] = useState<Category[]>([]);
  const [selectedCategory, setSelectedCategory] = useState<number | null>(null);
  const [selectedProductType, setSelectedProductType] = useState<'all' | 'mockups' | 'regular'>('all');
  const [searchQuery, setSearchQuery] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [pagination, setPagination] = useState({
    page: 0,
    totalPages: 0,
    totalElements: 0
  });

  const fetchProducts = async (page = 0, categoryId?: number, query?: string, productType: 'all' | 'mockups' | 'regular' = selectedProductType) => {
    setLoading(true);
    setError(null);
    
    try {
      let response: PaginatedResponse<Product>;
      
      if (query && query.trim()) {
        // Search doesn't filter by type - we'll filter client-side if needed
        response = await productApi.searchProducts(query.trim(), page);
      } else if (categoryId) {
        // Category with type filtering
        if (productType === 'mockups') {
          response = await productApi.getMockupsByCategory(categoryId, page);
        } else if (productType === 'regular') {
          response = await productApi.getRegularProductsByCategory(categoryId, page);
        } else {
          response = await productApi.getProductsByCategory(categoryId, page);
        }
      } else {
        // All products with type filtering
        if (productType === 'mockups') {
          response = await productApi.getMockupProducts(page);
        } else if (productType === 'regular') {
          response = await productApi.getRegularProducts(page);
        } else {
          response = await productApi.getAllProducts(page);
        }
      }
      
      setProducts(response.content);
      setPagination({
        page: response.number,
        totalPages: response.totalPages,
        totalElements: response.totalElements
      });
    } catch (err) {
      setError('Failed to fetch products');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const fetchCategories = async () => {
    try {
      const categoriesData = await categoryApi.getAllCategories();
      setCategories(categoriesData);
    } catch (err) {
      console.error('Failed to fetch categories:', err);
    }
  };

  useEffect(() => {
    fetchCategories();
    fetchProducts();
  }, []);

  const handleCategoryChange = (categoryId: number | null) => {
    setSelectedCategory(categoryId);
    setSearchQuery('');
    fetchProducts(0, categoryId || undefined, undefined, selectedProductType);
  };

  const handleProductTypeChange = (productType: 'all' | 'mockups' | 'regular') => {
    setSelectedProductType(productType);
    setSearchQuery('');
    fetchProducts(0, selectedCategory || undefined, undefined, productType);
  };

  const handleSearch = (query: string) => {
    setSearchQuery(query);
    setSelectedCategory(null);
    if (query.trim()) {
      fetchProducts(0, undefined, query, selectedProductType);
    } else {
      fetchProducts(0, undefined, undefined, selectedProductType);
    }
  };

  const handlePageChange = (newPage: number) => {
    fetchProducts(newPage, selectedCategory || undefined, searchQuery || undefined, selectedProductType);
  };

  if (error) {
    return (
      <div className="container mx-auto px-4 py-8">
        <div className="text-center text-red-600">
          <p>{error}</p>
          <button 
            onClick={() => fetchProducts()}
            className="mt-4 bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600"
          >
            Retry
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-900 mb-6">Products</h1>
        
        {/* Search */}
        <div className="mb-6">
          <input
            type="text"
            placeholder="Search products..."
            value={searchQuery}
            onChange={(e) => handleSearch(e.target.value)}
            className="w-full max-w-md px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
          />
        </div>

        {/* Category Filter */}
        <div className="mb-6">
          <h3 className="text-sm font-medium text-gray-700 mb-2">Categories</h3>
          <div className="flex flex-wrap gap-2">
            <button
              onClick={() => handleCategoryChange(null)}
              className={`px-4 py-2 rounded-lg ${
                selectedCategory === null
                  ? 'bg-blue-500 text-white'
                  : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
              }`}
            >
              All Categories
            </button>
            {categories.map((category) => (
              <button
                key={category.id}
                onClick={() => handleCategoryChange(category.id)}
                className={`px-4 py-2 rounded-lg ${
                  selectedCategory === category.id
                    ? 'bg-blue-500 text-white'
                    : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
                }`}
              >
                {category.name}
              </button>
            ))}
          </div>
        </div>

        {/* Product Type Filter */}
        <div className="mb-6">
          <h3 className="text-sm font-medium text-gray-700 mb-2">Product Type</h3>
          <div className="flex flex-wrap gap-2">
            <button
              onClick={() => handleProductTypeChange('all')}
              className={`px-4 py-2 rounded-lg ${
                selectedProductType === 'all'
                  ? 'bg-green-500 text-white'
                  : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
              }`}
            >
              All Products
            </button>
            <button
              onClick={() => handleProductTypeChange('mockups')}
              className={`px-4 py-2 rounded-lg ${
                selectedProductType === 'mockups'
                  ? 'bg-green-500 text-white'
                  : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
              }`}
            >
              Mockups Only
            </button>
            <button
              onClick={() => handleProductTypeChange('regular')}
              className={`px-4 py-2 rounded-lg ${
                selectedProductType === 'regular'
                  ? 'bg-green-500 text-white'
                  : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
              }`}
            >
              Regular Products
            </button>
          </div>
        </div>
      </div>

      {loading ? (
        <div className="text-center py-8">
          <div className="inline-block animate-spin rounded-full h-8 w-8 border-b-2 border-blue-500"></div>
          <p className="mt-2 text-gray-600">Loading products...</p>
        </div>
      ) : products.length === 0 ? (
        <div className="text-center py-8 text-gray-600">
          No products found.
        </div>
      ) : (
        <>
          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
            {products.map((product) => (
              <ProductCard key={product.id} product={product} />
            ))}
          </div>

          {/* Pagination */}
          {pagination.totalPages > 1 && (
            <div className="flex justify-center items-center space-x-2 mt-8">
              <button
                onClick={() => handlePageChange(pagination.page - 1)}
                disabled={pagination.page === 0}
                className="px-4 py-2 bg-gray-200 text-gray-700 rounded disabled:opacity-50 disabled:cursor-not-allowed hover:bg-gray-300"
              >
                Previous
              </button>
              
              <span className="px-4 py-2 text-gray-700">
                Page {pagination.page + 1} of {pagination.totalPages}
              </span>
              
              <button
                onClick={() => handlePageChange(pagination.page + 1)}
                disabled={pagination.page >= pagination.totalPages - 1}
                className="px-4 py-2 bg-gray-200 text-gray-700 rounded disabled:opacity-50 disabled:cursor-not-allowed hover:bg-gray-300"
              >
                Next
              </button>
            </div>
          )}

        </>
      )}
    </div>
  );
}