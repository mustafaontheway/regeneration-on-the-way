package main

import (
	"fmt"
	"strconv"
)

func main() {

	ageS := "17"

	ageN, _ := strconv.Atoi(ageS) // _ => err, blank identifier

	fmt.Println(ageN + 14) // 31
}
