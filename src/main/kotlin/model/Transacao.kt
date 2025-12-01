package br.com.daviEstudos.model

import java.time.LocalDate

class Transacao(
    var data: LocalDate,
    var valor: Double,
    var tipo: String
    ) {
}