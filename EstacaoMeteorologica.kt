class EstacaoMeteorologica {
    private val observers = mutableListOf<DisplayObserver>()
    private var temperatura: Double = 0.0

    fun registrar(observer: DisplayObserver) {
        observers.add(observer)
    }

    fun remover(observer: DisplayObserver) {
        observers.remove(observer)
    }

    fun notificar() {
        observers.forEach { it.exibir(temperatura) }
    }

    fun setTemperatura(t: Double) {
        temperatura = t
        notificar()
    }
}
