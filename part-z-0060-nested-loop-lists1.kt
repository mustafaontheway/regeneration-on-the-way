fun main() {
    
    // no it, map, flatMap etc...
    
	val empSalaries = listOf(listOf(2400, 2600, 3000, 3300), listOf(3400, 3200, 3800)) // assume diff. deparments
    
    val rate = 0.11
    
    val newSalaries = mutableListOf<Double>()
    
    for (dep in empSalaries) {
        
        for (sal in dep) {
            
            newSalaries.add(sal * (1 + rate))
        }
    }
    
    println(newSalaries) 
}
// [2664.0000000000005, 2886.0000000000005, 3330.0000000000005, 3663.0000000000005, 3774.0000000000005, 3552.0000000000005, 4218.0]
