package main

import (
	"fmt"
	"strconv"
)

func main() {

	// Atoi ASCII to Integer, Itoa Integer to ASCII

	rateS := "3.14"

	rateF1, _ := strconv.ParseFloat(rateS, 32)

	fmt.Println(rateF1)

	rateF2, _ := strconv.Atoi(rateS)

	fmt.Println(rateF2)
}

//3.140000104904175
//0
