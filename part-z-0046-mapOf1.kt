fun main() {
    
    // mapOf takes key to value pairs and returns a read-only Map<K, V>
    
    val empSalaries = mapOf("Ayhan" to 3000, "Ayben" to 2400)
    
    println(empSalaries)
    
    println(empSalaries["Ayhan"])
    
    println(empSalaries.get("Ayhan"))
    
    println(empSalaries.get("XXX"))
    
    println(empSalaries["XXX"])
}

// {Ayhan=3000, Ayben=2400}
// 3000
// 3000
// null
// null
