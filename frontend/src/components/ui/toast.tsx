"use client"

import * as React from "react"
import * as ToastPrimitive from "@radix-ui/react-toast"
import { X } from "lucide-react"
import { cn } from "@/lib/utils"

type ToastVariant = "default" | "success" | "error"

interface Toast {
  id: string
  title: string
  description?: string
  variant?: ToastVariant
}

interface ToastStore {
  toasts: Toast[]
  add: (toast: Omit<Toast, "id">) => void
  remove: (id: string) => void
}

let listeners: Array<(store: ToastStore) => void> = []
let store: ToastStore = {
  toasts: [],
  add: (toast) => {
    const id = Math.random().toString(36).slice(2)
    store = { ...store, toasts: [...store.toasts, { ...toast, id }] }
    listeners.forEach((l) => l(store))
    setTimeout(() => store.remove(id), 4000)
  },
  remove: (id) => {
    store = { ...store, toasts: store.toasts.filter((t) => t.id !== id) }
    listeners.forEach((l) => l(store))
  },
}

export function useToast() {
  const [state, setState] = React.useState(store)
  React.useEffect(() => {
    listeners.push(setState)
    return () => { listeners = listeners.filter((l) => l !== setState) }
  }, [])
  return {
    toasts: state.toasts,
    toast: store.add,
  }
}

export function toast(props: Omit<Toast, "id">) {
  store.add(props)
}

export function Toaster() {
  const { toasts } = useToast()

  return (
    <ToastPrimitive.Provider swipeDirection="right">
      {toasts.map((t) => (
        <ToastPrimitive.Root
          key={t.id}
          className={cn(
            "fixed bottom-4 right-4 z-[100] flex items-start gap-3 rounded-xl border p-4 shadow-lg w-80 transition-all",
            t.variant === "error" && "border-red-200 bg-red-50 text-red-900",
            t.variant === "success" && "border-green-200 bg-green-50 text-green-900",
            (!t.variant || t.variant === "default") && "border-stone-200 bg-white text-stone-900"
          )}
          open
          onOpenChange={() => store.remove(t.id)}
        >
          <div className="flex-1">
            <ToastPrimitive.Title className="text-sm font-semibold">{t.title}</ToastPrimitive.Title>
            {t.description && (
              <ToastPrimitive.Description className="text-xs mt-1 opacity-80">
                {t.description}
              </ToastPrimitive.Description>
            )}
          </div>
          <ToastPrimitive.Close className="opacity-60 hover:opacity-100">
            <X className="h-4 w-4" />
          </ToastPrimitive.Close>
        </ToastPrimitive.Root>
      ))}
      <ToastPrimitive.Viewport />
    </ToastPrimitive.Provider>
  )
}
