import type { Config } from 'tailwindcss'

const config: Config = {
  content: [
    './src/pages/**/*.{js,ts,jsx,tsx,mdx}',
    './src/components/**/*.{js,ts,jsx,tsx,mdx}',
    './src/app/**/*.{js,ts,jsx,tsx,mdx}',
  ],
  theme: {
    extend: {
      colors: {
        primary: {
          DEFAULT: '#b90064',
          // Numeric scale for backward compat (all remapped to fuchsia palette)
          50:  '#fce7f0',
          100: '#f9cedf',
          200: '#f3a0c1',
          300: '#e96da1',
          400: '#d93c82',
          500: '#b90064',  // main
          600: '#9e0057',  // hover
          700: '#830049',
          // Semantic tokens
          container: '#e6007e',
          fixed:     '#ffd9e2',
          dim:       '#ffb0c9',
          on:        '#ffffff',
        },
        accent: {
          // Remapped to fuchsia tones so old `from-primary-50 to-accent-100` gradients
          // show the new brand palette instead of purple
          100: '#fce7f0',
          300: '#f2a0c0',
          400: '#e6007e',
        },
        secondary: {
          DEFAULT: '#5f5e5e',
          container: '#e2dfde',
          on: '#1b1c1b',
          'on-container': '#1b1c1b',
        },
        surface: {
          DEFAULT:   '#fbf9f7',
          dim:       '#dbdad8',
          bright:    '#fbf9f7',
          low:       '#f5f3f1',
          container: '#efedec',
          high:      '#eae8e6',
          highest:   '#e4e2e0',
          lowest:    '#ffffff',
        },
        outline: {
          DEFAULT: '#8e6f77',
          variant: '#e2bdc7',
        },
        'on-surface': {
          DEFAULT: '#1b1c1b',
          variant: '#5a3f47',
        },
        error: {
          DEFAULT: '#ba1a1a',
          container: '#ffdad6',
        },
      },
      fontFamily: {
        serif: ['var(--font-noto-serif)', 'Georgia', 'serif'],
        sans:  ['var(--font-manrope)', 'system-ui', 'sans-serif'],
      },
      scale: {
        103: '1.03',
      },
      boxShadow: {
        editorial:    '0 20px 50px rgba(27, 28, 27, 0.04)',
        'editorial-md': '0 8px 30px rgba(27, 28, 27, 0.06)',
      },
    },
  },
  plugins: [],
}
export default config
