class DisplayCelsius : DisplayObserver {
    override fun exibir(temperatura: Double) {
        println("Temperatura: %.1f °C".format(temperatura))
    }
}
