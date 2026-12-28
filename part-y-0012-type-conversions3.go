package main

import (
	"fmt"
	"strconv"
)

func main() {

	ageS := "17 age"

	ageN, err := strconv.Atoi(ageS)

	fmt.Println(ageN) // 0

	fmt.Println(err) // strconv.Atoi: parsing "17 age": invalid syntax
}
