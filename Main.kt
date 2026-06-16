fun main() {
    val estacao = EstacaoMeteorologica()

    estacao.registrar(DisplayCelsius())
    estacao.registrar(DisplayFahrenheit())

    estacao.setTemperatura(25.0)
    estacao.setTemperatura(30.0)
}
