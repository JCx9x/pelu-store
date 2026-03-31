export interface Product {
  id: string
  name: string
  description: string
  slug: string
  price: number
  currency: string
  status: "ACTIVE" | "INACTIVE"
  categoryId: string
  imageUrls: string[]
  createdAt: string
}

export interface Category {
  id: string
  name: string
  description: string
  slug: string
  active: boolean
}

export interface CartItem {
  productId: string
  productName: string
  unitPrice: number
  quantity: number
  subtotal: number
}

export interface Cart {
  id: string
  userId: string
  items: CartItem[]
  total: number
}

export interface Order {
  id: string
  userId: string
  status: "PENDING" | "PAID" | "SHIPPED" | "DELIVERED" | "CANCELLED"
  total: number
  items: OrderItem[]
  shippingStreet: string
  shippingCity: string
  shippingPostalCode: string
  shippingCountry: string
  createdAt: string
}

export interface OrderItem {
  productId: string
  productName: string
  unitPrice: number
  quantity: number
  subtotal: number
}

export interface User {
  id: string
  firstName: string
  lastName: string
  email: string
  role: "CUSTOMER" | "ADMIN"
}

export interface LoginResponse {
  token: string
  email: string
  role: string
}
