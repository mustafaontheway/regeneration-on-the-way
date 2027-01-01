fun main() {
    
	val empSalaries = listOf(2400, 2600, 3000, 3300)
    
    val rate = 0.11
    
//     val newSalaries = empSalaries.map { it * (rate + 1) }
    
    val newSalaries = empSalaries.map { sal -> sal * (1 + rate) }
    
    println(newSalaries) // [2664.0000000000005, 2886.0000000000005, 3330.0000000000005, 3663.0000000000005]
    
//     val newSalaries = mutableListOf<Double>()
    
//     for (sal in empSalaries) {
        
//         newSalaries.add(sal * 1.11)
//     }
    
//     println(newSalaries) // [2664.0000000000005, 2886.0000000000005, 3330.0000000000005, 3663.0000000000005]
}

