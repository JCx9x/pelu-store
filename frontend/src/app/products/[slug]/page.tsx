"use client"

import { useState } from "react"
import { useParams, useRouter } from "next/navigation"
import Link from "next/link"
import { ArrowLeft, ShoppingCart, Minus, Plus } from "lucide-react"
import { useProductBySlug } from "@/hooks/useProducts"
import { useAddToCart } from "@/hooks/useCart"
import { useAuthStore } from "@/store/auth.store"
import { formatPrice } from "@/lib/utils"
import { Skeleton } from "@/components/ui/skeleton"
import { toast } from "@/components/ui/toast"

export default function ProductDetailPage() {
  const { slug } = useParams<{ slug: string }>()
  const router = useRouter()
  const [quantity, setQuantity] = useState(1)
  const { data: product, isLoading } = useProductBySlug(slug)
  const addToCart = useAddToCart()
  const isAuthenticated = useAuthStore((s) => s.isAuthenticated())

  const handleAddToCart = async () => {
    if (!isAuthenticated) {
      toast({ title: "Inicia sesión para añadir al carrito", variant: "error" })
      router.push("/login")
      return
    }
    try {
      await addToCart.mutateAsync({ productId: product!.id, quantity })
      toast({ title: `${product!.name} añadido al carrito`, variant: "success" })
    } catch {
      toast({ title: "Error al añadir al carrito", variant: "error" })
    }
  }

  if (isLoading) {
    return (
      <div className="max-w-6xl mx-auto px-4 py-16 grid grid-cols-1 md:grid-cols-2 gap-16">
        <Skeleton className="aspect-square rounded-sm" />
        <div className="space-y-6">
          <Skeleton className="h-10 w-3/4" />
          <Skeleton className="h-8 w-1/3" />
          <Skeleton className="h-24 w-full" />
        </div>
      </div>
    )
  }

  if (!product) return null

  return (
    <div className="bg-surface min-h-screen">
      <div className="max-w-6xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
        <Link
          href="/products"
          className="inline-flex items-center gap-2 text-on-surface/50 hover:text-primary mb-10 transition-colors text-sm font-medium"
        >
          <ArrowLeft className="h-4 w-4" /> Volver a productos
        </Link>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-16">
          {/* Image */}
          <div className="aspect-square rounded-sm bg-surface-low overflow-hidden shadow-editorial">
            {product.imageUrls?.[0] ? (
              <img src={product.imageUrls[0]} alt={product.name} className="w-full h-full object-cover" />
            ) : (
              <div className="w-full h-full flex items-center justify-center text-outline/30">
                <svg className="h-24 w-24" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1} d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                </svg>
              </div>
            )}
          </div>

          {/* Info */}
          <div className="flex flex-col gap-8">
            <div>
              <span className={`inline-block text-xs font-semibold tracking-wider uppercase px-3 py-1 mb-4 ${product.status === "ACTIVE" ? "bg-surface-low text-primary" : "bg-surface-container text-on-surface/40"}`}>
                {product.status === "ACTIVE" ? "Disponible" : "No disponible"}
              </span>
              <h1 className="font-serif text-4xl font-bold text-on-surface leading-tight">
                {product.name}
              </h1>
              <p className="font-serif text-5xl font-bold text-primary mt-4">
                {formatPrice(product.price, product.currency)}
              </p>
            </div>

            {product.description && (
              <p className="text-on-surface/60 leading-relaxed text-base border-t border-outline-variant/20 pt-6">
                {product.description}
              </p>
            )}

            {/* Quantity */}
            <div>
              <label className="block text-xs font-semibold tracking-wider uppercase text-on-surface/40 mb-3">
                Cantidad
              </label>
              <div className="flex items-center gap-4">
                <button
                  onClick={() => setQuantity(Math.max(1, quantity - 1))}
                  className="h-10 w-10 border border-outline-variant/40 flex items-center justify-center hover:border-primary/50 hover:text-primary transition-colors rounded-sm"
                >
                  <Minus className="h-4 w-4" />
                </button>
                <span className="w-10 text-center font-serif font-bold text-xl text-on-surface">{quantity}</span>
                <button
                  onClick={() => setQuantity(Math.min(10, quantity + 1))}
                  className="h-10 w-10 border border-outline-variant/40 flex items-center justify-center hover:border-primary/50 hover:text-primary transition-colors rounded-sm"
                >
                  <Plus className="h-4 w-4" />
                </button>
              </div>
            </div>

            <button
              onClick={handleAddToCart}
              disabled={addToCart.isPending || product.status !== "ACTIVE"}
              className="flex items-center justify-center gap-3 bg-primary-gradient py-4 text-white font-semibold text-base hover:opacity-90 disabled:opacity-50 disabled:cursor-not-allowed transition-opacity rounded-sm"
            >
              <ShoppingCart className="h-5 w-5" />
              {addToCart.isPending ? "Añadiendo..." : "Añadir al carrito"}
            </button>
          </div>
        </div>
      </div>
    </div>
  )
}
