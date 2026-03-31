"use client"

import { useForm } from "react-hook-form"
import { zodResolver } from "@hookform/resolvers/zod"
import { z } from "zod"

const schema = z.object({
  name: z.string().min(2, "Nombre obligatorio"),
  description: z.string().optional(),
  slug: z.string().min(2, "Slug obligatorio"),
})

type FormData = z.infer<typeof schema>

interface Props {
  onSubmit: (data: FormData) => void
  isLoading?: boolean
}

export function CategoryForm({ onSubmit, isLoading }: Props) {
  const { register, handleSubmit, formState: { errors }, setValue } = useForm<FormData>({
    resolver: zodResolver(schema),
  })

  const handleNameChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const slug = e.target.value.toLowerCase().replace(/\s+/g, "-").replace(/[^a-z0-9-]/g, "")
    setValue("slug", slug)
  }

  const inputClass = "w-full rounded-lg border border-stone-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-primary-400"

  return (
    <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">Nombre</label>
        <input {...register("name", { onChange: handleNameChange })} className={inputClass} />
        {errors.name && <p className="text-red-500 text-xs mt-1">{errors.name.message}</p>}
      </div>
      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">Slug</label>
        <input {...register("slug")} className={inputClass} />
        {errors.slug && <p className="text-red-500 text-xs mt-1">{errors.slug.message}</p>}
      </div>
      <div>
        <label className="block text-sm font-medium text-stone-700 mb-1">Descripción</label>
        <textarea {...register("description")} rows={2} className={inputClass} />
      </div>
      <button
        type="submit"
        disabled={isLoading}
        className="w-full rounded-xl bg-primary-500 py-2.5 text-white font-medium hover:bg-primary-600 disabled:opacity-60 transition-colors"
      >
        {isLoading ? "Guardando..." : "Crear categoría"}
      </button>
    </form>
  )
}
