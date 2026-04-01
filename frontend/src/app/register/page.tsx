"use client"

import { FormEvent, useState } from "react"
import Link from "next/link"
import { useRouter } from "next/navigation"
import { register } from "@/lib/api/auth"
import { toast } from "@/components/ui/toast"

export default function RegisterPage() {
  const router = useRouter()

  const [firstName, setFirstName] = useState("")
  const [lastName, setLastName] = useState("")
  const [email, setEmail] = useState("")
  const [password, setPassword] = useState("")
  const [loading, setLoading] = useState(false)

  const onSubmit = async (e: FormEvent) => {
    e.preventDefault()
    setLoading(true)
    try {
      await register({ firstName, lastName, email, password })
      toast({ title: "Cuenta creada. Revisa tu email para verificarla", variant: "success" })
      router.push("/login")
    } catch {
      toast({ title: "No se pudo crear la cuenta", variant: "error" })
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="min-h-screen bg-surface-low flex items-center justify-center px-4 py-16">
      <div className="w-full max-w-md">
        {/* Header */}
        <div className="mb-10">
          <p className="text-xs font-semibold tracking-[0.18em] uppercase text-primary mb-3">Únete</p>
          <h1 className="font-serif text-4xl font-bold text-on-surface mb-2">Crear cuenta</h1>
          <p className="text-on-surface/50 text-sm">Regístrate para comprar y seguir tus pedidos.</p>
        </div>

        <form onSubmit={onSubmit} className="bg-surface-lowest shadow-editorial rounded-sm p-8 space-y-6">
          <div className="grid grid-cols-2 gap-5">
            <div>
              <label className="block text-xs font-semibold tracking-wider uppercase text-on-surface/50 mb-2">
                Nombre
              </label>
              <input
                required
                value={firstName}
                onChange={(e) => setFirstName(e.target.value)}
                className="w-full bg-transparent border-b border-outline-variant/60 px-0 py-2 text-on-surface outline-none focus:border-primary transition-colors placeholder:text-on-surface/30 text-sm"
                placeholder="Ana"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold tracking-wider uppercase text-on-surface/50 mb-2">
                Apellido
              </label>
              <input
                required
                value={lastName}
                onChange={(e) => setLastName(e.target.value)}
                className="w-full bg-transparent border-b border-outline-variant/60 px-0 py-2 text-on-surface outline-none focus:border-primary transition-colors placeholder:text-on-surface/30 text-sm"
                placeholder="García"
              />
            </div>
          </div>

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

          <div>
            <label className="block text-xs font-semibold tracking-wider uppercase text-on-surface/50 mb-2">
              Contraseña
            </label>
            <input
              type="password"
              required
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              className="w-full bg-transparent border-b border-outline-variant/60 px-0 py-2 text-on-surface outline-none focus:border-primary transition-colors placeholder:text-on-surface/30 text-sm"
              placeholder="••••••••"
            />
          </div>

          <button
            type="submit"
            disabled={loading}
            className="w-full bg-primary-gradient text-white py-3.5 font-semibold hover:opacity-90 disabled:opacity-50 transition-opacity rounded-sm text-sm mt-2"
          >
            {loading ? "Creando..." : "Crear cuenta"}
          </button>
        </form>

        <p className="text-sm text-on-surface/40 mt-6 text-center">
          ¿Ya tienes cuenta?{" "}
          <Link href="/login" className="text-primary font-semibold hover:opacity-75 transition-opacity">
            Inicia sesión
          </Link>
        </p>
      </div>
    </div>
  )
}
