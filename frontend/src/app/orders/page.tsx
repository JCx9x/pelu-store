"use client"

import Link from "next/link"
import { useEffect } from "react"
import { useRouter } from "next/navigation"
import { useMyOrders } from "@/hooks/useOrders"
import { useAuthStore } from "@/store/auth.store"
import { formatPrice } from "@/lib/utils"

export default function OrdersPage() {
  const router = useRouter()
  const { hydrate, isAuthenticated } = useAuthStore()

  useEffect(() => {
    hydrate()
    if (!isAuthenticated()) {
      router.push("/login")
    }
  }, [hydrate, isAuthenticated, router])

  const { data, isLoading, isError } = useMyOrders()
  const orders = Array.isArray(data) ? data : []

  return (
    <div className="max-w-5xl mx-auto px-4 py-12">
      <h1 className="text-3xl font-bold text-stone-800 mb-8">Mis pedidos</h1>

      {isLoading && <p className="text-stone-500">Cargando pedidos...</p>}

      {isError && (
        <div className="bg-red-50 text-red-700 border border-red-200 rounded-xl p-4">
          No se pudieron cargar los pedidos.
        </div>
      )}

      {!isLoading && !isError && orders.length === 0 && (
        <div className="bg-white border border-stone-200 rounded-2xl p-8 text-center">
          <p className="text-stone-500 mb-4">Aún no tienes pedidos.</p>
          <Link href="/products" className="text-primary-600 hover:underline">Ver productos</Link>
        </div>
      )}

      <div className="space-y-4">
        {orders.map((order) => (
          <article key={order.id} className="bg-white border border-stone-200 rounded-2xl p-5">
            <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-2 mb-3">
              <p className="text-sm text-stone-500">Pedido #{order.id}</p>
              <span className="inline-flex w-fit rounded-full bg-stone-100 px-3 py-1 text-xs font-medium text-stone-700">
                {order.status}
              </span>
            </div>
            <p className="text-stone-700 font-semibold">Total: {formatPrice(order.total, "EUR")}</p>
            <p className="text-xs text-stone-500 mt-1">{new Date(order.createdAt).toLocaleString("es-ES")}</p>
          </article>
        ))}
      </div>
    </div>
  )
}
