"use client"

import type { Category } from "@/types"
import { cn } from "@/lib/utils"

interface Props {
  categories: Category[]
  selectedCategoryId: string | null
  onCategoryChange: (id: string | null) => void
}

export function ProductFilters({ categories, selectedCategoryId, onCategoryChange }: Props) {
  return (
    <aside className="space-y-2">
      <h2 className="font-semibold text-stone-700 text-sm uppercase tracking-wider mb-4">Categorías</h2>
      <button
        onClick={() => onCategoryChange(null)}
        className={cn(
          "w-full text-left px-4 py-2 rounded-lg text-sm transition-colors",
          selectedCategoryId === null
            ? "bg-primary-500 text-white font-medium"
            : "text-stone-600 hover:bg-stone-100"
        )}
      >
        Todas las categorías
      </button>
      {categories.map((cat) => (
        <button
          key={cat.id}
          onClick={() => onCategoryChange(cat.id)}
          className={cn(
            "w-full text-left px-4 py-2 rounded-lg text-sm transition-colors",
            selectedCategoryId === cat.id
              ? "bg-primary-500 text-white font-medium"
              : "text-stone-600 hover:bg-stone-100"
          )}
        >
          {cat.name}
        </button>
      ))}
    </aside>
  )
}
