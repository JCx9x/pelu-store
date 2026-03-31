"use client"

import { useEffect, useState } from "react"
import Link from "next/link"
import { useRouter } from "next/navigation"
import { Scissors, ShoppingCart, Menu, X, User, LogOut, Package, Settings } from "lucide-react"
import { useAuthStore } from "@/store/auth.store"
import { useCartStore } from "@/store/cart.store"

export function Navbar() {
  const [menuOpen, setMenuOpen] = useState(false)
  const router = useRouter()
  const { isAuthenticated, isAdmin, logout, hydrate } = useAuthStore()
  const itemCount = useCartStore((s) => s.itemCount)

  useEffect(() => { hydrate() }, [hydrate])

  const handleLogout = () => {
    logout()
    router.push("/")
    setMenuOpen(false)
  }

  const authenticated = isAuthenticated()
  const admin = isAdmin()

  return (
    <nav className="sticky top-0 z-40 w-full bg-white/95 backdrop-blur border-b border-stone-100 shadow-sm">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex h-16 items-center justify-between">

          {/* Logo */}
          <Link href="/" className="flex items-center gap-2 font-bold text-xl text-primary-600">
            <Scissors className="h-6 w-6" />
            PeluStore
          </Link>

          {/* Desktop nav */}
          <div className="hidden md:flex items-center gap-6">
            <Link href="/" className="text-sm text-stone-600 hover:text-primary-500 transition-colors">Inicio</Link>
            <Link href="/products" className="text-sm text-stone-600 hover:text-primary-500 transition-colors">Productos</Link>
            {admin && (
              <Link href="/admin" className="text-sm text-stone-600 hover:text-primary-500 transition-colors flex items-center gap-1">
                <Settings className="h-4 w-4" /> Admin
              </Link>
            )}
          </div>

          {/* Right actions */}
          <div className="hidden md:flex items-center gap-3">
            {authenticated && (
              <Link href="/cart" className="relative p-2 text-stone-600 hover:text-primary-500 transition-colors">
                <ShoppingCart className="h-5 w-5" />
                {itemCount > 0 && (
                  <span className="absolute -top-1 -right-1 h-5 w-5 rounded-full bg-primary-500 text-white text-xs flex items-center justify-center font-bold">
                    {itemCount}
                  </span>
                )}
              </Link>
            )}

            {authenticated ? (
              <div className="flex items-center gap-2">
                <Link href="/orders" className="text-sm text-stone-600 hover:text-primary-500 flex items-center gap-1 transition-colors">
                  <Package className="h-4 w-4" /> Mis pedidos
                </Link>
                <button
                  onClick={handleLogout}
                  className="flex items-center gap-1 text-sm text-stone-600 hover:text-red-500 transition-colors"
                >
                  <LogOut className="h-4 w-4" /> Salir
                </button>
              </div>
            ) : (
              <div className="flex items-center gap-2">
                <Link href="/login" className="text-sm text-stone-600 hover:text-primary-500 transition-colors">
                  Iniciar sesión
                </Link>
                <Link
                  href="/register"
                  className="rounded-full bg-primary-500 px-4 py-2 text-sm font-medium text-white hover:bg-primary-600 transition-colors"
                >
                  Registrarse
                </Link>
              </div>
            )}
          </div>

          {/* Mobile menu button */}
          <button
            className="md:hidden p-2 text-stone-600"
            onClick={() => setMenuOpen(!menuOpen)}
          >
            {menuOpen ? <X className="h-6 w-6" /> : <Menu className="h-6 w-6" />}
          </button>
        </div>
      </div>

      {/* Mobile menu */}
      {menuOpen && (
        <div className="md:hidden border-t border-stone-100 bg-white px-4 py-4 space-y-3">
          <Link href="/" className="block text-stone-700" onClick={() => setMenuOpen(false)}>Inicio</Link>
          <Link href="/products" className="block text-stone-700" onClick={() => setMenuOpen(false)}>Productos</Link>
          {authenticated && (
            <>
              <Link href="/cart" className="block text-stone-700" onClick={() => setMenuOpen(false)}>Carrito ({itemCount})</Link>
              <Link href="/orders" className="block text-stone-700" onClick={() => setMenuOpen(false)}>Mis pedidos</Link>
            </>
          )}
          {admin && (
            <Link href="/admin" className="block text-stone-700" onClick={() => setMenuOpen(false)}>Admin</Link>
          )}
          {authenticated ? (
            <button onClick={handleLogout} className="block text-red-500 text-left w-full">Cerrar sesión</button>
          ) : (
            <div className="space-y-2">
              <Link href="/login" className="block text-stone-700" onClick={() => setMenuOpen(false)}>Iniciar sesión</Link>
              <Link href="/register" className="block text-primary-500 font-medium" onClick={() => setMenuOpen(false)}>Registrarse</Link>
            </div>
          )}
        </div>
      )}
    </nav>
  )
}
