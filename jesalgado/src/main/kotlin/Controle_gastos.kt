class Controle_gastos {

        private val gastos = mutableListOf<Gasto>()

        fun adicionarGasto(gasto: Gasto) {
            gastos.add(gasto)
        }

        fun listarGastos(): List<Gasto> {
            return gastos.toList()
        }

        fun calcularTotal(): Double {
            return gastos.sumOf { it.valor }
        }

        fun estaVazio(): Boolean {
            return gastos.isEmpty()
        }
    }
