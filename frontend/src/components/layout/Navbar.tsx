"use client"

import { useEffect, useState } from "react"
import Link from "next/link"
import { useRouter } from "next/navigation"
import { Scissors, ShoppingCart, Menu, X, User, LogOut, Package, Settings } from "lucide-react"
import { useAuthStore } from "@/store/auth.store"
import { useCartStore } from "@/store/cart.store"

export function Navbar() {
  const [menuOpen, setMenuOpen] = useState(false)
  const [scrolled, setScrolled] = useState(false)
  const router = useRouter()
  const { isAuthenticated, isAdmin, logout, hydrate } = useAuthStore()
  const itemCount = useCartStore((s) => s.itemCount)

  useEffect(() => { hydrate() }, [hydrate])

  useEffect(() => {
    const onScroll = () => setScrolled(window.scrollY > 8)
    window.addEventListener("scroll", onScroll, { passive: true })
    return () => window.removeEventListener("scroll", onScroll)
  }, [])

  const handleLogout = () => {
    logout()
    router.push("/")
    setMenuOpen(false)
  }

  const authenticated = isAuthenticated()
  const admin = isAdmin()

  return (
    <nav className={`sticky top-0 z-40 w-full glass transition-shadow duration-300 ${scrolled ? "shadow-editorial" : ""}`}>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex h-16 items-center justify-between">

          {/* Logo */}
          <Link href="/" className="flex items-center gap-2 font-serif font-bold text-xl text-primary">
            <Scissors className="h-5 w-5" />
            PeluStore
          </Link>

          {/* Desktop nav */}
          <div className="hidden md:flex items-center gap-8">
            <Link href="/" className="text-sm font-medium text-on-surface/70 hover:text-primary transition-colors">
              Inicio
            </Link>
            <Link href="/products" className="text-sm font-medium text-on-surface/70 hover:text-primary transition-colors">
              Productos
            </Link>
            {admin && (
              <Link href="/admin" className="text-sm font-medium text-on-surface/70 hover:text-primary transition-colors flex items-center gap-1">
                <Settings className="h-4 w-4" /> Admin
              </Link>
            )}
          </div>

          {/* Right actions */}
          <div className="hidden md:flex items-center gap-4">
            {authenticated && (
              <Link href="/cart" className="relative p-2 text-on-surface/70 hover:text-primary transition-colors">
                <ShoppingCart className="h-5 w-5" />
                {itemCount > 0 && (
                  <span className="absolute -top-0.5 -right-0.5 h-4 w-4 rounded-full bg-primary-gradient text-white text-[10px] flex items-center justify-center font-bold">
                    {itemCount}
                  </span>
                )}
              </Link>
            )}

            {authenticated ? (
              <div className="flex items-center gap-4">
                <Link href="/orders" className="text-sm font-medium text-on-surface/70 hover:text-primary flex items-center gap-1 transition-colors">
                  <Package className="h-4 w-4" /> Mis pedidos
                </Link>
                <button
                  onClick={handleLogout}
                  className="flex items-center gap-1 text-sm font-medium text-on-surface/70 hover:text-error transition-colors"
                >
                  <LogOut className="h-4 w-4" /> Salir
                </button>
              </div>
            ) : (
              <div className="flex items-center gap-3">
                <Link href="/login" className="text-sm font-medium text-on-surface/70 hover:text-primary transition-colors">
                  Iniciar sesión
                </Link>
                <Link
                  href="/register"
                  className="rounded-sm bg-primary-gradient px-5 py-2 text-sm font-semibold text-white hover:opacity-90 transition-opacity"
                >
                  Registrarse
                </Link>
              </div>
            )}
          </div>

          {/* Mobile menu button */}
          <button
            className="md:hidden p-2 text-on-surface/70"
            onClick={() => setMenuOpen(!menuOpen)}
          >
            {menuOpen ? <X className="h-6 w-6" /> : <Menu className="h-6 w-6" />}
          </button>
        </div>
      </div>

      {/* Mobile menu */}
      {menuOpen && (
        <div className="md:hidden bg-surface-lowest/95 backdrop-blur-sm px-4 py-4 space-y-3 border-t border-outline-variant/20">
          <Link href="/" className="block text-sm font-medium text-on-surface/80 py-1" onClick={() => setMenuOpen(false)}>Inicio</Link>
          <Link href="/products" className="block text-sm font-medium text-on-surface/80 py-1" onClick={() => setMenuOpen(false)}>Productos</Link>
          {authenticated && (
            <>
              <Link href="/cart" className="block text-sm font-medium text-on-surface/80 py-1" onClick={() => setMenuOpen(false)}>Carrito ({itemCount})</Link>
              <Link href="/orders" className="block text-sm font-medium text-on-surface/80 py-1" onClick={() => setMenuOpen(false)}>Mis pedidos</Link>
            </>
          )}
          {admin && (
            <Link href="/admin" className="block text-sm font-medium text-on-surface/80 py-1" onClick={() => setMenuOpen(false)}>Admin</Link>
          )}
          {authenticated ? (
            <button onClick={handleLogout} className="block text-sm font-medium text-error py-1 text-left w-full">Cerrar sesión</button>
          ) : (
            <div className="space-y-2 pt-2">
              <Link href="/login" className="block text-sm font-medium text-on-surface/80 py-1" onClick={() => setMenuOpen(false)}>Iniciar sesión</Link>
              <Link href="/register" className="inline-block bg-primary-gradient text-white text-sm font-semibold px-5 py-2 rounded-sm" onClick={() => setMenuOpen(false)}>Registrarse</Link>
            </div>
          )}
        </div>
      )}
    </nav>
  )
}
