/*
 * File: isFactorial.c
 * Author: Chris Peña
 * Purpose: Will use the multiple functions to find out if a number
 * is a factorial and whether there is an integer such that N = b!
 */
#include <stdio.h>
#include <stdlib.h>


void finalFactorial(int VerifiedFactorial) {
    /*
     * The finalFactorial function is the final step in finding what integer the number
     * is factored from. This function takes an integer VerifiedFactorial and will use a
     * for loop which will keep multiplying until the total reaches the inputed factorial.
     * It will then print the number and its integer in the required format.
     */
    int factorialFinder = 1;
    int total = 1;
    for (int index = 1; total != VerifiedFactorial; index++) {
        factorialFinder++;
        total*=factorialFinder;
    }
    printf("%d = %d!\n", VerifiedFactorial, factorialFinder);
}

void findOutIfFactorial() {
    /**
     * The meat of the function which will take the scan from the while loop so
     * you can keep inputting numbers and keep dividing itself until you can ascertain
     * for certain if the number is a factorial. If it is a factorial it will call
     * finalFactorial if not or you input something that is not a number you will recieve
     * the necessary print statements.
     */
    int num;
    int factman;
    while (scanf("%d", &num) == 1) {
        if (num <= 0) {
            fprintf(stderr, "Error: input value %d is not positive\n", num);
        }

        if (num >= 1) {
            factman = num;
            for (int index = 1;; index++) {
                if (factman % index == 0) {
                    factman = factman / index;
                }
                else {
                    break;
                }
            }
            if (factman == 1) {
                finalFactorial(num);
            }

            else {
                printf("%d not factorial\n", num);
            }

        }
    }
    fprintf(stderr,"Error: input is not a number\n");
    exit(1);
}

void isFactorial() {
    /**
     * The core of the file which will call the findOutIfFactorial function and will
     * be called in the main method.
     */
    findOutIfFactorial();
}

int main(void){
  /**
   * Common main method will call isFactorial and return 0;
   */
  isFactorial();
  return 0;
 }
