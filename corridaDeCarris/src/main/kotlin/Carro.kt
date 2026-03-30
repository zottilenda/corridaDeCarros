package org.example

class Carro(
    // Atributos fixos — definidos na criação do carro (val = não muda)
    val nome: String,
    val piloto: Piloto,
    val velocidade: Int,   // Velocidade máxima (1 a 100)
    val aceleracao: Int,   // Capacidade de acelerar (1 a 100)
    val freio: Int,        // Qualidade do freio — importa mais na chuva (1 a 100)
    val tanque: Int,       // Capacidade total de combustível em litros
    val consumo: Double,   // Litros gastos por volta
    val resistencia: Int   // Durabilidade mecânica (1 a 100)
) {
    // Atributos que mudam durante a corrida (var = mutáveis)
    var combustivel = tanque.toDouble()
    var danoAtual   = 0                  // Acumula desgaste a cada volta
    var eliminado   = false              // Vira true se quebrar ou ficar sem combustível
    var pontos      = 0.0                // Pontuação acumulada ao longo das voltas
    var voltas      = 0                  // Contador de voltas completadas
}
