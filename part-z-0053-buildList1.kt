fun main() {
    
    val cubes = buildList {
        
        for (i in -2..5) add(i * i * i)
    }
    
    println(cubes)
}

// [-8, -1, 0, 1, 8, 27, 64, 125]
