class Todo(var id: Int, var title: String, var description: String, var completed: Boolean)

class TodoList {
    private val todos = mutableListOf<Todo>()
    private var idCompteur = 0


    fun addTodo(title: String, description: String) {
        val newTodo = Todo(idCompteur, title, description, false)
        todos.add(newTodo)
        idCompteur++
    }

    fun deleteTodo(id: Int) {
        val delTodo = todos.find { it.id == id }
        if (delTodo != null) {
            todos.remove(delTodo)
            println("Todo avec ID $id supprimé !")
        } else {
            println("\"Aucun todo trouvé avec ID $id")
        }
    }

    fun markCompleted (id: Int) {
        val  markTodo = todos.find { it.id == id }
        if (markTodo != null) {
            markTodo.completed = true
            println("Todo avec ID $id est maintenant complété !")
        } else {
            println("Aucun todo trouvé avec ID $id")
        }
    }



    fun showTodos() {
        for (todo in todos) {
            println("ID: ${todo.id}, Title: ${todo.title}, Description: ${todo.description}, Completed: ${todo.completed}")
        }
    }
}
fun main() {
    val maTodoList = TodoList()

    //println("\n--- ADD TODO ---")
    maTodoList.addTodo("Money", "Oumar need 15k")
    maTodoList.addTodo("Broke", "I have Zero")
    maTodoList.addTodo("Money I", "Oumar finaly sent me money")

    println("\n--- LIST TODO ---")
    maTodoList.showTodos()
    println("\n--- DEL TODO ---")
    maTodoList.deleteTodo(3)
    maTodoList.deleteTodo(1)

    println("\n--- LIST TODO ---")
    maTodoList.showTodos()

    println("\n--- MARK TODO ---")
    maTodoList.markCompleted(2)

    println("\n--- LIST TODO ---")
    maTodoList.showTodos()
}
