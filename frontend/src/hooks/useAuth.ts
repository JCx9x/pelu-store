"use client"

import { useAuthStore } from "@/store/auth.store"

export function useAuth() {
  const { token, user, setAuth, logout, isAuthenticated, isAdmin, hydrate } = useAuthStore()

  return {
    token,
    user,
    setAuth,
    logout,
    isAuthenticated: isAuthenticated(),
    isAdmin: isAdmin(),
    hydrate,
  }
}
