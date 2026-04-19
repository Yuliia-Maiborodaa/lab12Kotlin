import java.io.File


fun inputPatient(): Patient {
    print("ID: ")
    val id = readln().toInt()
    print("Last Name: ")
    val lastName = readln()
    print("First Name: ")
    val firstName = readln()
    print("Middle Name: ")
    val middleName = readln()
    print("Address: ")
    val address = readln()
    print("Phone: ")
    val phone = readln()
    print("Medical Card: ")
    val medicalCardNumber = readln()
    print("Diagnosis: ")
    val diagnosis = readln()
    return Patient(
        id,
        lastName,
        firstName,
        middleName,
        address,
        phone,
        medicalCardNumber,
        diagnosis
    )
}

fun displayNode(node: Node?) {
    if (node == null) return
    val p = node.data
    println("ID: ${p.id}")
    println("Last Name: ${p.lastName}")
    println("First Name: ${p.firstName}")
    println("Middle Name: ${p.middleName}")
    println("Address: ${p.address}")
    println("Phone: ${p.phone}")
    println("Medical Card: ${p.medicalCardNumber}")
    println("Diagnosis: ${p.diagnosis}")
    println("----------------------------")
}

fun displayAll() {
    var cur = head
    if (cur == null) {
        println("List is empty")
        return
    }
    while (cur != null) {
        displayNode(cur)
        cur = cur.next
    }
}


fun pushFront(p: Patient) {
    val node = Node(p)
    node.next = head
    head = node
}

fun pushBack(p: Patient) {
    val newNode = Node(p)
    if (head == null) {
        head = newNode
        return
    }
    var cur = head
    while (cur?.next != null) {
        cur = cur.next
    }
    cur?.next = newNode
}

fun insertAfter() {
    print("Enter ID after which insert: ")
    val id = readln().toInt()
    var cur = head
    while (cur != null && cur.data.id != id) {
        cur = cur.next
    }
    if (cur != null) {
        val node = Node(inputPatient())
        node.next = cur.next
        cur.next = node
    } else {
        println("ID not found")
    }
}

fun insertBefore() {
    print("Enter ID before which insert: ")
    val id = readln().toInt()
    if (head == null) return
     if (head!!.data.id == id) {
        pushFront(inputPatient())
        return
    }
    var cur = head
    while (cur?.next != null && cur.next!!.data.id != id) {
        cur = cur.next
    }
    if (cur?.next != null) {
        val node = Node(inputPatient())
        node.next = cur.next
        cur.next = node
    } else {
        println("ID not found")
    }
}

fun removeNode() {
    print("Enter ID to delete: ")
    val id = readln().toInt()
    var cur = head
    var prev: Node? = null
    while (cur != null) {
        if (cur.data.id == id) {
            if (prev == null)
                head = cur.next
            else
                prev.next = cur.next

            println("Deleted")
            return
        }

        prev = cur
        cur = cur.next
    }
    println("ID not found")
}

fun searchByDiagnosis() {
    print("Enter diagnosis: ")
    val diag = readln()
    var cur = head
    while (cur != null) {
        if (cur.data.diagnosis == diag)
            displayNode(cur)
        cur = cur.next
    }
}

fun searchCardSequence() {
    print("Enter sequence: ")
    val seq = readln()
    var cur = head
    while (cur != null) {
        if (cur.data.medicalCardNumber == seq)
            displayNode(cur)

        cur = cur.next
    }
}

fun searchAddressStart() {
    print("Address starts with: ")
    val addr = readln()
    var cur = head
    while (cur != null) {
        if (cur.data.address.startsWith(addr))
            displayNode(cur)
        cur = cur.next
    }
}

fun searchCardInterval() {
    print("Min card: ")
    val min = readln()
    print("Max card: ")
    val max = readln()
    var cur = head
    while (cur != null) {
        if (cur.data.medicalCardNumber >= min &&
            cur.data.medicalCardNumber <= max
        ) {
            displayNode(cur)
        }
        cur = cur.next
    }
}

fun searchFullInfo() {
    print("Last Name: ")
    val last = readln()
    print("Phone: ")
    val phone = readln()
    var cur = head
    while (cur != null) {
        if (cur.data.lastName == last &&
            cur.data.phone == phone
        ) {
            displayNode(cur)
        }
        cur = cur.next
    }
}

fun loadFromFile() {
    val file = File("patient.txt")
    if (!file.exists()) return
    val lines = file.readLines()
    var i = 1
    while (i < lines.size) {
        val p = Patient(
            lines[i++].toInt(),
            lines[i++],
            lines[i++],
            lines[i++],
            lines[i++],
            lines[i++],
            lines[i++],
            lines[i++]
        )
        pushBack(p)
    }
}


fun saveToFile(fileName: String) {
    val file = File(fileName)
    var count = 0
    var cur = head
    while (cur != null) {
        count++
        cur = cur.next
    }
    file.printWriter().use { out ->
        out.println(count)
        cur = head
        while (cur != null) {
            val it = cur.data
            out.println(it.id)
            out.println(it.lastName)
            out.println(it.firstName)
            out.println(it.middleName)
            out.println(it.address)
            out.println(it.phone)
            out.println(it.medicalCardNumber)
            out.println(it.diagnosis)

            cur = cur.next
        }
    }
}