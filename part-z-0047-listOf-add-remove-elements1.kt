fun main() {
    
    // no add, push, append, insert etc...
    
    val ages = listOf(22, 15, 76)
    
    //ages[2] = 100 // Not work
    
    val agesNew1 = ages + 45
    
    val agesNew2 = ages + listOf(99, 88)
    
    println(agesNew1)
    
    println(agesNew2)
}

// [22, 15, 76, 45]
// [22, 15, 76, 99, 88]

