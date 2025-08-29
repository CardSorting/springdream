export interface User {
  username: string;
  email: string;
  role: string;
}

export interface AuthResponse {
  accessToken: string;
  username: string;
  email: string;
  role: string;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  email: string;
  password: string;
  firstName: string;
  lastName: string;
}