fun main() {
    
    val ages = mutableListOf(22, 15, 76)
    
    ages.addAll(listOf(88, 99, 100, 33, 55))
    
    ages.replaceAll { it + 2 }
    
    println(ages)
}

// [24, 17, 78, 90, 101, 102, 35, 57]
