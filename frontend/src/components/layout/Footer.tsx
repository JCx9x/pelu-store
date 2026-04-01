import Link from "next/link"
import { Scissors } from "lucide-react"

export function Footer() {
  return (
    <footer className="bg-on-surface text-on-surface/40 mt-auto">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-16">
        <div className="grid grid-cols-1 md:grid-cols-3 gap-10">
          <div>
            <div className="flex items-center gap-2 text-surface font-serif font-bold text-lg mb-4">
              <Scissors className="h-5 w-5 text-primary-dim" />
              PeluStore
            </div>
            <p className="text-sm leading-relaxed text-on-surface/35">
              Tu tienda online de productos capilares profesionales. Calidad para tu cabello, directo a tu puerta.
            </p>
          </div>

          <div>
            <h3 className="text-surface/70 font-semibold text-sm tracking-wider uppercase mb-4">Tienda</h3>
            <ul className="space-y-3 text-sm">
              <li><Link href="/products" className="hover:text-primary-dim transition-colors">Productos</Link></li>
              <li><Link href="/" className="hover:text-primary-dim transition-colors">Inicio</Link></li>
            </ul>
          </div>

          <div>
            <h3 className="text-surface/70 font-semibold text-sm tracking-wider uppercase mb-4">Mi cuenta</h3>
            <ul className="space-y-3 text-sm">
              <li><Link href="/login" className="hover:text-primary-dim transition-colors">Iniciar sesión</Link></li>
              <li><Link href="/register" className="hover:text-primary-dim transition-colors">Registrarse</Link></li>
              <li><Link href="/orders" className="hover:text-primary-dim transition-colors">Mis pedidos</Link></li>
            </ul>
          </div>
        </div>

        <div className="border-t border-surface/10 mt-12 pt-8 text-center text-xs text-on-surface/25">
          © {new Date().getFullYear()} PeluStore. Todos los derechos reservados.
        </div>
      </div>
    </footer>
  )
}
