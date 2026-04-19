fun main() {
    loadFromFile()

    var choise: Int
    do {
        println("--- MENU ---")
        println("1. Add the first element")
        println("2. Add after")
        println("3. Add before")
        println("4. Remove")
        println("5. Show all")
        println("6. Search by diagnosis ")
        println("7. Search card sequence")
        println("8. Search by address start")
        println("9. Search card interval")
        println("10. Search full info ")
        println("0. Exit and save")
        println("Enter your choice:")
        choise = readln().toInt()

        when(choise) {
            1 -> pushFront(inputPatient())
            2 -> insertAfter()
            3 -> insertBefore()
            4 -> removeNode()
            5 -> displayAll()
            6 -> searchByDiagnosis()
            7 -> searchCardSequence()
            8 -> searchAddressStart()
            9 -> searchCardInterval()
            10 -> searchFullInfo()
                    }
    }
        while (choise!=0)
        saveToFile("patient.txt")

}