fun main() {
    
    val salaries = mutableMapOf("ayben" to 3000, "ayhan" to 3400)
    
	salaries["aykan"] = 3200
    
    salaries.remove("ayben")
    
    println(salaries)
}

// {ayhan=3400, aykan=3200}
