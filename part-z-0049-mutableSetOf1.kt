fun main() {
    
    val ages = mutableSetOf(22, 15, 76, 76)
    
    ages.add(88)
    
    ages.add(22)
    
    ages.remove(15)
    
    println(ages)
}

// [22, 76, 88]
