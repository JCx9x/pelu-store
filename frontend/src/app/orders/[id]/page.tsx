"use client"

import { useEffect } from "react"
import { useParams, useRouter } from "next/navigation"
import Link from "next/link"
import { ArrowLeft, Package } from "lucide-react"
import { useOrder } from "@/hooks/useOrders"
import { useAuthStore } from "@/store/auth.store"
import { formatPrice, formatDate, getStatusLabel } from "@/lib/utils"
import { Skeleton } from "@/components/ui/skeleton"

const STATUS_COLORS: Record<string, string> = {
  PENDING: "bg-amber-100 text-amber-700",
  PAID: "bg-blue-100 text-blue-700",
  SHIPPED: "bg-purple-100 text-purple-700",
  DELIVERED: "bg-green-100 text-green-700",
  CANCELLED: "bg-stone-100 text-stone-500",
}

export default function OrderDetailPage() {
  const { id } = useParams<{ id: string }>()
  const router = useRouter()
  const hydrate = useAuthStore((s) => s.hydrate)
  const isAuthenticated = useAuthStore((s) => s.isAuthenticated())

  useEffect(() => { hydrate() }, [hydrate])
  useEffect(() => {
    if (!isAuthenticated) router.push("/login")
  }, [isAuthenticated, router])

  const { data: order, isLoading } = useOrder(id)

  if (isLoading) {
    return (
      <div className="max-w-3xl mx-auto px-4 py-12 space-y-4">
        <Skeleton className="h-8 w-48" />
        <Skeleton className="h-24 w-full rounded-2xl" />
        <Skeleton className="h-48 w-full rounded-2xl" />
      </div>
    )
  }

  if (!order) return null

  return (
    <div className="max-w-3xl mx-auto px-4 sm:px-6 py-12">
      <Link href="/orders" className="inline-flex items-center gap-2 text-stone-500 hover:text-primary-500 mb-8 transition-colors text-sm">
        <ArrowLeft className="h-4 w-4" /> Mis pedidos
      </Link>

      {/* Header */}
      <div className="bg-white rounded-2xl border border-stone-100 p-6 mb-6">
        <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
          <div className="flex items-center gap-3">
            <div className="h-10 w-10 rounded-xl bg-primary-50 flex items-center justify-center">
              <Package className="h-5 w-5 text-primary-500" />
            </div>
            <div>
              <p className="text-xs text-stone-500 font-mono">#{order.id.split("-")[0].toUpperCase()}</p>
              <p className="text-sm text-stone-500">{formatDate(order.createdAt)}</p>
            </div>
          </div>
          <span className={`inline-flex items-center rounded-full px-4 py-1.5 text-sm font-medium ${STATUS_COLORS[order.status] ?? "bg-stone-100 text-stone-600"}`}>
            {getStatusLabel(order.status)}
          </span>
        </div>
      </div>

      {/* Items */}
      <div className="bg-white rounded-2xl border border-stone-100 p-6 mb-6">
        <h2 className="font-semibold text-stone-700 mb-4">Productos</h2>
        <div className="space-y-3">
          {order.items.map((item, idx) => (
            <div key={idx} className="flex items-center justify-between py-2 border-b border-stone-50 last:border-0">
              <div className="flex-1">
                <p className="text-stone-800 font-medium text-sm">{item.productName}</p>
                <p className="text-stone-400 text-xs">{formatPrice(item.unitPrice)} × {item.quantity}</p>
              </div>
              <p className="font-semibold text-stone-800">{formatPrice(item.subtotal)}</p>
            </div>
          ))}
        </div>
        <div className="border-t border-stone-100 pt-4 mt-4 flex justify-between items-center">
          <span className="font-semibold text-stone-700">Total</span>
          <span className="text-xl font-bold text-primary-600">{formatPrice(order.total)}</span>
        </div>
      </div>

      {/* Shipping address */}
      <div className="bg-white rounded-2xl border border-stone-100 p-6">
        <h2 className="font-semibold text-stone-700 mb-3">Dirección de envío</h2>
        <div className="text-stone-600 text-sm space-y-1">
          <p>{order.shippingStreet}</p>
          <p>{order.shippingPostalCode} {order.shippingCity}</p>
          <p>{order.shippingCountry}</p>
        </div>
      </div>
    </div>
  )
}
