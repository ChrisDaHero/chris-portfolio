"""
This program asks you to guess a randomly generated string that has
5 unique digits '0'..'9'. You get hints such as how many digits
you guessed are in the answer and how many are in the correct position

Programmers: Rick Mercer and Chris G. Pena
"""
import random


# ----------------------------------------------------------------------
# ----------------------------------------------------------------------
# noinspection PyPep8Naming
def generateSecretString():
    """
    Generates a 5 digit, valid SecretString that is valid if it contains
    no duplicates and all five characters are digits as characters '0'..'9'.
    """
    # TODO: Complete this function
    numbers = ""
    while len(numbers) < 5:
        nextPossible = str(random.randint(0, 9))
        if numbers.count(nextPossible) == 0:
            numbers += nextPossible
    return numbers

# Test generateSecretString with visual inspection. Rick will implement this
# as the code demo for today. Run the program many times to test, then comment
# out or delete this print statement:
# print(generateSecretString())


# ----------------------------------------------------------------------
# ----------------------------------------------------------------------
# noinspection PyPep8Naming,PyShadowingNames
def uniqueDigitsFound(secretString, guess):
    """
    Return the number of digits that are contained in both the secretString
    and the guess. For example when secretString is 12345 and guess is 67821,
    the two strings, share two digits: 1 and 2.
    uniqueDigitsFound("12345", "67890")  returns 0
    uniqueDigitsFound("12345", "21435") returns 5
    """
    # Make sub to not contain duplicates in guess so
    # guess only has unique digits, and length of 1 to 5
    samelettercount = 0
    for i in secretString:
        if i in guess:
            samelettercount += 1
    return samelettercount


# Test uniqueDigitsFound.
assert(uniqueDigitsFound("12345", "44444") == 1)
assert(uniqueDigitsFound("12345", "44424") == 2)
assert(uniqueDigitsFound("12345", "00000") == 0)
assert(uniqueDigitsFound("12345", "00100") == 1)
assert(uniqueDigitsFound("12345", "01050") == 2)
assert(uniqueDigitsFound("12345", "01350") == 3)
assert(uniqueDigitsFound("12345", "21350") == 4)
assert(uniqueDigitsFound("12345", "21354") == 5)
assert(uniqueDigitsFound("89142", "12345") == 3)


# ----------------------------------------------------------------------
# ----------------------------------------------------------------------
# noinspection PyPep8Naming,PyShadowingNames
def foundInPosition(secretString, guess):
    """
    Returns the number of matching digits between the guess and
    the secretString. For example when secretString is "12345"
    and the user's guess is "12675"' this function should return 3
    as the 1, 2 and 5 all have the same value at the same location.
    foundInPosition("12345", "19395") returns 3
    foundInPosition("12345", "99399") returns 1
    """
    firstposition = secretString[0]
    secondposition = secretString[1]
    thirdposition = secretString[2]
    fourthposition = secretString[3]
    fifthposition = secretString[4]
    firstguessposition = guess[0]
    secondguessposition = guess[1]
    thirdguessposition = guess[2]
    fourthguessposition = guess[3]
    fifthguessposition = guess[4]
    zerovalue = 0
    matchingdigitcounter = zerovalue
    onevalue = float()
    secondvalue = float()
    thirdvalue = float()
    fourthvalue = float()
    fifthvalue = float()

    if len(secretString) <= len(guess):
        if firstposition == firstguessposition:
            onevalue = matchingdigitcounter + 1
        elif firstposition != firstguessposition:
            onevalue = matchingdigitcounter + 0
        if secondposition == secondguessposition:
            secondvalue = onevalue + 1
        elif secondposition != secondguessposition:
            secondvalue = onevalue + 0
        if thirdposition == thirdguessposition:
            thirdvalue = secondvalue + 1
        elif thirdposition != thirdguessposition:
            thirdvalue = secondvalue + 0
        if fourthposition == fourthguessposition:
            fourthvalue = thirdvalue + 1
        elif fourthposition != fourthguessposition:
            fourthvalue = thirdvalue + 0
        if fifthposition == fifthguessposition:
            fifthvalue = fourthvalue + 1
        elif fifthposition != fifthguessposition:
            fifthvalue = fourthvalue + 0
    return fifthvalue


# Test foundInPosition.
assert(foundInPosition("12345", "99999") == 0)
assert(foundInPosition("12345", "19999") == 1)
assert(foundInPosition("12345", "12999") == 2)
assert(foundInPosition("12345", "12399") == 3)
assert(foundInPosition("12345", "12349") == 4)
assert(foundInPosition("12345", "12345") == 5)
assert(foundInPosition("12345", "19395") == 3)
assert(foundInPosition("12345", "19395") == 3)
assert(foundInPosition("92345", "90000") == 1)
assert(foundInPosition("12345", "19359") == 2)
assert(foundInPosition("12345", "99399") == 1)


# ----------------------------------------------------------------------
# ----------------------------------------------------------------------
# noinspection PyPep8Naming,PyUnusedLocal
def playAGame():
    # Play a game of SecretString according to the rules in the specification
    secret = "12345"  # use this to make it easier to test the game while loop.
# Use this call to generateSecretString when you have tested this function.
# secret = generateSecretString()
# TODO: Complete the game loop here


secretString = generateSecretString()
guess = (input("Enter your five digit attempt:"))
guesscounter = 0
digitsfound = uniqueDigitsFound(secretString, guess)
correctposition = foundInPosition(secretString, guess)


while guess != -1:
    if len(guess) < len(secretString):
        print(guess, "must have a length of 5")
        if guesscounter > -1:
            guesscounter = 1 + guesscounter
    if len(guess) > len(secretString):
        print(guess, "must have a length of 5")
        if guesscounter > -1:
            guesscounter = 1 + guesscounter
    if len(guess) == len(secretString):
        if guesscounter > -1:
            guesscounter = 1 + guesscounter
        if guess != secretString:
            print("Try number", guesscounter)
            print("Digits found", uniqueDigitsFound(secretString, guess))
            print("Correct Position", foundInPosition(secretString, guess))
    if guess == secretString:
        print("Congratulations. You guessed", secretString, "in", guesscounter, "attempts!!!")
        break
    guess = (input("Enter your five digit attempt:"))
    playAGame()
