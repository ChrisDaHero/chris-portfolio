/*
 * File: getPrime.c
 * Author: Chris Peña
 * Purpose: Will use the multiple functions to find the next integer which
 * would be considered a prime number.
 */
#include <stdio.h>
#include <stdlib.h>

void printHelper(int nextPrime) {
    /*
     * This is a simple helper function to print the next prime number
     */
    printf("%d\n", nextPrime);
    exit(0);
}

int helpDetectPrime(int potentialPrime) {
    /*
     * A helper function which takes a potentialPrime number and
     * mods it with values from 2 through the potentialPrime - 1
     * to see if it is truly prime. If it is not prime it will return 0
     * otherwise it will return 0
     */
    for (int i = 2; i < potentialPrime; i++) {
        if (potentialPrime % i == 0) {
            return 0;
        }
    }
    return 1;
}

void getPrime() {
    /*
     * The main body which will establish num as an int then account
     * for negatives and non numbers then an infinte loop will
     * keep increasing the input number by one and checking if its prime
     * or not. If it is it will call the helper function and print the next
     * number.
     */
    int num;
    if (scanf("%d", &num) != 1) {
        fprintf(stderr, "Error reading input\n");
        exit(1);
    }

    if (num < 1) {
        fprintf(stderr, "Error: %d is not a positive number\n", num);
        exit(1);
    }

    while(1) {  // having a 1 in the while means it's infinite
        num++;  // since it's NEXT prime you have to iterate once
        if (helpDetectPrime(num) == 1) {
            printHelper(num);
            break;
        }
    }
}

int main(void) {
    /*
     * Standard main function which calls getPrime and returns 0.
     */
    getPrime();
    return 0;
}
