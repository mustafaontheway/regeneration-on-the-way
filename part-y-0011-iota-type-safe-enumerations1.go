// Create type-safe enumerations by combining a defined type with iota

package main

import "fmt"

type PlayerAction uint8

const (
	Move PlayerAction = iota
	Wait
	Attack
	Sleep
	Injured
	Killed
)

func main() {

	fmt.Println(Move)    // 0
	fmt.Println(Attack)  // 2
	fmt.Println(Injured) // 4
	fmt.Println(Killed)  // 5
}
