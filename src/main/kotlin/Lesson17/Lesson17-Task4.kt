package org.example.Lesson17

class Parcel(
    val trackingNumber: Int,
    startLocation: String,
) {
    var movesCount: Int = 0
        private set

    var location: String = startLocation
        set(value) {
            if (value != field) {
                movesCount++
                totalMoves++
                field = value
            }
        }

    companion object {
        var totalMoves: Int = 0
            private set
    }
}

fun main() {
    val parcel = Parcel(trackingNumber = 1002, startLocation = "Warehouse A")

    println("Start: number=${parcel.trackingNumber}, location=${parcel.location}, total=${Parcel.totalMoves}")

    parcel.location = "Sorting Center"
    parcel.location = "Delivery Hub"
    parcel.location = "Delivery Hub"
    parcel.location = "Courier"

    println("End: number=${parcel.trackingNumber}, location=${parcel.location}, total=${Parcel.totalMoves}")
}