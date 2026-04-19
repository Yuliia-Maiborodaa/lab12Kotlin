data class Patient(
    var id: Int,
    var lastName: String,
    var firstName: String,
    var middleName: String,
    var address: String,
    var phone: String,
    var medicalCardNumber: String,
    var diagnosis: String
)

class Node(var data: Patient) {
    var next: Node? = null
}

var head: Node? = null