fun main() {
    
    val ages = mutableListOf(22, 15, 76)
    
    ages.addAll(listOf(88, 99, 100, 33, 55))
    
    ages.removeAll { it % 2 == 0 }
    
//     var ages = mutableListOf(22, 15, 76)
    
//     ages.addAll(listOf(88, 99, 100, 33, 55))

// 	val oddAges = mutableListOf<Int>()
   
//     for (age in ages) {
        
//         if (age % 2 != 0) {
            
//             oddAges.add(age)
//         }
//     }
    
//     ages = oddAges
    
    println(ages)
}

//[15, 99, 33, 55]
