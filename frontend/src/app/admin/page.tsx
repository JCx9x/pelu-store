"use client"

import { useEffect, useState } from "react"
import { useRouter } from "next/navigation"
import { Plus, Trash2, Pencil, Package, Tag, ShoppingBag } from "lucide-react"
import { useAuthStore } from "@/store/auth.store"
import { useProducts } from "@/hooks/useProducts"
import { useCategories } from "@/hooks/useCategories"
import { useQueryClient, useMutation } from "@tanstack/react-query"
import { createProduct, updateProduct, deleteProduct } from "@/lib/api/products"
import { createCategory, deleteCategory } from "@/lib/api/categories"
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogTrigger } from "@/components/ui/dialog"
import { ProductForm } from "@/components/admin/ProductForm"
import { CategoryForm } from "@/components/admin/CategoryForm"
import { formatPrice, getStatusLabel } from "@/lib/utils"
import { toast } from "@/components/ui/toast"
import type { Product } from "@/types"

type Tab = "products" | "categories"

export default function AdminPage() {
  const router = useRouter()
  const hydrate = useAuthStore((s) => s.hydrate)
  const isAuthenticated = useAuthStore((s) => s.isAuthenticated())
  const isAdmin = useAuthStore((s) => s.isAdmin())
  const [activeTab, setActiveTab] = useState<Tab>("products")
  const [editingProduct, setEditingProduct] = useState<Product | null>(null)
  const [productDialogOpen, setProductDialogOpen] = useState(false)
  const [categoryDialogOpen, setCategoryDialogOpen] = useState(false)

  const queryClient = useQueryClient()
  const { data: products, isLoading: loadingProducts } = useProducts()
  const { data: categories, isLoading: loadingCategories } = useCategories()

  useEffect(() => { hydrate() }, [hydrate])
  useEffect(() => {
    if (!isAuthenticated || !isAdmin) router.push("/")
  }, [isAuthenticated, isAdmin, router])

  // Product mutations
  const createProductMutation = useMutation({
    mutationFn: createProduct,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["products"] })
      setProductDialogOpen(false)
      toast({ title: "Producto creado", variant: "success" })
    },
    onError: () => toast({ title: "Error al crear el producto", variant: "error" }),
  })

  const updateProductMutation = useMutation({
    mutationFn: ({ id, data }: { id: string; data: Partial<Product> }) => updateProduct(id, data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["products"] })
      setProductDialogOpen(false)
      setEditingProduct(null)
      toast({ title: "Producto actualizado", variant: "success" })
    },
    onError: () => toast({ title: "Error al actualizar", variant: "error" }),
  })

  const deleteProductMutation = useMutation({
    mutationFn: deleteProduct,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["products"] })
      toast({ title: "Producto eliminado", variant: "success" })
    },
    onError: () => toast({ title: "Error al eliminar", variant: "error" }),
  })

  // Category mutations
  const createCategoryMutation = useMutation({
    mutationFn: createCategory,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["categories"] })
      setCategoryDialogOpen(false)
      toast({ title: "Categoría creada", variant: "success" })
    },
    onError: () => toast({ title: "Error al crear la categoría", variant: "error" }),
  })

  const deleteCategoryMutation = useMutation({
    mutationFn: deleteCategory,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["categories"] })
      toast({ title: "Categoría eliminada", variant: "success" })
    },
  })

  const handleProductSubmit = (data: Partial<Product>) => {
    if (editingProduct) {
      updateProductMutation.mutate({ id: editingProduct.id, data })
    } else {
      createProductMutation.mutate(data as Parameters<typeof createProduct>[0])
    }
  }

  const openEditProduct = (product: Product) => {
    setEditingProduct(product)
    setProductDialogOpen(true)
  }

  const tabs: { id: Tab; label: string; icon: React.ReactNode }[] = [
    { id: "products", label: "Productos", icon: <ShoppingBag className="h-4 w-4" /> },
    { id: "categories", label: "Categorías", icon: <Tag className="h-4 w-4" /> },
  ]

  return (
    <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      {/* Header */}
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-stone-800">Panel de administración</h1>
        <p className="text-stone-500 mt-1">Gestiona productos, categorías y pedidos.</p>
      </div>

      {/* Tabs */}
      <div className="flex gap-1 bg-stone-100 rounded-xl p-1 w-fit mb-8">
        {tabs.map((tab) => (
          <button
            key={tab.id}
            onClick={() => setActiveTab(tab.id)}
            className={`flex items-center gap-2 px-4 py-2 rounded-lg text-sm font-medium transition-colors ${
              activeTab === tab.id ? "bg-white text-stone-800 shadow-sm" : "text-stone-500 hover:text-stone-700"
            }`}
          >
            {tab.icon} {tab.label}
          </button>
        ))}
      </div>

      {/* Products tab */}
      {activeTab === "products" && (
        <div>
          <div className="flex justify-between items-center mb-4">
            <h2 className="font-semibold text-stone-700 text-lg">
              Productos <span className="text-stone-400 font-normal text-sm">({products?.length ?? 0})</span>
            </h2>
            <Dialog open={productDialogOpen} onOpenChange={(open) => { setProductDialogOpen(open); if (!open) setEditingProduct(null) }}>
              <DialogTrigger asChild>
                <button className="flex items-center gap-2 rounded-xl bg-primary-500 px-4 py-2 text-sm text-white font-medium hover:bg-primary-600 transition-colors">
                  <Plus className="h-4 w-4" /> Nuevo producto
                </button>
              </DialogTrigger>
              <DialogContent className="max-w-2xl max-h-[90vh] overflow-y-auto">
                <DialogHeader>
                  <DialogTitle>{editingProduct ? "Editar producto" : "Nuevo producto"}</DialogTitle>
                </DialogHeader>
                <ProductForm
                  product={editingProduct ?? undefined}
                  onSubmit={handleProductSubmit}
                  isLoading={createProductMutation.isPending || updateProductMutation.isPending}
                />
              </DialogContent>
            </Dialog>
          </div>

          <div className="bg-white rounded-2xl border border-stone-100 overflow-hidden">
            {loadingProducts ? (
              <div className="p-8 text-center text-stone-400">Cargando...</div>
            ) : (
              <table className="w-full text-sm">
                <thead className="bg-stone-50 text-stone-500 uppercase text-xs">
                  <tr>
                    <th className="text-left px-6 py-3">Nombre</th>
                    <th className="text-left px-6 py-3">Precio</th>
                    <th className="text-left px-6 py-3">Estado</th>
                    <th className="text-right px-6 py-3">Acciones</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-stone-50">
                  {products?.map((product) => (
                    <tr key={product.id} className="hover:bg-stone-50/50 transition-colors">
                      <td className="px-6 py-4">
                        <p className="font-medium text-stone-800">{product.name}</p>
                        <p className="text-stone-400 text-xs">{product.slug}</p>
                      </td>
                      <td className="px-6 py-4 text-stone-700 font-medium">
                        {formatPrice(product.price, product.currency)}
                      </td>
                      <td className="px-6 py-4">
                        <span className={`inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium ${
                          product.status === "ACTIVE" ? "bg-green-100 text-green-700" : "bg-stone-100 text-stone-500"
                        }`}>
                          {getStatusLabel(product.status)}
                        </span>
                      </td>
                      <td className="px-6 py-4 text-right">
                        <div className="flex items-center justify-end gap-2">
                          <button
                            onClick={() => openEditProduct(product)}
                            className="p-1.5 rounded-lg text-stone-400 hover:text-primary-500 hover:bg-primary-50 transition-colors"
                          >
                            <Pencil className="h-4 w-4" />
                          </button>
                          <button
                            onClick={() => {
                              if (confirm(`¿Eliminar "${product.name}"?`)) {
                                deleteProductMutation.mutate(product.id)
                              }
                            }}
                            className="p-1.5 rounded-lg text-stone-400 hover:text-red-500 hover:bg-red-50 transition-colors"
                          >
                            <Trash2 className="h-4 w-4" />
                          </button>
                        </div>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>
        </div>
      )}

      {/* Categories tab */}
      {activeTab === "categories" && (
        <div>
          <div className="flex justify-between items-center mb-4">
            <h2 className="font-semibold text-stone-700 text-lg">
              Categorías <span className="text-stone-400 font-normal text-sm">({categories?.length ?? 0})</span>
            </h2>
            <Dialog open={categoryDialogOpen} onOpenChange={setCategoryDialogOpen}>
              <DialogTrigger asChild>
                <button className="flex items-center gap-2 rounded-xl bg-primary-500 px-4 py-2 text-sm text-white font-medium hover:bg-primary-600 transition-colors">
                  <Plus className="h-4 w-4" /> Nueva categoría
                </button>
              </DialogTrigger>
              <DialogContent>
                <DialogHeader>
                  <DialogTitle>Nueva categoría</DialogTitle>
                </DialogHeader>
                <CategoryForm
                  onSubmit={(data) => createCategoryMutation.mutate(data)}
                  isLoading={createCategoryMutation.isPending}
                />
              </DialogContent>
            </Dialog>
          </div>

          <div className="bg-white rounded-2xl border border-stone-100 overflow-hidden">
            {loadingCategories ? (
              <div className="p-8 text-center text-stone-400">Cargando...</div>
            ) : (
              <table className="w-full text-sm">
                <thead className="bg-stone-50 text-stone-500 uppercase text-xs">
                  <tr>
                    <th className="text-left px-6 py-3">Nombre</th>
                    <th className="text-left px-6 py-3">Slug</th>
                    <th className="text-left px-6 py-3">Estado</th>
                    <th className="text-right px-6 py-3">Acciones</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-stone-50">
                  {categories?.map((cat) => (
                    <tr key={cat.id} className="hover:bg-stone-50/50 transition-colors">
                      <td className="px-6 py-4 font-medium text-stone-800">{cat.name}</td>
                      <td className="px-6 py-4 text-stone-400 font-mono text-xs">{cat.slug}</td>
                      <td className="px-6 py-4">
                        <span className={`inline-flex rounded-full px-2.5 py-0.5 text-xs font-medium ${
                          cat.active ? "bg-green-100 text-green-700" : "bg-stone-100 text-stone-500"
                        }`}>
                          {cat.active ? "Activa" : "Inactiva"}
                        </span>
                      </td>
                      <td className="px-6 py-4 text-right">
                        <button
                          onClick={() => {
                            if (confirm(`¿Eliminar "${cat.name}"?`)) {
                              deleteCategoryMutation.mutate(cat.id)
                            }
                          }}
                          className="p-1.5 rounded-lg text-stone-400 hover:text-red-500 hover:bg-red-50 transition-colors"
                        >
                          <Trash2 className="h-4 w-4" />
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>
        </div>
      )}
    </div>
  )
}
