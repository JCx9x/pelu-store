"use client"

import { useEffect } from "react"
import { useRouter } from "next/navigation"
import { useForm } from "react-hook-form"
import { zodResolver } from "@hookform/resolvers/zod"
import { z } from "zod"
import { useAuthStore } from "@/store/auth.store"
import { useCartQuery } from "@/hooks/useCart"
import { useCreateOrder } from "@/hooks/useOrders"
import { formatPrice } from "@/lib/utils"
import { toast } from "@/components/ui/toast"
import { Skeleton } from "@/components/ui/skeleton"

const schema = z.object({
  street: z.string().min(3, "La calle es obligatoria"),
  city: z.string().min(2, "La ciudad es obligatoria"),
  postalCode: z.string().min(4, "El código postal es obligatorio"),
  country: z.string().min(2, "El país es obligatorio"),
})

type FormData = z.infer<typeof schema>

export default function CheckoutPage() {
  const router = useRouter()
  const hydrate = useAuthStore((s) => s.hydrate)
  const isAuthenticated = useAuthStore((s) => s.isAuthenticated())
  const { data: cart, isLoading: cartLoading } = useCartQuery()
  const createOrder = useCreateOrder()

  useEffect(() => { hydrate() }, [hydrate])

  useEffect(() => {
    if (!isAuthenticated) router.push("/login")
  }, [isAuthenticated, router])

  const { register, handleSubmit, formState: { errors } } = useForm<FormData>({
    resolver: zodResolver(schema),
    defaultValues: { country: "España" },
  })

  const onSubmit = async (data: FormData) => {
    try {
      const order = await createOrder.mutateAsync(data)
      toast({ title: "¡Pedido creado!", description: "Tu pedido está siendo procesado.", variant: "success" })
      router.push(`/orders/${order.id}`)
    } catch {
      toast({ title: "Error al crear el pedido", variant: "error" })
    }
  }

  if (cartLoading) {
    return (
      <div className="max-w-5xl mx-auto px-4 py-12">
        <Skeleton className="h-8 w-48 mb-8" />
        <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
          <Skeleton className="h-80 rounded-2xl" />
          <Skeleton className="h-60 rounded-2xl" />
        </div>
      </div>
    )
  }

  const isEmpty = !cart || cart.items.length === 0

  if (isEmpty) {
    return (
      <div className="max-w-2xl mx-auto px-4 py-24 text-center">
        <h1 className="text-2xl font-bold text-stone-700 mb-4">Tu carrito está vacío</h1>
        <button onClick={() => router.push("/products")} className="rounded-xl bg-primary-500 px-8 py-3 text-white font-medium hover:bg-primary-600 transition-colors">
          Ver productos
        </button>
      </div>
    )
  }

  const inputClass = "w-full rounded-lg border border-stone-300 px-3 py-2.5 text-sm focus:outline-none focus:ring-2 focus:ring-primary-400 focus:border-transparent transition"
  const errorClass = "text-red-500 text-xs mt-1"

  return (
    <div className="max-w-5xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <h1 className="text-3xl font-bold text-stone-800 mb-8">Finalizar compra</h1>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
        {/* Form */}
        <form onSubmit={handleSubmit(onSubmit)} className="bg-white rounded-2xl border border-stone-100 p-6 space-y-5">
          <h2 className="font-semibold text-stone-700 text-lg">Dirección de envío</h2>

          <div>
            <label className="block text-sm font-medium text-stone-700 mb-1">Calle y número</label>
            <input {...register("street")} className={inputClass} placeholder="Calle Mayor 12, 3ºA" />
            {errors.street && <p className={errorClass}>{errors.street.message}</p>}
          </div>

          <div className="grid grid-cols-2 gap-4">
            <div>
              <label className="block text-sm font-medium text-stone-700 mb-1">Ciudad</label>
              <input {...register("city")} className={inputClass} placeholder="Madrid" />
              {errors.city && <p className={errorClass}>{errors.city.message}</p>}
            </div>
            <div>
              <label className="block text-sm font-medium text-stone-700 mb-1">Código postal</label>
              <input {...register("postalCode")} className={inputClass} placeholder="28001" />
              {errors.postalCode && <p className={errorClass}>{errors.postalCode.message}</p>}
            </div>
          </div>

          <div>
            <label className="block text-sm font-medium text-stone-700 mb-1">País</label>
            <input {...register("country")} className={inputClass} />
            {errors.country && <p className={errorClass}>{errors.country.message}</p>}
          </div>

          <button
            type="submit"
            disabled={createOrder.isPending}
            className="w-full rounded-xl bg-primary-500 py-3.5 text-white font-semibold hover:bg-primary-600 disabled:opacity-60 transition-colors"
          >
            {createOrder.isPending ? "Procesando pedido..." : "Confirmar pedido"}
          </button>
        </form>

        {/* Order summary */}
        <div className="bg-white rounded-2xl border border-stone-100 p-6 space-y-4 h-fit sticky top-24">
          <h2 className="font-semibold text-stone-700 text-lg">Resumen</h2>
          <div className="space-y-3 max-h-72 overflow-y-auto">
            {cart.items.map((item) => (
              <div key={item.productId} className="flex justify-between text-sm">
                <span className="text-stone-600 truncate flex-1 pr-4">
                  {item.productName} <span className="text-stone-400">×{item.quantity}</span>
                </span>
                <span className="font-medium text-stone-800">{formatPrice(item.subtotal)}</span>
              </div>
            ))}
          </div>
          <div className="border-t border-stone-100 pt-4 flex justify-between font-bold text-stone-800">
            <span>Total</span>
            <span className="text-primary-600 text-lg">{formatPrice(cart.total)}</span>
          </div>
        </div>
      </div>
    </div>
  )
}
