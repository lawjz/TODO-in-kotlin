import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import java.util.concurrent.atomic.AtomicInteger

@Serializable
data class Todo(var id: Int, var title: String, var description: String, var completed: Boolean)

class TodoList (private val storagePath: String = "Todos.json") {
    private val json = Json { prettyPrint = true; encodeDefaults = true }
    private val todos = mutableListOf<Todo>()
    private val idCompteur = AtomicInteger(0)


    init {
        loadFromFile()
        val maxId = todos.maxByOrNull { it.id }?.id ?: -1
        if (maxId >= 0) idCompteur.set(maxId + 1)
    }


    fun addTodo(title: String, description: String) {
        val newTodo = Todo(idCompteur.getAndIncrement(), title, description, false)
        todos.add(newTodo)
        saveToFile()
    }

    fun deleteTodo(id: Int) {
        val delTodo = todos.find { it.id == id }
        if (delTodo != null) {
            todos.remove(delTodo)
            saveToFile()
            println("Todo avec ID $id supprimé !")
        } else {
            println("Aucun todo trouvé avec ID $id")
        }
    }

    fun markCompleted(id: Int) {
        val markTodo = todos.find { it.id == id }
        if (markTodo != null) {
            markTodo.completed = true
            saveToFile()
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


    private fun saveToFile() {
        try {
            val save = json.encodeToString(todos)
            File(storagePath).writeText(save)
        } catch (e: Exception) {
            println("Erreur sauvegarde: ${e.message}")
        }
    }

    private fun loadFromFile() {
        try {
            val file = File(storagePath)
            if (!file.exists()) return
            val content = file.readText()
            if (content.isBlank()) return
            val list: List<Todo> = json.decodeFromString(content)
            todos.clear()
            todos.addAll(list)
        } catch (e: Exception) {
            println("Erreur chargement: ${e.message}")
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
