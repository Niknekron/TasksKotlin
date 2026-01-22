package org.example.Lesson19

enum class AmmoType(val damage: Int) {
    BLUE(5),
    GREEN(10),
    RED(20),
}

class Tank {

    private var currentAmmo: AmmoType? = null

    fun arm(ammo: AmmoType) {
        currentAmmo = ammo
        println("Tank armed with ${ammo.name} ammo (damage = ${ammo.damage})")
    }

    fun shoot() {
        val ammo = currentAmmo
        if (ammo == null) {
            println("Click! Tank is not loaded.")
            return
        }

        println("Boom! Damage = ${ammo.damage}")
        currentAmmo = null
    }
}

fun main() {
    val tank = Tank()

    tank.shoot()

    tank.arm(AmmoType.BLUE)
    tank.shoot()

    tank.arm(AmmoType.GREEN)
    tank.shoot()

    tank.arm(AmmoType.RED)
    tank.shoot()
}