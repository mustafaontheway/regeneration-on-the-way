fun main() {
    
	val empSalaries = mapOf("Ayhan" to 3000, "Ayben" to 2400)
    
    val sal1 = empSalaries.getOrDefault("Kağan", 0)
    
    val sal2 = empSalaries["Kağan"]
    
    println(sal1)
    
    println(sal2)
}

// 0
// null
