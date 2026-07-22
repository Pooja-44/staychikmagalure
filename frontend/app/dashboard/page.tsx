"use client";

import { useEffect } from "react";
import { useRouter } from "next/navigation";

export default function Dashboard() {

  const router = useRouter();

  useEffect(() => {
    const token = localStorage.getItem("token");

    if (!token) {
      router.push("/login");
    }
  }, [router]);

  return (
    <div className="min-h-screen bg-gray-100">

      {/* Hero Section */}
      <div
        className="h-[400px] bg-cover bg-center relative"
        style={{
          backgroundImage:
            "url('https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1920&q=80')",
        }}
      >
        <div className="absolute inset-0 bg-black/50"></div>

        {/* Logout Button */}
        <div className="absolute top-6 right-6 z-10">
          <button
            onClick={() => {
              localStorage.removeItem("token");
              router.push("/login");
            }}
            className="bg-red-600 text-white px-4 py-2 rounded-lg hover:bg-red-700"
          >
            Logout
          </button>
        </div>

        <div className="relative h-full flex flex-col justify-center items-center text-white text-center">

          <h1 className="text-5xl font-bold">
            ಕಾಫಿ ನಾಡಿಗೆ ಸುಸ್ವಾಗತ
          </h1>

          <p className="mt-4 text-xl">
            Welcome to the Land of Coffee
          </p>

          <p className="mt-4 text-xl">
            Explore Coffee Estates, Hills & Hidden Escapes
          </p>

        </div>
      </div>

      {/* Featured Places */}
      <div className="max-w-6xl mx-auto py-12 px-4">

        <h2 className="text-3xl font-bold mb-8">
          Featured Destinations
        </h2>

        <div className="grid md:grid-cols-3 gap-6">

          <div className="bg-white rounded-xl shadow-lg overflow-hidden">
            <img
              src="https://images.unsplash.com/photo-1500530855697-b586d89ba3ee"
              alt="Coffee Estate"
              className="w-full h-52 object-cover"
            />
            <div className="p-4">
              <h3 className="font-bold text-xl">
                Coffee Estates
              </h3>
              <p className="text-gray-600 mt-2">
                Experience the aroma of Chikkamagaluru coffee plantations.
              </p>
            </div>
          </div>

          <div className="bg-white rounded-xl shadow-lg overflow-hidden">
            <img
              src="https://images.unsplash.com/photo-1501785888041-af3ef285b470"
              alt="Misty Mountains"
              className="w-full h-52 object-cover"
            />
            <div className="p-4">
              <h3 className="font-bold text-xl">
                Misty Mountains
              </h3>
              <p className="text-gray-600 mt-2">
                Discover scenic hills and beautiful trekking routes.
              </p>
            </div>
          </div>

          <div className="bg-white rounded-xl shadow-lg overflow-hidden">
            <img
              src="https://images.unsplash.com/photo-1464822759023-fed622ff2c3b"
              alt="Nature Retreats"
              className="w-full h-52 object-cover"
            />
            <div className="p-4">
              <h3 className="font-bold text-xl">
                Nature Retreats
              </h3>
              <p className="text-gray-600 mt-2">
                Relax in peaceful homestays surrounded by greenery.
              </p>
            </div>
          </div>

        </div>
      </div>

    </div>
  );
}