package org.example.Lesson18

abstract class Parcel {
    abstract fun surfaceArea(): Double
}

class RectangualarParcel(
    val length: Double,
    val width: Double,
    val height: Double,
) : Parcel() {
    override fun surfaceArea(): Double {
        return 2 * (length * width + length * height + width * height)
    }
}

class CubeParcel(
    val edge: Double,
) : Parcel() {
    override fun surfaceArea(): Double {
        return 6 * edge * edge
    }
}

fun main() {
    val parcels: List<Parcel> = listOf(
        RectangualarParcel(length = 10.0, width = 5.0, height = 4.0),
        CubeParcel(edge = 6.0),
        RectangualarParcel(length = 8.5, width = 3.0, height = 2.0),
    )

    for (parcel in parcels) {
        println("Surface area = ${parcel.surfaceArea()}")
    }
}