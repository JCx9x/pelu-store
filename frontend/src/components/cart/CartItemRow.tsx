"use client"

import { Minus, Plus, Trash2 } from "lucide-react"
import type { CartItem } from "@/types"
import { formatPrice } from "@/lib/utils"
import { useRemoveCartItem, useUpdateCartItem } from "@/hooks/useCart"

interface Props {
  item: CartItem
}

export function CartItemRow({ item }: Props) {
  const remove = useRemoveCartItem()
  const update = useUpdateCartItem()

  return (
    <div className="flex items-center gap-4 py-4 border-b border-stone-100 last:border-0">
      {/* Image placeholder */}
      <div className="h-16 w-16 rounded-xl bg-gradient-to-br from-primary-50 to-accent-100 flex-shrink-0" />

      {/* Info */}
      <div className="flex-1 min-w-0">
        <p className="font-medium text-stone-800 truncate">{item.productName}</p>
        <p className="text-sm text-stone-500">{formatPrice(item.unitPrice)}</p>
      </div>

      {/* Quantity */}
      <div className="flex items-center gap-2">
        <button
          onClick={() => update.mutate({ productId: item.productId, quantity: item.quantity - 1 })}
          disabled={item.quantity <= 1 || update.isPending}
          className="h-8 w-8 rounded-full border border-stone-300 flex items-center justify-center hover:border-primary-400 disabled:opacity-40 transition-colors"
        >
          <Minus className="h-3 w-3" />
        </button>
        <span className="w-8 text-center font-medium">{item.quantity}</span>
        <button
          onClick={() => update.mutate({ productId: item.productId, quantity: item.quantity + 1 })}
          disabled={update.isPending}
          className="h-8 w-8 rounded-full border border-stone-300 flex items-center justify-center hover:border-primary-400 disabled:opacity-40 transition-colors"
        >
          <Plus className="h-3 w-3" />
        </button>
      </div>

      {/* Subtotal */}
      <p className="font-semibold text-stone-800 w-20 text-right">{formatPrice(item.subtotal)}</p>

      {/* Remove */}
      <button
        onClick={() => remove.mutate(item.productId)}
        disabled={remove.isPending}
        className="text-stone-400 hover:text-red-400 transition-colors ml-2"
      >
        <Trash2 className="h-4 w-4" />
      </button>
    </div>
  )
}
