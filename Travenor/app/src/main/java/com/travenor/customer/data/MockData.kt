package com.travenor.customer.data

import com.travenor.customer.domain.model.Destination
import com.travenor.customer.domain.model.BookingRequest
import com.travenor.customer.domain.model.RequestStatus

object MockData {
    val destinations: List<Destination> = generateDestinations()

    private fun generateDestinations(): List<Destination> {
        val destinations = mutableListOf<Destination>()
        
        val indianCities = listOf("Delhi", "Mumbai", "Bangalore", "Kolkata", "Chennai", "Jaipur", "Udaipur", "Goa", "Manali", "Rishikesh", "Varanasi", "Agra", "Kerala", "Ladakh", "Sikkim")
        val asianCities = listOf("Tokyo", "Kyoto", "Osaka", "Bangkok", "Phuket", "Bali", "Singapore", "Hanoi", "Ho Chi Minh", "Seoul", "Beijing", "Shanghai", "Hong Kong", "Kathmandu", "Colombo")
        val europeanCities = listOf("Paris", "London", "Rome", "Venice", "Florence", "Barcelona", "Madrid", "Amsterdam", "Berlin", "Munich", "Prague", "Vienna", "Budapest", "Santorini", "Athens", "Zurich", "Lisbon")
        
        val categories = listOf("City", "Beach", "Mountain", "History", "Forest")
        val images = listOf(
             "https://images.unsplash.com/photo-1537996194471-e657df975ab4", // Bali
             "https://images.unsplash.com/photo-1502602898657-3e91760cbb34", // Paris
             "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e", // Kyoto
             "https://images.unsplash.com/photo-1579621970563-ebec7560bb3e", // Alice Springs
             "https://images.unsplash.com/photo-1552668582-7ab982b52504", // Amazon
             "https://images.unsplash.com/photo-1524492412937-b28074a5d7da", // India Taj
             "https://images.unsplash.com/photo-1512453979798-5ea904ac2294", // Bangkok
             "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4", // Resort
             "https://images.unsplash.com/photo-1476514525535-07fb3b4ae5f1", // Switzerland
             "https://images.unsplash.com/photo-1499856871940-a09627c6d7db"  // Paris 2
        )

        var idCounter = 1

        // Helper to add destinations
        fun addBatch(cities: List<String>, location: String) {
            cities.forEach { city ->
                // Add 2-3 variations per city to reach 100+
                repeat(2 + (idCounter % 2)) {
                    val category = categories.random()
                    val price = (100..2000).random().toDouble()
                    val rating = 3.5 + (Math.random() * 1.5)
                    
                    destinations.add(
                        Destination(
                            id = idCounter.toString(),
                            name = "$city ${listOf("Escape", "Adventure", "Resort", "City Tour", "Hidden Gem", "Palace", "Retreat").random()}",
                            location = location,
                            city = city,
                            imageUrl = images.random(),
                            rating = String.format("%.1f", rating).toDouble(),
                            reviewCount = (50..3000).random(),
                            pricePerPerson = price,
                            description = "Explore the beauty of $city in $location. This $category destination offers unforgettable experiences.",
                            category = category,
                            visitorCount = (10..500).random()
                        )
                    )
                    idCounter++
                }
            }
        }

        addBatch(indianCities, "India")
        addBatch(asianCities, "Asia")
        addBatch(europeanCities, "Europe")

        return destinations
    }

    fun getBookings(userId: String) = listOf(
        BookingRequest(
            id = "req_1",
            customerId = userId,
            customerName = "Test User",
            destinationId = "1",
            destinationName = "Kolkata Reservoir",
            destinationLocation = "India",
            price = 450.0,
            status = RequestStatus.ACCEPTED,
            createdAt = System.currentTimeMillis() - 86400000 // 1 day ago
        ),
        BookingRequest(
            id = "req_2",
            customerId = userId,
            customerName = "Test User",
            destinationId = "2", 
            destinationName = "Bombay Tirtugas",
            destinationLocation = "India",
            price = 890.0,
            status = RequestStatus.PENDING,
            createdAt = System.currentTimeMillis() - 172800000 // 2 days ago
        )
    )
}
