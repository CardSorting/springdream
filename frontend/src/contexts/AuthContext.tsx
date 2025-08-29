'use client';

import React, { createContext, useContext, useState, useEffect } from 'react';
import { User, AuthResponse, LoginRequest, RegisterRequest } from '@/types/auth';
import { authApi, setAuthTokenHandlers } from '@/lib/api';

interface AuthContextType {
  user: User | null;
  accessToken: string | null;
  login: (credentials: LoginRequest) => Promise<void>;
  register: (userData: RegisterRequest) => Promise<void>;
  logout: () => Promise<void>;
  isLoading: boolean;
  refreshToken: () => Promise<void>;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<User | null>(null);
  const [accessToken, setAccessToken] = useState<string | null>(null);
  const [isLoading, setIsLoading] = useState(true);

  const refreshToken = async () => {
    try {
      const authData: AuthResponse = await authApi.refresh();
      const userData: User = {
        username: authData.username,
        email: authData.email,
        role: authData.role,
      };
      setAccessToken(authData.accessToken);
      setUser(userData);
    } catch (error) {
      setAccessToken(null);
      setUser(null);
      throw error;
    }
  };

  useEffect(() => {
    // Set up token handlers for axios interceptors
    setAuthTokenHandlers(
      () => accessToken,
      refreshToken
    );
  }, [accessToken]);

  useEffect(() => {
    // Try to refresh the token on app load (only run once)
    const initializeAuth = async () => {
      try {
        await refreshToken();
      } catch (error) {
        // No valid refresh token, user needs to log in
      } finally {
        setIsLoading(false);
      }
    };
    
    initializeAuth();
  }, []);

  const login = async (credentials: LoginRequest) => {
    try {
      const response: AuthResponse = await authApi.login(credentials);
      const userData: User = {
        username: response.username,
        email: response.email,
        role: response.role,
      };
      
      setAccessToken(response.accessToken);
      setUser(userData);
    } catch (error) {
      throw error;
    }
  };

  const register = async (userData: RegisterRequest) => {
    try {
      const response: AuthResponse = await authApi.register(userData);
      const user: User = {
        username: response.username,
        email: response.email,
        role: response.role,
      };
      
      setAccessToken(response.accessToken);
      setUser(user);
    } catch (error) {
      throw error;
    }
  };

  const logout = async () => {
    try {
      await authApi.logout();
    } catch (error) {
      // Ignore errors during logout
    } finally {
      setAccessToken(null);
      setUser(null);
    }
  };


  return (
    <AuthContext.Provider value={{ user, accessToken, login, register, logout, isLoading, refreshToken }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
};