class Student (idIn: String, nameIn: String, courseIn: String, markIn: Double) {

    val id: String
    val name: String
    var course: String
    var mark: Double

    init {
        id = idIn
        name = nameIn
        course = courseIn
        mark = markIn
    }

    override fun toString(): String {
        return "Name: $name, Course: $course, Mark: $mark"
    }
}