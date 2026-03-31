import Link from "next/link"
import { Scissors } from "lucide-react"

export function Footer() {
  return (
    <footer className="bg-stone-900 text-stone-400 mt-auto">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
        <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
          <div>
            <div className="flex items-center gap-2 text-white font-bold text-lg mb-3">
              <Scissors className="h-5 w-5 text-primary-400" />
              PeluStore
            </div>
            <p className="text-sm leading-relaxed">
              Tu tienda online de productos capilares profesionales. Calidad para tu cabello, directo a tu puerta.
            </p>
          </div>

          <div>
            <h3 className="text-white font-semibold mb-3">Tienda</h3>
            <ul className="space-y-2 text-sm">
              <li><Link href="/products" className="hover:text-primary-400 transition-colors">Productos</Link></li>
              <li><Link href="/" className="hover:text-primary-400 transition-colors">Inicio</Link></li>
            </ul>
          </div>

          <div>
            <h3 className="text-white font-semibold mb-3">Mi cuenta</h3>
            <ul className="space-y-2 text-sm">
              <li><Link href="/login" className="hover:text-primary-400 transition-colors">Iniciar sesión</Link></li>
              <li><Link href="/register" className="hover:text-primary-400 transition-colors">Registrarse</Link></li>
              <li><Link href="/orders" className="hover:text-primary-400 transition-colors">Mis pedidos</Link></li>
            </ul>
          </div>
        </div>

        <div className="border-t border-stone-800 mt-8 pt-8 text-center text-xs">
          © {new Date().getFullYear()} PeluStore. Todos los derechos reservados.
        </div>
      </div>
    </footer>
  )
}
