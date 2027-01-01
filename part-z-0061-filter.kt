fun main() {
    
	val ages = listOf(17, 22, 33, 15, 44, 65, 92) 
    
	val voterAges = ages.filter { age -> age >= 18 && age <= 90 }
    
    println(voterAges)
}

// [22, 33, 44, 65]
