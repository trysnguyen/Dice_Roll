package lab.phatdev.demo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform