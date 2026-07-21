import Link from "next/link";

export default function Home() {
  return (
    <main>
      <section
        className="relative min-h-screen bg-cover bg-center"
        style={{
          backgroundImage:
            "url('https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1920&q=80')",
        }}
      >
       <div className="absolute inset-0 bg-black/70"></div>

        <div className="relative flex flex-col items-center justify-center min-h-screen text-center text-white">
          <h1 className="text-6xl font-bold">
            ನಮ್ಮ ಮಲೆನಾಡು
          </h1>

          <p className="mt-4 text-xl">
            The Land of Coffee, Mist & Mountains, Discover Homestays, Coffee Estates and Hidden Escapes
          </p>

          <div className="mt-8 flex gap-4">
            <Link
              href="/register"
              className="bg-green-600 text-white px-6 py-3 rounded-lg hover:bg-green-700"
            >
              Register
            </Link>

            <Link
              href="/login"
              className="bg-white text-green-600 px-6 py-3 rounded-lg hover:bg-gray-100"
            >
              Login
            </Link>
          </div>
        </div>
      </section>
    </main>
  );
}