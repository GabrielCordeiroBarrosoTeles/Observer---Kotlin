class DisplayFahrenheit : DisplayObserver {
    override fun exibir(temperatura: Double) {
        val fahrenheit = temperatura * 1.8 + 32
        println("Temperatura: %.1f °F".format(fahrenheit))
    }
}
