fun main() {
    
    val ages = mutableListOf(22, 15, 76)
    
    ages.add(88)
    
    ages.add(0, 100)
    
    println(ages)
    
    ages.remove(15)
    
    println(ages)
}

// [100, 22, 15, 76, 88]
// [100, 22, 76, 88]
