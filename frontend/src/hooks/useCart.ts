"use client"

import { useQuery, useMutation, useQueryClient } from "@tanstack/react-query"
import { getCart, addToCart, updateCartItem, removeCartItem, clearCart } from "@/lib/api/cart"
import { useCartStore } from "@/store/cart.store"
import { useAuth } from "@/hooks/useAuth"
import { Cart } from "@/types"

export function useCartQuery() {
  const { isAuthenticated } = useAuth()
  return useQuery({
    queryKey: ["cart"],
    queryFn: getCart,
    enabled: isAuthenticated,
    staleTime: 5 * 60 * 1000,
  })
}

export function useAddToCart() {
  const queryClient = useQueryClient()
  const { setItemCount } = useCartStore()

  return useMutation({
    mutationFn: ({ productId, quantity }: { productId: string; quantity: number }) =>
      addToCart(productId, quantity),
    onSuccess: (cart: Cart) => {
      queryClient.setQueryData(["cart"], cart)
      const count = cart.items.reduce((acc, item) => acc + item.quantity, 0)
      setItemCount(count)
    },
  })
}

export function useUpdateCartItem() {
  const queryClient = useQueryClient()
  const { setItemCount } = useCartStore()

  return useMutation({
    mutationFn: ({ productId, quantity }: { productId: string; quantity: number }) =>
      updateCartItem(productId, quantity),
    onSuccess: (cart: Cart) => {
      queryClient.setQueryData(["cart"], cart)
      const count = cart.items.reduce((acc, item) => acc + item.quantity, 0)
      setItemCount(count)
    },
  })
}

export function useRemoveCartItem() {
  const queryClient = useQueryClient()
  const { setItemCount } = useCartStore()

  return useMutation({
    mutationFn: (productId: string) => removeCartItem(productId),
    onSuccess: (cart: Cart) => {
      queryClient.setQueryData(["cart"], cart)
      const count = cart.items.reduce((acc, item) => acc + item.quantity, 0)
      setItemCount(count)
    },
  })
}

export function useClearCart() {
  const queryClient = useQueryClient()
  const { setItemCount } = useCartStore()

  return useMutation({
    mutationFn: clearCart,
    onSuccess: () => {
      queryClient.setQueryData(["cart"], null)
      setItemCount(0)
    },
  })
}
