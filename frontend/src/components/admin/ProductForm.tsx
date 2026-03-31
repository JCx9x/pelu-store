"use client"

import { useForm } from "react-hook-form"
import { zodResolver } from "@hookform/resolvers/zod"
import { z } from "zod"
import { useCategories } from "@/hooks/useCategories"
import type { Product } from "@/types"

const schema = z.object({
  name: z.string().min(2, "Nombre obligatorio"),
  description: z.string().optional(),
  slug: z.string().min(2, "Slug obligatorio"),
  price: z.coerce.number().positive("El precio debe ser positivo"),
  currency: z.string().default("EUR"),
  categoryId: z.string().uuid("Selecciona una categoría"),
  status: z.enum(["ACTIVE", "INACTIVE"]).default("ACTIVE"),
  imageUrls: z.string().optional(),
})

type FormData = z.infer<typeof schema>

interface Props {
  product?: Product
  onSubmit: (data: Partial<Product>) => void
  isLoading?: boolean
}

export function ProductForm({ product, onSubmit, isLoading }: Props) {
  const { data: categories } = useCategories()

  const { register, handleSubmit, formState: { errors }, setValue, watch } = useForm<FormData>({
    resolver: zodResolver(schema),
    defaultValues: {
      name: product?.name ?? "",
      description: product?.description ?? "",
      slug: product?.slug ?? "",
      price: product?.price ?? 0,
      currency: product?.currency ?? "EUR",
      categoryId: product?.categoryId ?? "",
      status: product?.status ?? "ACTIVE",
      imageUrls: product?.imageUrls?.join(", ") ?? "",
    },
  })

  const handleNameChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const slug = e.target.value.toLowerCase().replace(/\s+/g, "-").replace(/[^a-z0-9-]/g, "")
    if (!product) setValue("slug", slug)
  }

  const handleFormSubmit = (data: FormData) => {
    const imageUrls = data.imageUrls
      ? data.imageUrls.split(",").map((u) => u.trim()).filter(Boolean)
      : []
    onSubmit({ ...data, imageUrls })
  }

  const inputClass = "w-full rounded-lg border border-stone-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-primary-400"
  const errorClass = "text-red-500 text-xs mt-1"

  return (
    <form onSubmit={handleSubmit(handleFormSubmit)} className="space-y-4">
      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">Nombre</label>
        <input {...register("name", { onChange: handleNameChange })} className={inputClass} />
        {errors.name && <p className={errorClass}>{errors.name.message}</p>}
      </div>

      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">Slug</label>
        <input {...register("slug")} className={inputClass} />
        {errors.slug && <p className={errorClass}>{errors.slug.message}</p>}
      </div>

      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">Descripción</label>
        <textarea {...register("description")} rows={3} className={inputClass} />
      </div>

      <div className="grid grid-cols-2 gap-3">
        <div>
          <label className="block text-sm font-medium text-stone-700 mb-1">Precio (€)</label>
          <input type="number" step="0.01" {...register("price")} className={inputClass} />
          {errors.price && <p className={errorClass}>{errors.price.message}</p>}
        </div>
        <div>
          <label className="block text-sm font-medium text-stone-700 mb-1">Estado</label>
          <select {...register("status")} className={inputClass}>
            <option value="ACTIVE">Activo</option>
            <option value="INACTIVE">Inactivo</option>
          </select>
        </div>
      </div>

      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">Categoría</label>
        <select {...register("categoryId")} className={inputClass}>
          <option value="">Seleccionar categoría</option>
          {categories?.map((cat) => (
            <option key={cat.id} value={cat.id}>{cat.name}</option>
          ))}
        </select>
        {errors.categoryId && <p className={errorClass}>{errors.categoryId.message}</p>}
      </div>

      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">
          URLs de imágenes <span className="text-stone-400">(separadas por coma)</span>
        </label>
        <input {...register("imageUrls")} className={inputClass} placeholder="https://..., https://..." />
      </div>

      <button
        type="submit"
        disabled={isLoading}
        className="w-full rounded-xl bg-primary-500 py-2.5 text-white font-medium hover:bg-primary-600 disabled:opacity-60 transition-colors"
      >
        {isLoading ? "Guardando..." : product ? "Actualizar producto" : "Crear producto"}
      </button>
    </form>
  )
}
