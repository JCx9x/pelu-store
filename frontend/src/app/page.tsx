"use client"

import Link from "next/link"
import { ArrowRight, Sparkles } from "lucide-react"
import { useProducts } from "@/hooks/useProducts"
import { ProductGrid } from "@/components/products/ProductGrid"

export default function HomePage() {
  const { data: products, isLoading } = useProducts()
  const featured = products?.slice(0, 8) ?? []

  return (
    <div>
      {/* Hero */}
      <section className="relative bg-gradient-to-br from-primary-50 via-stone-50 to-accent-100 py-24 px-4">
        <div className="max-w-4xl mx-auto text-center">
          <div className="inline-flex items-center gap-2 bg-primary-100 text-primary-700 rounded-full px-4 py-1.5 text-sm font-medium mb-6">
            <Sparkles className="h-4 w-4" />
            Productos profesionales para tu cabello
          </div>
          <h1 className="text-5xl md:text-6xl font-bold text-stone-900 mb-6 leading-tight">
            Descubre tu<br />
            <span className="text-primary-500">rutina perfecta</span>
          </h1>
          <p className="text-stone-600 text-xl mb-10 max-w-2xl mx-auto leading-relaxed">
            Champús, mascarillas, tintes y accesorios profesionales. La mejor calidad para el cuidado de tu cabello, directo a tu puerta.
          </p>
          <div className="flex flex-col sm:flex-row gap-4 justify-center">
            <Link
              href="/products"
              className="inline-flex items-center gap-2 bg-primary-500 text-white px-8 py-4 rounded-full font-semibold hover:bg-primary-600 transition-colors text-lg"
            >
              Ver productos <ArrowRight className="h-5 w-5" />
            </Link>
            <Link
              href="/register"
              className="inline-flex items-center gap-2 border-2 border-stone-300 text-stone-700 px-8 py-4 rounded-full font-semibold hover:border-primary-400 transition-colors text-lg"
            >
              Crear cuenta
            </Link>
          </div>
        </div>
      </section>

      {/* Features */}
      <section className="py-16 bg-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-8 text-center">
            {[
              { icon: "🚚", title: "Envío gratis", desc: "En todos los pedidos" },
              { icon: "✨", title: "Calidad profesional", desc: "Productos de peluquería" },
              { icon: "🔒", title: "Pago seguro", desc: "Transacciones protegidas" },
            ].map((f) => (
              <div key={f.title} className="p-6">
                <div className="text-4xl mb-3">{f.icon}</div>
                <h3 className="font-semibold text-stone-800 text-lg">{f.title}</h3>
                <p className="text-stone-500 text-sm mt-1">{f.desc}</p>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* Featured products */}
      <section className="py-16 px-4">
        <div className="max-w-7xl mx-auto">
          <div className="flex items-center justify-between mb-10">
            <h2 className="text-3xl font-bold text-stone-800">Productos destacados</h2>
            <Link href="/products" className="text-primary-500 hover:text-primary-600 font-medium flex items-center gap-1">
              Ver todos <ArrowRight className="h-4 w-4" />
            </Link>
          </div>
          <ProductGrid products={featured} isLoading={isLoading} />
        </div>
      </section>
    </div>
  )
}
