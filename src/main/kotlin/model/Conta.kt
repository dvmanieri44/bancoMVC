package br.com.daviEstudos.model

import java.time.LocalDateTime

class Conta(
    var nome: String,
    var dataNascimento: LocalDateTime,
    var transacao: MutableList<Transacao>,
    var contaCorrente: Double
) {



}