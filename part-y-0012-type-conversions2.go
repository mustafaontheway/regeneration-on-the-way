// For converting between strings and numbers, use the strconv package

package main

import (
	"fmt"
	"strconv"
)

func main() {

	ageS := "17"

	ageN, err := strconv.Atoi(ageS)

	fmt.Println(ageN + 14) // 31

	fmt.Println(err) // <nil>
}
