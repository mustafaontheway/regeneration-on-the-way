fun main() {
    
	val ages = listOf(22, 15, 76, 70, 65)
    
    val age1 = ages.getOrNull(2)
    
    println(age1)
    
	//val age2 = ages[22] // Error
    
    //val age2 = ages.get(22) // Error
    
    val age2 = ages.getOrNull(22)
    
    println(age2) // null
}

