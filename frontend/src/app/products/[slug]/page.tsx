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
      <div className="max-w-6xl mx-auto px-4 py-12 grid grid-cols-1 md:grid-cols-2 gap-12">
        <Skeleton className="h-96 rounded-2xl" />
        <div className="space-y-4">
          <Skeleton className="h-8 w-3/4" />
          <Skeleton className="h-6 w-1/3" />
          <Skeleton className="h-24 w-full" />
        </div>
      </div>
    )
  }

  if (!product) return null

  return (
    <div className="max-w-6xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <Link href="/products" className="inline-flex items-center gap-2 text-stone-500 hover:text-primary-500 mb-8 transition-colors">
        <ArrowLeft className="h-4 w-4" /> Volver a productos
      </Link>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-12">
        {/* Image */}
        <div className="aspect-square rounded-2xl bg-gradient-to-br from-primary-50 to-accent-100 overflow-hidden">
          {product.imageUrls?.[0] ? (
            <img src={product.imageUrls[0]} alt={product.name} className="w-full h-full object-cover" />
          ) : (
            <div className="w-full h-full flex items-center justify-center text-primary-200">
              <svg className="h-24 w-24" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1} d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
              </svg>
            </div>
          )}
        </div>

        {/* Info */}
        <div className="flex flex-col gap-6">
          <div>
            <span className={`inline-block text-xs font-medium px-3 py-1 rounded-full mb-3 ${product.status === "ACTIVE" ? "bg-green-100 text-green-700" : "bg-stone-100 text-stone-500"}`}>
              {product.status === "ACTIVE" ? "Disponible" : "No disponible"}
            </span>
            <h1 className="text-3xl font-bold text-stone-900">{product.name}</h1>
            <p className="text-4xl font-bold text-primary-500 mt-3">
              {formatPrice(product.price, product.currency)}
            </p>
          </div>

          {product.description && (
            <p className="text-stone-600 leading-relaxed">{product.description}</p>
          )}

          {/* Quantity */}
          <div>
            <label className="block text-sm font-medium text-stone-700 mb-2">Cantidad</label>
            <div className="flex items-center gap-3">
              <button
                onClick={() => setQuantity(Math.max(1, quantity - 1))}
                className="h-10 w-10 rounded-full border border-stone-300 flex items-center justify-center hover:border-primary-400 transition-colors"
              >
                <Minus className="h-4 w-4" />
              </button>
              <span className="w-12 text-center font-semibold text-lg">{quantity}</span>
              <button
                onClick={() => setQuantity(Math.min(10, quantity + 1))}
                className="h-10 w-10 rounded-full border border-stone-300 flex items-center justify-center hover:border-primary-400 transition-colors"
              >
                <Plus className="h-4 w-4" />
              </button>
            </div>
          </div>

          <button
            onClick={handleAddToCart}
            disabled={addToCart.isPending || product.status !== "ACTIVE"}
            className="flex items-center justify-center gap-3 rounded-2xl bg-primary-500 py-4 text-white font-semibold text-lg hover:bg-primary-600 disabled:opacity-60 disabled:cursor-not-allowed transition-colors"
          >
            <ShoppingCart className="h-5 w-5" />
            {addToCart.isPending ? "Añadiendo..." : "Añadir al carrito"}
          </button>
        </div>
      </div>
    </div>
  )
}
