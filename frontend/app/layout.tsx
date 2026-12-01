import './globals.css';
export const metadata = { title: 'ProdWatch X | Operations Command', description: 'Production operations and database reliability console' };
export default function RootLayout({ children }: Readonly<{children: React.ReactNode}>) {
  return <html lang="en"><body>{children}</body></html>;
}
