fun main() {
    
	val ages = mutableListOf(22, 15, 76, 70, 65)
    
//     ages.sort()
    
//     println(ages) // [15, 22, 65, 70, 76]

	ages.sortDescending()
    
    println(ages) // [76, 70, 65, 22, 15]
}

