"use client"

import { useEffect, useState } from "react"
import Link from "next/link"
import { CheckCircle, XCircle, Loader2 } from "lucide-react"
import { verifyAccount } from "@/lib/api/auth"

export default function VerifyAccountPage() {
  const [status, setStatus] = useState<"loading" | "ok" | "error">("loading")

  useEffect(() => {
    if (typeof window === "undefined") return
    const token = new URLSearchParams(window.location.search).get("token") ?? ""

    if (!token) {
      setStatus("error")
      return
    }

    verifyAccount(token)
      .then(() => setStatus("ok"))
      .catch(() => setStatus("error"))
  }, [])

  return (
    <div className="min-h-screen bg-surface-low flex items-center justify-center px-4">
      <div className="bg-surface-lowest shadow-editorial rounded-sm p-10 max-w-md w-full text-center">

        {status === "loading" && (
          <div className="space-y-4">
            <Loader2 className="h-10 w-10 text-primary animate-spin mx-auto" />
            <p className="font-serif text-xl font-semibold text-on-surface">Verificando tu cuenta...</p>
          </div>
        )}

        {status === "ok" && (
          <div className="space-y-4">
            <CheckCircle className="h-12 w-12 text-primary mx-auto" />
            <h1 className="font-serif text-2xl font-bold text-on-surface">Cuenta verificada</h1>
            <p className="text-on-surface/50 text-sm">Tu cuenta ha sido verificada correctamente. Ya puedes iniciar sesión.</p>
            <Link
              href="/login"
              className="inline-block bg-primary-gradient text-white px-8 py-3 rounded-sm font-semibold text-sm hover:opacity-90 transition-opacity mt-2"
            >
              Iniciar sesión
            </Link>
          </div>
        )}

        {status === "error" && (
          <div className="space-y-4">
            <XCircle className="h-12 w-12 text-error mx-auto" />
            <h1 className="font-serif text-2xl font-bold text-on-surface">Enlace inválido</h1>
            <p className="text-on-surface/50 text-sm">El enlace de verificación no es válido o ha expirado (caduca en 24 horas).</p>
            <Link
              href="/register"
              className="inline-block text-sm font-semibold text-primary hover:opacity-75 transition-opacity"
            >
              Volver al registro
            </Link>
          </div>
        )}

      </div>
    </div>
  )
}
