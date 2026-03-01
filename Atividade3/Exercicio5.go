package main

import (
	"fmt"
	"time"
	"sync"
)

func banheiro (ch chan bool, pessoa int, wg *sync.WaitGroup) {

	fmt.Printf("Pessoa %d está esperando um banheiro.\n", pessoa)

	ch <- true
	fmt.Printf("Pessoa %d está usando um banheiro.\n", pessoa)
	time.Sleep(5 * time.Second)
	fmt.Printf("Pessoa %d liberou um banheiro.\n", pessoa)
	<- ch
	wg.Done()
}

func main () {
	banheiroChannel := make(chan bool, 3)
	var wg sync.WaitGroup

	for i := 0; i < 10; i++ {
		wg.Add(1)
		go banheiro (banheiroChannel, i, &wg)
	}

	wg.Wait()
}