package br.edu.up.desafioparaosalunos
import kotlinx.serialization.Serializable

@Serializable
class Personagem(
    var nome: String,
    var especie: String,
    var classe: String,
    var level: Int
) {
}