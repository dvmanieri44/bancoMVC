package br.com.daviEstudos.view

import br.com.daviEstudos.model.Conta
import br.com.daviEstudos.model.Transacao

class MenuView {

    fun menuInicial(){
        println("1. Ver saldo da conta corrente\n" +
                "2. Sacar dinheiro da conta\n" +
                "3. Depositar dinheiro na conta\n" +
                "4. Ver historico de transações\n" +
                "0. Sair")

    }

    fun verSaldo(nome:String,saldoConta: Double){
        println("\n $nome o saldo da sua conta é R$ $saldoConta")
    }

    fun boasVindas(){
        println("=== Seja bem vindo ao DavBank! ===")
    }

    fun quantidadeSaque(nome:String){
        println("\n $nome quando você deseja sacar da sua conta?")
    }

    fun quantidadeDeposito(nome:String){
        println("\n $nome quando você deseja depositar da sua conta?")
    }

    fun sucessodeSaque(nome:String){
        println("\n $nome dinheiro retirado!")
    }
    fun sucessodeDeposito(nome:String){
        println("\n $nome dinheiro depositado!")
    }

    fun quantidadeIndisponivel(){
        println("Saldo insuficiente!")
    }

    fun historicoTransacoes(conta: Conta){

        var contador = 1

        println("\n${conta.nome } nascido em ${conta.dataNascimento} \n ")
        println("\n=== HISTÓRICO DE TODAS AS TRANSAÇÕES === \n")
        conta.transacao?.forEach {
            println(" === Item $contador ===")
            if(it.tipo.equals("SAQUE")){
                println("Valor retirado: -R$ ${it.valor}")
            }else{
                println("Valor depositado: +R$ ${it.valor}")
            }
            println("No dia: ${it.data}")
            contador++
        }
        contador = 1

        println("\n \n")

    }


}