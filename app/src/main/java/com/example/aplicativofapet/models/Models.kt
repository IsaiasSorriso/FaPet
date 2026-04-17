package com.example.aplicativofapet.models

import java.util.Date

data class Product(
    var id: String = "",
    var name: String = "",
    var quantity: Int = 0,
    var price: Double = 0.0,
    var category: String = ""
)

data class Sale(
    var id: String = "",
    var productName: String = "",
    var quantity: Int = 0,
    var totalPrice: Double = 0.0,
    var date: Date = Date(),
    var customerName: String = ""
)

data class Donation(
    var id: String = "",
    var petName: String = "",
    var donorName: String = "",
    var date: Date = Date(),
    var amount: Double = 0.0
)

data class Delivery(
    var id: String = "",
    var orderId: String = "",
    var address: String = "",
    var status: String = "",
    var trackingCode: String = ""
)

data class Partner(
    var id: String = "",
    var name: String = "",
    var type: String = "",
    var contact: String = "",
    var address: String = ""
)

data class Service(
    var id: String = "",
    var name: String = "",
    var price: Double = 0.0,
    var durationMinutes: Int = 0,
    var category: String = ""
)

data class Pet(
    var id: String = "",
    var name: String = "",
    var species: String = "",
    var age: Int = 0,
    var breed: String = ""
)
