package com.example.oopassignment.data

object OOPDataSource {
    val principles = listOf(
        OOPPrinciple(
            id = "encapsulation",
            name = "Encapsulation",
            shortDescription = "Bundling data and methods into a single unit (class).",
            detailedExplanation = "Encapsulation is the practice of hiding an object's internal state (fields) and requiring all interaction through its methods (getters/setters). This protects the object's integrity.",
            analogy = "Think of a phone's settings menu. You can change the volume through the UI, but you can't reach inside and manipulate the circuit board directly.",
            codeSnippet = """
                class Phone(private var batteryLevel: Int) {
                    fun charge(amount: Int) {
                        if (amount > 0) batteryLevel = (batteryLevel + amount).coerceAtMost(100)
                    }
                    
                    fun getBattery(): Int = batteryLevel
                }
            """.trimIndent()
        ),
        OOPPrinciple(
            id = "inheritance",
            name = "Inheritance",
            shortDescription = "Mechanism where a new class is based on an existing class.",
            detailedExplanation = "Inheritance allows a class (SmartPhone) to acquire the properties and behaviors of another class (Phone). It promotes code reuse and establishes an 'is-a' relationship.",
            analogy = "A modern Smartphone is still a Phone. It inherits the ability to make calls but adds its own features like a high-res camera and apps.",
            codeSnippet = """
                open class Phone(val brand: String) {
                    open fun makeCall() = "Dialing..."
                }

                class SmartPhone(brand: String) : Phone(brand) {
                    fun browseWeb() = "Connecting to 5G..."
                }
            """.trimIndent()
        ),
        OOPPrinciple(
            id = "polymorphism",
            name = "Polymorphism",
            shortDescription = "The ability of an object to take on many forms.",
            detailedExplanation = "Polymorphism allows objects of different classes to be treated as objects of a common superclass. It enables one interface to be used for a general class of actions.",
            analogy = "When you press the 'Action' button on different phones, a BasicPhone might make a call, while a SmartPhone might launch a web browser.",
            codeSnippet = """
                fun usePhone(phone: Phone) {
                    println(phone.performCoreFunction())
                }

                val mySmartPhone = SmartPhone("iPhone")
                val myBasicPhone = BasicPhone("Nokia")
                
                usePhone(mySmartPhone) // Browsing Web
                usePhone(myBasicPhone) // Making Call
            """.trimIndent()
        ),
        OOPPrinciple(
            id = "abstraction",
            name = "Abstraction",
            shortDescription = "Hiding complex implementation details and showing only functionality.",
            detailedExplanation = "Abstraction focuses on what an object does instead of how it does it. It simplifies complex systems by breaking them down into essential components.",
            analogy = "When you tap an app icon, the phone opens the app. You don't need to understand the underlying code execution, memory management, or CPU scheduling.",
            codeSnippet = """
                abstract class Phone {
                    abstract fun performCoreFunction(): String
                }

                class SmartPhone(val brand: String) : Phone() {
                    override fun performCoreFunction() = "Browsing the Web"
                }
            """.trimIndent()
        )
    )
}
