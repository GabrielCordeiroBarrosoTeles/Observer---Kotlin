# Observer — Exercício Prático

Uma estação meteorológica mede a temperatura. Quando a temperatura muda, diferentes displays devem ser atualizados automaticamente.

## Tarefa

1. Crie a interface `DisplayObserver` com o método `exibir(double temperatura)`.

2. Crie a classe `EstacaoMeteorologica` (Subject) com:
   - `registrar()`, `remover()`, `notificar()`
   - `setTemperatura(double t)` → chama `notificar()` ao mudar o valor

3. Implemente dois observers concretos:
   - `DisplayCelsius` → exibe `Temperatura: XX.X °C`
   - `DisplayFahrenheit` → converte e exibe `Temperatura: XX.X °F`

4. No `main`, registre os dois displays e chame `setTemperatura(25.0)` e `setTemperatura(30.0)`.

> **Dica:** °F = °C × 1.8 + 32
