package main

import (
	"fmt"
	"sync"
	"time"
)

var (
	mutex sync.Mutex
)

func contadorProgressivo (ch chan<- int) {
	for i:= 1; i < 11; i++ {
		// mutex.Lock()
		ch <- i
		fmt.Printf("%d\n", i)
		time.Sleep(1 * time.Second)
		// mutex.Unlock()
		
	}
}

func contadorRegressivo (ch chan<- int) {
	for i:= 10; i > 0; i-- {
		// mutex.Lock()
		ch <- i
		fmt.Printf("%d\n", i)
		time.Sleep(1 * time.Second)
		// mutex.Unlock()
	}
}

func main() {
	fmt.Printf("Starting counters...\n")

	canalA := make(chan int,10)
	canalB := make(chan int,10)

	go contadorProgressivo(canalA)
	go contadorRegressivo(canalB)

	for i:=  0; i < 10; i++ {
		<- canalA
		<- canalB
	}
	
	fmt.Printf("Ending counters...\n")
}