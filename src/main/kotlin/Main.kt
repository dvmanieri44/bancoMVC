package br.com.daviEstudos

import br.com.daviEstudos.controller.ContaController
import br.com.daviEstudos.model.Conta
import br.com.daviEstudos.model.Transacao
import br.com.daviEstudos.view.MenuView
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Scanner


//Cliente, Conta, Transacao, Saque, Deposito e Historico.
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val scanner = Scanner(System.`in`)

    val viewConta = MenuView()

    val dataString = "2025-04-25T10:15:30"
    val dataParseada: LocalDateTime = LocalDateTime.parse(dataString)

    val dataAtual: LocalDate = LocalDate.now()


    var transacao= Transacao(dataAtual,10.0,"SAQUE")


    var listaTransacao = MutableList<Transacao>(0, { transacao })

    val contaUsuario = Conta("Davi Manieri",dataParseada,listaTransacao,10.0)

    val contaController = ContaController(viewConta,scanner,contaUsuario)

    contaController.inicializarServico()

}