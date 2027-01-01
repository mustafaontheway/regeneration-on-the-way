fun main() {
    
	val ages = listOf(17, 22, 33, 15, 44, 65, 92, 100, 5, 16) 
    
	val names = listOf("name 1", "name 2", "name 3", "name 4", "name 5", "name 6", "name 7", "name 8", "name 9", "name 10")
    
    val zipped = names.zip(ages)
    
    println(zipped)
}

// [(name 1, 17), (name 2, 22), (name 3, 33), (name 4, 15), (name 5, 44), (name 6, 65), (name 7, 92), (name 8, 100), (name 9, 5), (name 10, 16)]
