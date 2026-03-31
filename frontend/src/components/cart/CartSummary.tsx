import Link from "next/link"
import { formatPrice } from "@/lib/utils"

interface Props {
  total: number
}

export function CartSummary({ total }: Props) {
  return (
    <div className="bg-white rounded-2xl border border-stone-100 p-6 space-y-4 sticky top-24">
      <h2 className="font-semibold text-stone-800 text-lg">Resumen del pedido</h2>

      <div className="flex justify-between text-stone-600">
        <span>Subtotal</span>
        <span>{formatPrice(total)}</span>
      </div>
      <div className="flex justify-between text-stone-600">
        <span>Envío</span>
        <span className="text-green-600 font-medium">Gratis</span>
      </div>

      <div className="border-t border-stone-100 pt-4 flex justify-between font-bold text-stone-800 text-lg">
        <span>Total</span>
        <span className="text-primary-600">{formatPrice(total)}</span>
      </div>

      <Link
        href="/checkout"
        className="block w-full rounded-xl bg-primary-500 py-3 text-center text-white font-medium hover:bg-primary-600 transition-colors"
      >
        Proceder al checkout
      </Link>
      <Link
        href="/products"
        className="block w-full rounded-xl border border-stone-300 py-3 text-center text-stone-600 text-sm hover:border-primary-400 transition-colors"
      >
        Seguir comprando
      </Link>
    </div>
  )
}
