fun main() {
    
    val ages = mutableListOf(22, 15, 76)
    
    ages.add(88)
    
    ages.add(0, 100)
    
    println(ages)
}

// [100, 22, 15, 76, 88]
