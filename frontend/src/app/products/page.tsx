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
    <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <h1 className="text-3xl font-bold text-stone-800 mb-8">Nuestros productos</h1>

      <div className="flex flex-col md:flex-row gap-8">
        {/* Filters */}
        <aside className="w-full md:w-56 flex-shrink-0">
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
  )
}
