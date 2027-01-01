fun main() {
    
	val ages = listOf(17, 22, 33, 15, 44, 65, 92, 100, 5, 16) 
    
	val ages1 = ages.chunked(3)
    
    println(ages1)
}

// [[17, 22, 33], [15, 44, 65], [92, 100, 5], [16]]
