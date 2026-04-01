"use client"

import Link from "next/link"
import { ShoppingCart, Trash2 } from "lucide-react"
import { useCartQuery, useClearCart } from "@/hooks/useCart"
import { useAuthStore } from "@/store/auth.store"
import { CartItemRow } from "@/components/cart/CartItemRow"
import { CartSummary } from "@/components/cart/CartSummary"
import { Skeleton } from "@/components/ui/skeleton"
import { useEffect } from "react"
import { useRouter } from "next/navigation"

export default function CartPage() {
  const router = useRouter()
  const isAuthenticated = useAuthStore((s) => s.isAuthenticated())
  const hydrate = useAuthStore((s) => s.hydrate)

  useEffect(() => {
    hydrate()
  }, [hydrate])

  const { data: cart, isLoading } = useCartQuery()
  const clearCart = useClearCart()

  if (!isAuthenticated && !isLoading) {
    return (
      <div className="max-w-2xl mx-auto px-4 py-24 text-center">
        <ShoppingCart className="h-16 w-16 text-stone-300 mx-auto mb-6" />
        <h1 className="text-2xl font-bold text-stone-700 mb-3">Inicia sesión para ver tu carrito</h1>
        <p className="text-stone-500 mb-8">Necesitas una cuenta para guardar tus productos.</p>
        <Link
          href="/login"
          className="inline-block rounded-xl bg-primary-500 px-8 py-3 text-white font-medium hover:bg-primary-600 transition-colors"
        >
          Iniciar sesión
        </Link>
      </div>
    )
  }

  if (isLoading) {
    return (
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
        <Skeleton className="h-8 w-48 mb-8" />
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          <div className="lg:col-span-2 space-y-4">
            {[1, 2, 3].map((i) => <Skeleton key={i} className="h-20 w-full rounded-xl" />)}
          </div>
          <Skeleton className="h-64 rounded-2xl" />
        </div>
      </div>
    )
  }

  const isEmpty = !cart || cart.items.length === 0

  return (
    <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <h1 className="text-3xl font-bold text-stone-800 mb-8">Mi carrito</h1>

      {isEmpty ? (
        <div className="text-center py-20">
          <ShoppingCart className="h-16 w-16 text-stone-200 mx-auto mb-6" />
          <h2 className="text-xl font-semibold text-stone-500 mb-4">Tu carrito está vacío</h2>
          <Link
            href="/products"
            className="inline-block rounded-xl bg-primary-500 px-8 py-3 text-white font-medium hover:bg-primary-600 transition-colors"
          >
            Ver productos
          </Link>
        </div>
      ) : (
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          {/* Items */}
          <div className="lg:col-span-2">
            <div className="bg-white rounded-2xl border border-stone-100 p-6">
              {cart.items.map((item) => (
                <CartItemRow key={item.productId} item={item} />
              ))}
            </div>
            <button
              onClick={() => clearCart.mutate()}
              disabled={clearCart.isPending}
              className="mt-4 flex items-center gap-2 text-sm text-stone-400 hover:text-red-400 transition-colors"
            >
              <Trash2 className="h-4 w-4" />
              Vaciar carrito
            </button>
          </div>

          {/* Summary */}
          <div>
            <CartSummary total={cart.total} />
          </div>
        </div>
      )}
    </div>
  )
}
