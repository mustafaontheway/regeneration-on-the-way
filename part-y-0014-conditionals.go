package main

import "fmt"

func main() {

	var score uint8 = 0

	if score >= 85 && score <= 100 {
		fmt.Println("Very good")
	} else if score < 85 && score >= 70 {
		fmt.Println("Nice")
	} else if score < 70 && score >= 0 {
		fmt.Println("Bad")
	} else {
		fmt.Println("Score must be between 0 and 100")
	}
}

//Bad
