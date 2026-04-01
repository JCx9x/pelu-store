"use client"

import Link from "next/link"
import { ArrowRight } from "lucide-react"
import { useProducts } from "@/hooks/useProducts"
import { ProductGrid } from "@/components/products/ProductGrid"

export default function HomePage() {
  const { data: products, isLoading } = useProducts()
  const featured = products?.slice(0, 8) ?? []

  return (
    <div>
      {/* Hero */}
      <section className="relative min-h-[85vh] bg-surface-low flex items-center overflow-hidden">
        {/* Decorative background blur */}
        <div className="absolute inset-0 pointer-events-none">
          <div className="absolute -top-40 -right-40 w-[600px] h-[600px] rounded-full bg-primary/5 blur-3xl" />
          <div className="absolute -bottom-20 -left-20 w-[400px] h-[400px] rounded-full bg-primary-container/5 blur-3xl" />
        </div>

        <div className="relative max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-24 w-full">
          <div className="max-w-3xl">
            {/* Overline */}
            <p className="text-xs font-semibold tracking-[0.2em] uppercase text-primary mb-6">
              Cuidado capilar profesional
            </p>

            {/* Headline — editorial serif */}
            <h1 className="font-serif text-5xl md:text-7xl font-bold text-on-surface leading-[1.05] mb-8">
              Lujo para<br />
              <em className="not-italic text-primary">tu cabello</em>
            </h1>

            <p className="text-on-surface/60 text-lg md:text-xl mb-12 max-w-xl leading-relaxed font-sans">
              Champús, mascarillas, tintes y accesorios profesionales. La mejor calidad, directo a tu puerta.
            </p>

            <div className="flex flex-col sm:flex-row gap-4">
              <Link
                href="/products"
                className="inline-flex items-center gap-2 bg-primary-gradient text-white px-8 py-4 rounded-sm font-semibold hover:opacity-90 transition-opacity text-base"
              >
                Explorar productos <ArrowRight className="h-4 w-4" />
              </Link>
              <Link
                href="/register"
                className="inline-flex items-center gap-2 border border-outline-variant text-on-surface px-8 py-4 rounded-sm font-medium hover:border-primary/40 transition-colors text-base"
              >
                Crear cuenta
              </Link>
            </div>
          </div>
        </div>
      </section>

      {/* Trust signals */}
      <section className="bg-surface-lowest py-16">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-0 divide-y md:divide-y-0 md:divide-x divide-outline-variant/20">
            {[
              { label: "Envío express", desc: "En todos los pedidos nacionales" },
              { label: "Calidad premium", desc: "Productos de uso profesional" },
              { label: "Cruelty-free", desc: "Sin testeo en animales" },
            ].map((f) => (
              <div key={f.label} className="px-8 py-10 text-center">
                <h3 className="font-serif font-semibold text-on-surface text-lg mb-2">{f.label}</h3>
                <p className="text-on-surface/50 text-sm">{f.desc}</p>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* Featured products */}
      <section className="py-20 px-4 bg-surface">
        <div className="max-w-7xl mx-auto">
          <div className="flex items-end justify-between mb-12">
            <div>
              <p className="text-xs font-semibold tracking-[0.18em] uppercase text-primary mb-2">Selección</p>
              <h2 className="font-serif text-4xl font-bold text-on-surface">Productos destacados</h2>
            </div>
            <Link href="/products" className="hidden md:flex items-center gap-1.5 text-sm font-semibold text-primary hover:opacity-75 transition-opacity">
              Ver todos <ArrowRight className="h-4 w-4" />
            </Link>
          </div>
          <ProductGrid products={featured} isLoading={isLoading} />
          <div className="mt-10 md:hidden">
            <Link href="/products" className="flex items-center justify-center gap-1.5 text-sm font-semibold text-primary">
              Ver todos los productos <ArrowRight className="h-4 w-4" />
            </Link>
          </div>
        </div>
      </section>
    </div>
  )
}
