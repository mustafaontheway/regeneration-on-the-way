fun main() {
    
	val ages = listOf(22, 15, 76, 70, 65)
    
    val age1 = ages.getOrElse(2) { 0 }
    
    println(age1)
    
    val age2 = ages.getOrElse(22) { 0 }
    
    println(age2)
}

// 76
// 0
