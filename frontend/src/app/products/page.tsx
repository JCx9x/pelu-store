"use client"

import { useState } from "react"
import { useProducts, useProductsByCategory } from "@/hooks/useProducts"
import { useCategories } from "@/hooks/useCategories"
import { ProductGrid } from "@/components/products/ProductGrid"
import { ProductFilters } from "@/components/products/ProductFilters"

export default function ProductsPage() {
  const [selectedCategory, setSelectedCategory] = useState<string | null>(null)
  const { data: categories } = useCategories()
  const { data: allProducts, isLoading: loadingAll } = useProducts()
  const { data: categoryProducts, isLoading: loadingCategory } = useProductsByCategory(selectedCategory)

  const products = selectedCategory ? (categoryProducts ?? []) : (allProducts ?? [])
  const isLoading = selectedCategory ? loadingCategory : loadingAll

  return (
    <div className="bg-surface min-h-screen">
      {/* Page header */}
      <div className="bg-surface-low border-b border-outline-variant/20">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
          <p className="text-xs font-semibold tracking-[0.18em] uppercase text-primary mb-2">Catálogo</p>
          <h1 className="font-serif text-4xl font-bold text-on-surface">Nuestros productos</h1>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
        <div className="flex flex-col md:flex-row gap-10">
          {/* Filters */}
          <aside className="w-full md:w-52 flex-shrink-0">
            <ProductFilters
              categories={categories ?? []}
              selectedCategoryId={selectedCategory}
              onCategoryChange={setSelectedCategory}
            />
          </aside>

          {/* Grid */}
          <div className="flex-1">
            <ProductGrid products={products} isLoading={isLoading} />
          </div>
        </div>
      </div>
    </div>
  )
}
