package main

import (
	"fmt"
)

type Age uint8

type InterestRate float32

func main() {

	var herAge Age = 36

	var aggRate InterestRate = 3.234

	fmt.Println(herAge, aggRate) // 36 3.234
}
