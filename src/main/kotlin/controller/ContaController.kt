package br.com.daviEstudos.controller

import br.com.daviEstudos.model.Conta
import br.com.daviEstudos.model.Transacao
import br.com.daviEstudos.view.MenuView
import java.time.LocalDate


class ContaController(
    val viewConta: MenuView,
    val scanner: java.util.Scanner,
    var conta: Conta
) {
    var controleNavigation:Int = 0


    fun inicializarServico(){
        viewConta.boasVindas()

        do {

            viewConta.menuInicial()
            controleNavigation = scanner.nextInt()
            scanner.nextLine()

            when(controleNavigation){
                1 -> {
                    viewConta.verSaldo(conta.nome,conta.contaCorrente)
                }

                2 -> {
                    viewConta.quantidadeSaque(conta.nome)
                    val quantidade = scanner.nextDouble()
                    scanner.nextLine()
                    if(quantidade>conta.contaCorrente){
                        viewConta.quantidadeIndisponivel()
                    }else{

                        val dataAtual: LocalDate = LocalDate.now()

                        var transacaoNova = Transacao(dataAtual,quantidade,"SAQUE")

                        conta.transacao.add(transacaoNova)
                        conta.contaCorrente -= quantidade

                        viewConta.sucessodeSaque(conta.nome)
                    }



                }

                3 -> {

                    viewConta.quantidadeDeposito(conta.nome)
                    val quantidade = scanner.nextDouble()
                    scanner.nextLine()

                    val dataAtual: LocalDate = LocalDate.now()

                    val transacaoNova = Transacao(dataAtual,quantidade,"DEPOSITO")

                    conta.transacao.add(transacaoNova)

                    conta.contaCorrente += quantidade

                    viewConta.sucessodeDeposito(conta.nome)

                }

                4 -> {

                    viewConta.historicoTransacoes(conta)

                }
            }


        }while (controleNavigation !=0)




    }


}