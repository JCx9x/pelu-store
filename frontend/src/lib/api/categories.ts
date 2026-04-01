import api from "@/lib/axios"
import { Category } from "@/types"

export async function getCategories(): Promise<Category[]> {
  const { data } = await api.get("/categories")
  return Array.isArray(data) ? (data as Category[]) : []
}

export async function getCategory(id: string): Promise<Category> {
  const { data } = await api.get<Category>(`/categories/${id}`)
  return data
}

export async function createCategory(data: {
  name: string
  description?: string
  slug: string
}): Promise<Category> {
  const { data: response } = await api.post<Category>("/categories", data)
  return response
}

export async function deleteCategory(id: string): Promise<void> {
  await api.delete(`/categories/${id}`)
}
