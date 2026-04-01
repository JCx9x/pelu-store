"use client"

import { FormEvent, useState } from "react"
import Link from "next/link"
import { ArrowLeft, Mail, CheckCircle } from "lucide-react"
import { requestPasswordReset } from "@/lib/api/auth"
import { toast } from "@/components/ui/toast"

export default function ForgotPasswordPage() {
  const [email, setEmail] = useState("")
  const [loading, setLoading] = useState(false)
  const [sent, setSent] = useState(false)

  const onSubmit = async (e: FormEvent) => {
    e.preventDefault()
    setLoading(true)
    try {
      await requestPasswordReset(email)
      setSent(true)
    } catch {
      toast({ title: "No se pudo procesar la solicitud", variant: "error" })
    } finally {
      setLoading(false)
    }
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

        {sent ? (
          <div className="bg-surface-lowest shadow-editorial rounded-sm p-8 text-center space-y-4">
            <div className="flex justify-center">
              <CheckCircle className="h-12 w-12 text-primary" />
            </div>
            <h1 className="font-serif text-2xl font-bold text-on-surface">Revisa tu correo</h1>
            <p className="text-on-surface/50 text-sm leading-relaxed">
              Si existe una cuenta con <span className="font-semibold text-on-surface">{email}</span>, recibirás un enlace para restablecer tu contraseña en los próximos minutos.
            </p>
            <p className="text-xs text-on-surface/30">El enlace expira en 30 minutos.</p>
          </div>
        ) : (
          <>
            <div className="mb-10">
              <p className="text-xs font-semibold tracking-[0.18em] uppercase text-primary mb-3">Seguridad</p>
              <h1 className="font-serif text-4xl font-bold text-on-surface mb-2">Recuperar contraseña</h1>
              <p className="text-on-surface/50 text-sm">Introduce tu email y te enviaremos un enlace para cambiarla.</p>
            </div>

            <form onSubmit={onSubmit} className="bg-surface-lowest shadow-editorial rounded-sm p-8 space-y-6">
              <div>
                <label className="block text-xs font-semibold tracking-wider uppercase text-on-surface/50 mb-2">
                  Email
                </label>
                <input
                  type="email"
                  required
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  className="w-full bg-transparent border-b border-outline-variant/60 px-0 py-2 text-on-surface outline-none focus:border-primary transition-colors placeholder:text-on-surface/30 text-sm"
                  placeholder="tucorreo@ejemplo.com"
                />
              </div>

              <button
                type="submit"
                disabled={loading}
                className="w-full bg-primary-gradient text-white py-3.5 font-semibold hover:opacity-90 disabled:opacity-50 transition-opacity rounded-sm text-sm"
              >
                {loading ? "Enviando..." : "Enviar enlace de recuperación"}
              </button>
            </form>
          </>
        )}
      </div>
    </div>
  )
}
