import api from "@/lib/axios"
import { Product } from "@/types"

export async function getProducts(): Promise<Product[]> {
  const { data } = await api.get("/products")
  return Array.isArray(data) ? (data as Product[]) : []
}

export async function getProduct(id: string): Promise<Product> {
  const { data } = await api.get<Product>(`/products/${id}`)
  return data
}

export async function getProductBySlug(slug: string): Promise<Product> {
  const { data } = await api.get<Product>(`/products/slug/${slug}`)
  return data
}

export async function getProductsByCategory(categoryId: string): Promise<Product[]> {
  const { data } = await api.get(`/products/category/${categoryId}`)
  return Array.isArray(data) ? (data as Product[]) : []
}

export async function createProduct(data: Partial<Product>): Promise<Product> {
  const { data: response } = await api.post<Product>("/products", data)
  return response
}

export async function updateProduct(id: string, data: Partial<Product>): Promise<Product> {
  const { data: response } = await api.put<Product>(`/products/${id}`, data)
  return response
}

export async function deleteProduct(id: string): Promise<void> {
  await api.delete(`/products/${id}`)
}
