class Menu(private val controle: Controle_gastos) {

        fun iniciar() {

            while (true) {

                exibirMenu()

                when (lerOpcao()) {
                    1 -> adicionarGasto()
                    2 -> mostrarGastos()
                    3 -> mostrarTotal()
                    4 -> {
                        println("Encerrando programa...")
                        break
                    }
                    else -> println("Opção inválida.")
                }
            }
        }

        private fun exibirMenu() {
            println("\n===== CONTROLE DE GASTOS =====")
            println("1 - Adicionar Gastos")
            println("2 - Listar Gastos")
            println("3 - Total Gasto")
            println("4 - Sair")
            print("Escolha uma opção: ")
        }

        private fun lerOpcao(): Int {
            return readLine()?.toIntOrNull() ?: -1
        }

        private fun adicionarGasto() {


            print("Digite o valor do gasto: ")
            val valor = readLine()?.toDoubleOrNull()

            if (valor == null || valor <= 0) {
                println("Valor inválido.")
                return
            }


            println("\nEscolha uma categoria:")
            println("1 - Alimentação")
            println("2 - Transporte")
            println("3 - Lazer")
            println("4 - Outros")
            print("Opção: ")

            val opcao = readLine()?.toIntOrNull()

            val categoria = when (opcao) {
                1 -> "Alimentação"
                2 -> "Transporte"
                3 -> "Lazer"
                4 -> "Outros"
                else -> {
                    println("Categoria inválida.")
                    return
                }
            }

            val gasto = Gasto(valor, categoria)
            controle.adicionarGasto(gasto)

            println("Gasto adicionado com sucesso!")
        }

        private fun mostrarGastos() {

            if (controle.estaVazio()) {
                println("Nenhum gasto registrado.")
                return
            }

            println("\nLista de gastos:")

            controle.listarGastos().forEach {
                println("R$ ${it.valor} | Categoria: ${it.categoria}")
            }
        }

        private fun mostrarTotal() {
            val total = controle.calcularTotal()
            println("Total gasto: R$ %.2f".format(total))
        }
}