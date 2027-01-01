fun main() {
    
	val ages = listOf(17, 22, 33, 15, 44, 65, 92) 
    
	val voterAges = ages.groupBy { age -> age >= 18 && age <= 90 }
    
    println(voterAges)
}

// {false=[17, 15, 92], true=[22, 33, 44, 65]}
