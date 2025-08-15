# Programmer Chris G. Pena
# This program will generate a random number then ask you to guess it! Continue to guess until you get it right!
import random
ranNum = random.randint(1, 100)
print("This program will generate a random number from 1-100 then ask you to guess it!")
print("If your guess is too BIG or too small the program will tell you! You can also end the game with -1!")
print("Good Luck!!!")
newrandomvalue = float(ranNum)
zerovalue = int(0)
guesscount = (1+zerovalue)
test = int(input("Enter a number from 1 through 100:"))
while test != -1:
    if test < newrandomvalue:
        print(test, "is too small")
        if guesscount > zerovalue:
            guesscount = 1 + guesscount
    if test > newrandomvalue:
        print(test, "is too large")
        if guesscount > zerovalue:
            guesscount = 1 + guesscount
    if test == newrandomvalue:
        print("You got it in", guesscount, "guesses")
        break
    test = int(input("Enter a number from 1 through 100: "))
