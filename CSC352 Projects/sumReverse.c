/*
 * File: sumReverse.c
 * Author: Chris Peña
 * Purpose: Will use one function to  reverse an integer like 21 into 12 then add it to the original and print it.
 */
#include <stdio.h>
#include <stdlib.h>
#include <math.h>

void sumReverse() {
 /*
  * The main function which takes whatever inputed then count the digits which will then be used in a loop
  * which will digit by digit remove from what was typed in until it creates a reversed number.
  * To do this I used log10(num) + 1 which is a formula to count the digits of a number and with that loop
  * through removing the last integer using floor and division and adding it to a new number using multiplication.
  * This number will then be added to the original and printed out.
  */
 int num;
 int reverseComplete = 0;
 int finalSum = 0;
 while (scanf("%d", &num) == 1) {
  if (num <= 0) {
   fprintf(stderr, "Error: input value %d is not positive\n", num);
  }

  int numHelper = num;

  if (num >= 1) {
   int digitCount = log10(num) + 1;  // formula to find the digits of a number
   if (digitCount == 1) {
    finalSum = num * 2;
    printf("%d\n", finalSum);
   }
   else {
    for (int i = digitCount; i > 0; i--) {
     int moddedNum = numHelper % 10;  // grabs the last digit
     reverseComplete = reverseComplete * 10 + moddedNum; // adds the digit to reverseComplete
     numHelper = floor(numHelper / 10);   // gets rid of the last digit with floor just in case
     // Once loop ends should have finished reverseComplete
    }
    printf("%d\n", reverseComplete + num);
    reverseComplete = 0;  // reset reverse complete
   }
  }

 }
 fprintf(stderr,"Error: Non-integer value in input\n");
 exit(1);
}


int main(void) {
 /*
  * Common main function just used
  */
 sumReverse();
 return 0;
}