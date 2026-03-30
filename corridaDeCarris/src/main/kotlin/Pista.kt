package org.example

import kotlin.random.Random

// Ela recebe a lista de carros, o número de voltas e o clima,
// e é responsável por simular a corrida e exibir o placar.
class Pista(
    val carros: MutableList<Carro>,
    val voltas: Int,
    val clima: Clima
) {
    val posicoes = mutableListOf<Carro>()

    fun simularCorrida() {
        println("=== CORRIDA INICIADA | $voltas voltas | Clima: $clima ===\n")  //aqui usei ia pra fazer um painel bonitinho kkkkkkkkk, \n é pra iniciar uma nova linha


        // Loop principal pra contar as voltas da corrida
        for (v in 1..voltas) { //v seria VOLTA
            println("-- Volta $v --")

            // Loop pelos carros
            for (carro in carros) {
                if (carro.eliminado) continue  // Pula carros já eliminados

                // Verifica combustível
                carro.combustivel -= carro.consumo
                if (carro.combustivel <= 0) {
                    println("  ${carro.piloto.nome} ficou sem combustivel!")
                    carro.eliminado = true
                    continue
                }

                // Verifica desgaste mecânico (número aleatório entre 1 e 9)
                carro.danoAtual += Random.nextInt(1, 10)
                if (carro.danoAtual >= carro.resistencia) {
                    println("  ${carro.piloto.nome} teve falha mecanica!")
                    carro.eliminado = true
                    continue
                }

                // Fator clima — when é como um switch/case em Kotlin
                val fatorClima = when (clima) {
                    Clima.SECO    -> 1.0
                    Clima.CHUVA   -> 0.85 + carro.freio * 0.001
                    Clima.NEBLINA -> 0.90 + carro.piloto.habilidade * 0.0005
                }

                // Pontuação da volta — cada atributo tem um peso diferente
                val base = carro.velocidade * 0.30 +
                        carro.aceleracao  * 0.25 +
                        carro.freio       * 0.15 +
                        carro.resistencia * 0.10 +
                        carro.piloto.habilidade * 0.20

                // Número aleatório para simular imprevistos na pista
                val ruido = Random.nextDouble(0.90, 1.10)

                carro.pontos += base * fatorClima * ruido
                carro.voltas++
            }
        }

        // Ordena as posições usando bubble sort simples
        // Primeiro critério: mais voltas. Em empate: mais pontos
        posicoes.addAll(carros)

        for (i in 0 until posicoes.size - 1) {
            for (j in 0 until posicoes.size - 1 - i) {
                val atual    = posicoes[j]
                val proximo  = posicoes[j + 1]
                val trocar   = atual.voltas < proximo.voltas ||
                        (atual.voltas == proximo.voltas && atual.pontos < proximo.pontos)
                if (trocar) {
                    posicoes[j]     = proximo
                    posicoes[j + 1] = atual
                }
            }
        }
    }

    //aqui tbm usei ia pra faazer
    fun exibirPlacar() {
        println("\n====== PLACAR FINAL ======")
        println("%-4s %-12s %-15s %-8s %-8s".format("POS", "PILOTO", "CARRO", "VOLTAS", "PONTOS"))
        println("-".repeat(50))

        // Loop com índice para mostrar a posição de cada carro
        for (i in 0 until posicoes.size) {
            val carro  = posicoes[i]
            val status = if (carro.eliminado) " [OUT]" else ""
            println(
                "%-4s %-12s %-15s %-8d %.1f%s".format(
                    "${i + 1}o", carro.piloto.nome, carro.nome,
                    carro.voltas, carro.pontos, status
                )
            )
        }
        println("==========================")
    }
}