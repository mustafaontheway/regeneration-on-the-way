package main

import (
	"fmt"
	"strconv"
)

func main() {

	ageN := 17

	ageS := strconv.Itoa(ageN)

	fmt.Println("Mustafa is " + ageS + ".") // Mustafa is 17.

	fmt.Println("Mustafa is " + ageN + ".") // ./prog.go:16:14: invalid operation: "Mustafa is " + ageN (mismatched types untyped string and int)
}
