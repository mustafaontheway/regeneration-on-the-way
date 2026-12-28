// iota is a built-in counter that resets to 0 in each const block and increments by 1 for each constant in the block

package main

import "fmt"

const (
	JAN = iota
	FEB
	MARCH
)

func main() {

	fmt.Println(JAN) // 0
	fmt.Println(FEB) // 1
	fmt.Println(MARCH) // 2
}

