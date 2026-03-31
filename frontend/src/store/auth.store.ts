import { create } from "zustand"
import { User } from "@/types"

interface AuthStore {
  token: string | null
  user: User | null
  setAuth: (token: string, email: string, role: string) => void
  logout: () => void
  isAuthenticated: () => boolean
  isAdmin: () => boolean
  hydrate: () => void
}

export const useAuthStore = create<AuthStore>((set, get) => ({
  token: null,
  user: null,

  setAuth: (token: string, email: string, role: string) => {
    const user: User = {
      id: "",
      firstName: "",
      lastName: "",
      email,
      role: role as "CUSTOMER" | "ADMIN",
    }
    if (typeof window !== "undefined") {
      localStorage.setItem("token", token)
      localStorage.setItem("user", JSON.stringify(user))
    }
    set({ token, user })
  },

  logout: () => {
    if (typeof window !== "undefined") {
      localStorage.removeItem("token")
      localStorage.removeItem("user")
    }
    set({ token: null, user: null })
  },

  isAuthenticated: () => {
    return !!get().token
  },

  isAdmin: () => {
    return get().user?.role === "ADMIN"
  },

  hydrate: () => {
    if (typeof window !== "undefined") {
      const token = localStorage.getItem("token")
      const userStr = localStorage.getItem("user")
      if (token && userStr) {
        try {
          const user = JSON.parse(userStr) as User
          set({ token, user })
        } catch {
          localStorage.removeItem("token")
          localStorage.removeItem("user")
        }
      }
    }
  },
}))
