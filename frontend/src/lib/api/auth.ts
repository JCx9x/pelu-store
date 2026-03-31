import api from "@/lib/axios"
import { LoginResponse, User } from "@/types"

export async function login(email: string, password: string): Promise<LoginResponse> {
  const { data } = await api.post<LoginResponse>("/auth/login", { email, password })
  return data
}

export async function register(data: {
  firstName: string
  lastName: string
  email: string
  password: string
}): Promise<User> {
  const { data: response } = await api.post<User>("/auth/register", data)
  return response
}
