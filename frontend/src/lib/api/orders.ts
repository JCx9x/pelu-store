import api from "@/lib/axios"
import { Order } from "@/types"

export async function createOrder(address: {
  street: string
  city: string
  postalCode: string
  country: string
}): Promise<Order> {
  const { data } = await api.post<Order>("/orders", {
    shippingStreet: address.street,
    shippingCity: address.city,
    shippingPostalCode: address.postalCode,
    shippingCountry: address.country,
  })
  return data
}

export async function getMyOrders(): Promise<Order[]> {
  const { data } = await api.get("/orders/my")
  return Array.isArray(data) ? (data as Order[]) : []
}

export async function getOrder(id: string): Promise<Order> {
  const { data } = await api.get<Order>(`/orders/${id}`)
  return data
}

export async function updateOrderStatus(id: string, status: string): Promise<Order> {
  const { data } = await api.put<Order>(`/orders/${id}/status`, { status })
  return data
}
