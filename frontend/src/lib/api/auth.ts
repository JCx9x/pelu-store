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

export async function requestPasswordReset(email: string): Promise<void> {
  await api.post("/auth/password/forgot", { email })
}

export async function resetPassword(token: string, newPassword: string): Promise<void> {
  await api.post("/auth/password/reset", { token, newPassword })
}

export async function verifyAccount(token: string): Promise<void> {
  await api.get("/auth/verify-email", { params: { token } })
}
