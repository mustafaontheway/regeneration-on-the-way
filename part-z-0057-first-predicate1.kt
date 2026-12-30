fun main() {
    
	val ages = listOf(22, 15, 76, 80, 70, 65)
    
    val age1 = ages.first { it > 77 }
    
    println(age1)
    
    val age2 = ages.firstOrNull { it > 90 }
    
    println(age2)
}

// 80
// null
