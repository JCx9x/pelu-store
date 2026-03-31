"use client"

import { FormEvent, useState } from "react"
import Link from "next/link"
import { useRouter } from "next/navigation"
import { login } from "@/lib/api/auth"
import { useAuthStore } from "@/store/auth.store"
import { toast } from "@/components/ui/toast"

export default function LoginPage() {
  const router = useRouter()
  const setAuth = useAuthStore((s) => s.setAuth)

  const [email, setEmail] = useState("")
  const [password, setPassword] = useState("")
  const [loading, setLoading] = useState(false)

  const onSubmit = async (e: FormEvent) => {
    e.preventDefault()
    setLoading(true)
    try {
      const response = await login(email, password)
      setAuth(response.token, response.email, response.role)
      toast({ title: "Sesión iniciada", variant: "success" })
      router.push("/")
    } catch {
      toast({ title: "Credenciales inválidas", variant: "error" })
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="max-w-md mx-auto px-4 py-14">
      <h1 className="text-3xl font-bold text-stone-800 mb-2">Iniciar sesión</h1>
      <p className="text-stone-500 mb-8">Accede a tu cuenta para comprar y gestionar tus pedidos.</p>

      <form onSubmit={onSubmit} className="space-y-4 bg-white border border-stone-200 rounded-2xl p-6">
        <div>
          <label className="block text-sm text-stone-700 mb-1">Email</label>
          <input
            type="email"
            required
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            className="w-full rounded-lg border border-stone-300 px-3 py-2 outline-none focus:ring-2 focus:ring-primary-300"
          />
        </div>
        <div>
          <label className="block text-sm text-stone-700 mb-1">Contraseña</label>
          <input
            type="password"
            required
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            className="w-full rounded-lg border border-stone-300 px-3 py-2 outline-none focus:ring-2 focus:ring-primary-300"
          />
        </div>
        <button
          type="submit"
          disabled={loading}
          className="w-full rounded-full bg-primary-500 text-white py-2.5 font-medium hover:bg-primary-600 disabled:opacity-60"
        >
          {loading ? "Entrando..." : "Entrar"}
        </button>
      </form>

      <p className="text-sm text-stone-500 mt-4">
        ¿No tienes cuenta? <Link href="/register" className="text-primary-600 hover:underline">Regístrate</Link>
      </p>
    </div>
  )
}
