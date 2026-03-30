package org.example

fun main() {
    // Criando os pilotos com nome, idade e habilidade
    val pilotos = listOf(
        Piloto("WESLEY",  34, 98),
        Piloto("WILLIAN", 29, 95),
        Piloto("DO VALE",   38, 96),
        Piloto("ZOTTI",     26, 94),
        Piloto("LINDO",  42, 91),
    )

    // Criando os carros
    val carros = mutableListOf(
        Carro("FERRARI SF90",    pilotos[0], 88, 85, 80, 150, 3.2, 75),
        Carro("MUSTANG MACH1", pilotos[1], 90, 90, 85, 160, 3.5, 80),
        Carro("PORSCHE 911 GT3 RS", pilotos[2], 95, 92, 88, 155, 3.0, 90),
        Carro("UNO COM ESCADA",pilotos[3], 97, 95, 87, 145, 2.8, 88),
        Carro("FIAT MAREA TURBO",  pilotos[4], 85, 83, 82, 140, 3.1, 78),
    )

    // Criando a pista com os carros, número de voltas e clima
    val pista = Pista(carros, voltas = 10, clima = Clima.SECO)

    // Rodando a simulação e exibindo o resultado
    pista.simularCorrida()
    pista.exibirPlacar()
}
