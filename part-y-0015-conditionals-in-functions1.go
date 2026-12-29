package main

import (
	"errors"
	"fmt"
)

func main() {

	idAyhan := "ab004296"

	result, err := lookup(idAyhan)

	fmt.Println(result)

	fmt.Println(err)
}

func lookup(userID string) (string, error) {

	if len(userID) != 8 {

		return "", errors.New("User ID length must be 8")
	}

	return "Passed", nil
}

//Passed
//<nil>
