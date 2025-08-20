class Funcionário (var nome: String, val salário_base: Double){
    val valor_hora: Double //Pode ser var aqui
    
    init{
        valor_hora = salário_base/160
    }
}

class FolhaDePagamento (val funcionario: Funcionário, var valor_pagamento:  ){
    fun calcula_pagamento(acerto_de_contas: (Double) -> Double): Double{
        println(acerto_de_contas)
    }

    fun acerto_de_contas(funcionario: Funcionário, horas_trabalho: Int): Double{
        return funcionario.valor_hora * horas_trabalho
    }

}