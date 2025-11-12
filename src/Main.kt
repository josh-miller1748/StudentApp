fun main () {
    while (true) {
        println("Enter the Student ID: ").toString()
        val id = readln()
        if (id == "quit") {
            break
        }
        println("Enter the Student Name: ")
        val name = readln()
        println("Enter the Student Course: ")
        val course = readln()
        println("Enter the Student Mark: ")
        val mark = readln().toDouble()

        println(Student(id, name, course, mark))
    }
}