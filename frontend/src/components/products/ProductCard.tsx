"use client"

import Link from "next/link"
import { ShoppingCart } from "lucide-react"
import type { Product } from "@/types"
import { formatPrice } from "@/lib/utils"
import { useAddToCart } from "@/hooks/useCart"
import { useAuthStore } from "@/store/auth.store"
import { toast } from "@/components/ui/toast"

interface Props {
  product: Product
}

export function ProductCard({ product }: Props) {
  const addToCart = useAddToCart()
  const isAuthenticated = useAuthStore((s) => s.isAuthenticated())

  const handleAddToCart = async (e: React.MouseEvent) => {
    e.preventDefault()
    if (!isAuthenticated) {
      toast({ title: "Inicia sesión para añadir al carrito", variant: "error" })
      return
    }
    try {
      await addToCart.mutateAsync({ productId: product.id, quantity: 1 })
      toast({ title: "Añadido al carrito", variant: "success" })
    } catch {
      toast({ title: "Error al añadir al carrito", variant: "error" })
    }
  }

  return (
    <Link href={`/products/${product.slug}`} className="group block">
      <div className="bg-white rounded-2xl overflow-hidden shadow-sm hover:shadow-md transition-all duration-200 border border-stone-100 hover:border-primary-200">
        {/* Image */}
        <div className="relative h-52 bg-gradient-to-br from-primary-50 to-accent-100 overflow-hidden">
          {product.imageUrls && product.imageUrls.length > 0 ? (
            <img
              src={product.imageUrls[0]}
              alt={product.name}
              className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-300"
            />
          ) : (
            <div className="w-full h-full flex items-center justify-center text-primary-300">
              <svg className="h-16 w-16" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1} d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
              </svg>
            </div>
          )}
        </div>

        {/* Content */}
        <div className="p-4">
          <h3 className="font-semibold text-stone-800 truncate group-hover:text-primary-600 transition-colors">
            {product.name}
          </h3>
          <p className="text-stone-500 text-sm mt-1 line-clamp-2 h-10">
            {product.description}
          </p>
          <div className="flex items-center justify-between mt-4">
            <span className="text-lg font-bold text-primary-600">
              {formatPrice(product.price, product.currency)}
            </span>
            <button
              onClick={handleAddToCart}
              disabled={addToCart.isPending}
              className="flex items-center gap-1.5 rounded-full bg-primary-500 px-3 py-2 text-xs font-medium text-white hover:bg-primary-600 disabled:opacity-60 transition-colors"
            >
              <ShoppingCart className="h-3.5 w-3.5" />
              Añadir
            </button>
          </div>
        </div>
      </div>
    </Link>
  )
}
