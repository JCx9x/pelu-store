import crypto from "crypto"
import { NextResponse } from "next/server"

// Ensure this route runs in the Node.js runtime (not Edge)
export const runtime = "nodejs"

const CLOUD_NAME = "dwwizkyyu"

export async function GET() {
  const apiKey = process.env.CLOUDINARY_API_KEY
  const apiSecret = process.env.CLOUDINARY_API_SECRET

  if (!apiKey || !apiSecret) {
    console.error("[Cloudinary] Missing env vars:", { apiKey: !!apiKey, apiSecret: !!apiSecret })
    return NextResponse.json(
      { error: "Cloudinary credentials not set in environment" },
      { status: 500 }
    )
  }

  const timestamp = Math.round(Date.now() / 1000)

  // Cloudinary signature: SHA-256 of sorted params + api_secret
  const paramsToSign = `folder=pelustore&timestamp=${timestamp}`
  const signature = crypto
    .createHash("sha256")
    .update(paramsToSign + apiSecret)
    .digest("hex")

  return NextResponse.json({ timestamp, signature, apiKey, cloudName: CLOUD_NAME })
}
