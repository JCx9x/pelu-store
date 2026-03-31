import { create } from "zustand"

interface CartStore {
  itemCount: number
  setItemCount: (count: number) => void
}

export const useCartStore = create<CartStore>((set) => ({
  itemCount: 0,
  setItemCount: (count: number) => set({ itemCount: count }),
}))
