"use client"

import { useRef, useState } from "react"
import { Upload, X, Loader2, Star } from "lucide-react"

interface Props {
  value: string[]
  onChange: (urls: string[]) => void
}

export function ImageUpload({ value, onChange }: Props) {
  const [uploading, setUploading] = useState(false)
  const [error, setError] = useState<string | null>(null)
  const inputRef = useRef<HTMLInputElement>(null)

  const uploadFile = async (file: File): Promise<string> => {
    // Get signature + credentials from server — the API secret never leaves the server
    const signRes = await fetch("/api/cloudinary/sign")
    const signData = await signRes.json()
    if (!signRes.ok) {
      throw new Error(signData?.error ?? `Error ${signRes.status} al obtener la firma`)
    }
    const { timestamp, signature, apiKey, cloudName } = signData

    const form = new FormData()
    form.append("file", file)
    form.append("timestamp", String(timestamp))
    form.append("signature", signature)
    form.append("api_key", apiKey)
    form.append("folder", "pelustore")

    const uploadRes = await fetch(
      `https://api.cloudinary.com/v1_1/${cloudName}/image/upload`,
      { method: "POST", body: form }
    )
    if (!uploadRes.ok) throw new Error("Error al subir la imagen a Cloudinary")

    const data = await uploadRes.json()
    return data.secure_url as string
  }

  const handleFiles = async (files: FileList | null) => {
    if (!files || files.length === 0) return
    setError(null)
    setUploading(true)
    try {
      const urls = await Promise.all(Array.from(files).map(uploadFile))
      onChange([...value, ...urls])
    } catch (err) {
      setError(err instanceof Error ? err.message : "Error al subir la imagen")
    } finally {
      setUploading(false)
      if (inputRef.current) inputRef.current.value = ""
    }
  }

  const removeImage = (index: number) => {
    onChange(value.filter((_, i) => i !== index))
  }

  // Move image to index 0 to make it the primary/cover image
  const setPrimary = (index: number) => {
    if (index === 0) return
    const next = [...value]
    const [selected] = next.splice(index, 1)
    next.unshift(selected)
    onChange(next)
  }

  return (
    <div className="space-y-3">
      {/* Image grid */}
      {value.length > 0 && (
        <div className="space-y-2">
          <p className="text-xs text-stone-400">
            La primera imagen es la <span className="font-semibold text-amber-500">principal</span>. Pulsa la estrella en cualquier imagen para establecerla como portada.
          </p>
          <div className="flex flex-wrap gap-3">
            {value.map((url, index) => (
              <div key={url} className="relative group flex-shrink-0">
                <div className={`h-24 w-24 rounded-lg overflow-hidden border-2 transition-colors ${index === 0 ? "border-amber-400" : "border-stone-200"}`}>
                  <img
                    src={url}
                    alt={`Imagen ${index + 1}`}
                    className="h-full w-full object-cover"
                  />
                </div>

                {/* Primary badge */}
                {index === 0 && (
                  <span className="absolute bottom-1 left-1 bg-amber-400 text-white text-[10px] font-bold px-1.5 py-0.5 rounded leading-none">
                    Principal
                  </span>
                )}

                {/* Set as primary button */}
                {index !== 0 && (
                  <button
                    type="button"
                    title="Establecer como imagen principal"
                    onClick={() => setPrimary(index)}
                    className="absolute bottom-1 left-1 h-5 w-5 rounded bg-white/80 text-stone-400 flex items-center justify-center opacity-0 group-hover:opacity-100 hover:text-amber-400 transition-all shadow"
                  >
                    <Star className="h-3 w-3" />
                  </button>
                )}

                {/* Remove button */}
                <button
                  type="button"
                  title="Eliminar imagen"
                  onClick={() => removeImage(index)}
                  className="absolute -top-1.5 -right-1.5 h-5 w-5 rounded-full bg-red-500 text-white flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity shadow"
                >
                  <X className="h-3 w-3" />
                </button>
              </div>
            ))}
          </div>
        </div>
      )}

      {/* Upload trigger */}
      <input
        ref={inputRef}
        type="file"
        accept="image/*"
        multiple
        className="hidden"
        onChange={(e) => handleFiles(e.target.files)}
      />
      <button
        type="button"
        onClick={() => inputRef.current?.click()}
        disabled={uploading}
        className="flex items-center justify-center gap-2 w-full border-2 border-dashed border-stone-300 rounded-lg px-4 py-4 text-sm text-stone-500 hover:border-primary-400 hover:text-primary-500 disabled:opacity-60 disabled:cursor-not-allowed transition-colors"
      >
        {uploading ? (
          <>
            <Loader2 className="h-4 w-4 animate-spin" />
            Subiendo a Cloudinary...
          </>
        ) : (
          <>
            <Upload className="h-4 w-4" />
            {value.length > 0 ? "Añadir más imágenes" : "Subir imágenes"}
          </>
        )}
      </button>

      {error && <p className="text-xs text-red-500">{error}</p>}
    </div>
  )
}
