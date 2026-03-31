import java.io.File
import javax.xml.bind.annotation.*
import javax.xml.bind.JAXBContext
import javax.xml.bind.Unmarshaller

@XmlRootElement(name = "students")
@XmlAccessorType(XmlAccessType.FIELD)
class Students() {
    @XmlElement(name = "student")
    var students: MutableList<Student> = mutableListOf()
}

@XmlAccessorType(XmlAccessType.FIELD)
class Student() {
    @XmlElement(name = "firstName")
    var firstName: String = ""

    @XmlElement(name = "secondName")
    var secondName: String = ""

    @XmlElement(name = "age")
    var age: Int = 0

    @XmlElementWrapper(name = "hobbies")
    @XmlElement(name = "hobby")
    var hobbies: MutableList<String> = mutableListOf()
}

fun main() {
    val file = File("students.xml")

    val context = JAXBContext.newInstance(Students::class.java)
    val unmarshaller: Unmarshaller = context.createUnmarshaller()

    val students: Students = unmarshaller.unmarshal(file) as Students

    students.students.forEach { student ->
        println("Имя: ${student.firstName}")
        println("Фамилия: ${student.secondName}")
        println("Возраст: ${student.age}")
        println("Хобби: ${student.hobbies.joinToString(", ")}")
        println()
    }
}