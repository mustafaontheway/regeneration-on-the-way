fun main() {
    
    // setOf returns a read-only Set<T>. Duplicate elements are collapsed automatically.
    
    val cities = setOf("İzmir", "Adana", "Kayseri", "Kahramanmaraş", "Ağrı", "Ağrı")
    
    println(cities)
    
    println(cities.size)
}

// [İzmir, Adana, Kayseri, Kahramanmaraş, Ağrı]
// 5
