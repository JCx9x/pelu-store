import api from "@/lib/axios"
import { Cart } from "@/types"

export async function getCart(): Promise<Cart> {
  const { data } = await api.get<Cart>("/carts/my")
  return data
}

export async function addToCart(productId: string, quantity: number): Promise<Cart> {
  const { data } = await api.post<Cart>("/carts/my/items", { productId, quantity })
  return data
}

export async function updateCartItem(productId: string, quantity: number): Promise<Cart> {
  const { data } = await api.put<Cart>(`/carts/my/items/${productId}`, { quantity })
  return data
}

export async function removeCartItem(productId: string): Promise<Cart> {
  const { data } = await api.delete<Cart>(`/carts/my/items/${productId}`)
  return data
}

export async function clearCart(): Promise<void> {
  await api.delete("/carts/my")
}
