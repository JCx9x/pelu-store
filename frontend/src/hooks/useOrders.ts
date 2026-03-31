"use client"

import { useQuery, useMutation, useQueryClient } from "@tanstack/react-query"
import { getMyOrders, getOrder, createOrder } from "@/lib/api/orders"

export function useMyOrders() {
  return useQuery({
    queryKey: ["orders", "my"],
    queryFn: getMyOrders,
    staleTime: 5 * 60 * 1000,
  })
}

export function useOrder(id: string) {
  return useQuery({
    queryKey: ["orders", id],
    queryFn: () => getOrder(id),
    enabled: !!id,
    staleTime: 5 * 60 * 1000,
  })
}

export function useCreateOrder() {
  const queryClient = useQueryClient()

  return useMutation({
    mutationFn: createOrder,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["orders"] })
      queryClient.invalidateQueries({ queryKey: ["cart"] })
    },
  })
}
