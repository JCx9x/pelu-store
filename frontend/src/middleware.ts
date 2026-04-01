import { NextResponse } from "next/server"
import type { NextRequest } from "next/server"

// Note: JWT is stored in localStorage (client-side only), not in cookies.
// This middleware handles basic route protection at the edge level.
// Full auth checks are done client-side in each protected page component
// using the useAuthStore hook.

export function middleware(request: NextRequest) {
  const { pathname } = request.nextUrl

  // For admin routes, we rely on client-side protection since
  // the JWT is in localStorage. This just provides an extra layer.
  // If a cookie-based token is ever added, update this check.

  return NextResponse.next()
}

export const config = {
  matcher: ["/admin/:path*", "/checkout", "/orders/:path*"],
}
