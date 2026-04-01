"use client"

import { FormEvent, useEffect, useState } from "react"
import Link from "next/link"
import { ArrowLeft } from "lucide-react"
import { useRouter } from "next/navigation"
import { resetPassword } from "@/lib/api/auth"
import { toast } from "@/components/ui/toast"

export default function ResetPasswordPage() {
  const router = useRouter()
  const [token, setToken] = useState("")
  const [password, setPassword] = useState("")
  const [confirm, setConfirm] = useState("")
  const [loading, setLoading] = useState(false)

  useEffect(() => {
    if (typeof window === "undefined") return
    const value = new URLSearchParams(window.location.search).get("token") ?? ""
    setToken(value)
  }, [])

  const onSubmit = async (e: FormEvent) => {
    e.preventDefault()

    if (!token) {
      toast({ title: "Enlace inválido o expirado", variant: "error" })
      return
    }
    if (password !== confirm) {
      toast({ title: "Las contraseñas no coinciden", variant: "error" })
      return
    }

    setLoading(true)
    try {
      await resetPassword(token, password)
      toast({ title: "Contraseña actualizada correctamente", variant: "success" })
      router.push("/login")
    } catch {
      toast({ title: "El enlace no es válido o ha expirado", variant: "error" })
    } finally {
      setLoading(false)
    }
  }

  if (!token && typeof window !== "undefined") {
    return (
      <div className="min-h-screen bg-surface-low flex items-center justify-center px-4">
        <div className="bg-surface-lowest shadow-editorial rounded-sm p-8 max-w-md w-full text-center space-y-4">
          <h1 className="font-serif text-2xl font-bold text-on-surface">Enlace inválido</h1>
          <p className="text-on-surface/50 text-sm">Este enlace de recuperación no es válido o ha expirado.</p>
          <Link href="/forgot-password" className="inline-block text-sm font-semibold text-primary hover:opacity-75 transition-opacity">
            Solicitar un nuevo enlace
          </Link>
        </div>
      </div>
    )
  }

  return (
    <div className="min-h-screen bg-surface-low flex items-center justify-center px-4 py-16">
      <div className="w-full max-w-md">

        <Link
          href="/login"
          className="inline-flex items-center gap-2 text-on-surface/50 hover:text-primary text-sm font-medium mb-10 transition-colors"
        >
          <ArrowLeft className="h-4 w-4" /> Volver al inicio de sesión
        </Link>

        <div className="mb-10">
          <p className="text-xs font-semibold tracking-[0.18em] uppercase text-primary mb-3">Seguridad</p>
          <h1 className="font-serif text-4xl font-bold text-on-surface mb-2">Nueva contraseña</h1>
          <p className="text-on-surface/50 text-sm">Define una nueva contraseña para tu cuenta. Mínimo 8 caracteres.</p>
        </div>

        <form onSubmit={onSubmit} className="bg-surface-lowest shadow-editorial rounded-sm p-8 space-y-6">
          <div>
            <label className="block text-xs font-semibold tracking-wider uppercase text-on-surface/50 mb-2">
              Nueva contraseña
            </label>
            <input
              type="password"
              minLength={8}
              required
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              className="w-full bg-transparent border-b border-outline-variant/60 px-0 py-2 text-on-surface outline-none focus:border-primary transition-colors placeholder:text-on-surface/30 text-sm"
              placeholder="Mínimo 8 caracteres"
            />
          </div>

          <div>
            <label className="block text-xs font-semibold tracking-wider uppercase text-on-surface/50 mb-2">
              Confirmar contraseña
            </label>
            <input
              type="password"
              minLength={8}
              required
              value={confirm}
              onChange={(e) => setConfirm(e.target.value)}
              className="w-full bg-transparent border-b border-outline-variant/60 px-0 py-2 text-on-surface outline-none focus:border-primary transition-colors placeholder:text-on-surface/30 text-sm"
              placeholder="Repite la contraseña"
            />
          </div>

          <button
            type="submit"
            disabled={loading}
            className="w-full bg-primary-gradient text-white py-3.5 font-semibold hover:opacity-90 disabled:opacity-50 transition-opacity rounded-sm text-sm"
          >
            {loading ? "Guardando..." : "Guardar nueva contraseña"}
          </button>
        </form>
      </div>
    </div>
  )
}
