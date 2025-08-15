# This problem introduced during lecture has been
# partitioned into four related functions.
#
# Programmers Rick Mercer and Chris G. Pena
#
# noinspection PyPep8Naming,PyShadowingNames
def createList():  # Return a list of all words in 'BoggleWords.txt'
    allWords = []
    # Remember to to add rstrip() to remove the end of line character
    # to every line in the file. Why? Because ""aardvark\n" is not equal
    # to "aardvark". If you do not use rstrip(), the asserts below
    # will fail even though assert(wordList[0] will print aardvark.
    bogglefile = open("BoggleWords.txt")
    for line in bogglefile:
        allWords.append(line.rstrip())
    return allWords


wordList = createList()
assert(wordList[0] == 'aardvark')
assert(wordList[4] == 'abacus')
assert(wordList[11469] == 'chemotherapeutic')
assert(wordList[81054] == 'zymurgy')
######################################################################


def sortedWord(word):  # convert 'String!' to '!ginrst'
    newsort = sorted(word)
    finalword = "".join(newsort)
    return finalword


assert(sortedWord('a') == 'a')
assert(sortedWord('water') == 'aertw')
assert(sortedWord('baby') == 'abby')
assert(sortedWord('baby') == 'abby')
assert(sortedWord('chemotherapeutic') == 'acceeehhimoprttu')
######################################################################


# noinspection PyPep8Naming,PyShadowingNames
def getAnagrams(word, aList):  # return a list of all anagrams of the given word
    anagrams = []
    for w in aList:
        word_sorted = sortedWord(word)
        w_sorted = sortedWord(w)
        if word_sorted == w_sorted and w != word:
            anagrams.append(w)
    return anagrams


allWords = createList()
search = 'recant'
sortedsearch = sortedWord(search)
allsorted = sortedWord(allWords)
anagrams = getAnagrams(search, allWords)
assert(anagrams[0] == 'canter')
assert(anagrams[1] == 'nectar')
assert(anagrams[2] == 'trance')
######################################################################


# noinspection PyPep8Naming,PyShadowingNames
def main():  # Allow a user to enter as many words as they want
    print('Enter a word (no spaces) or "zzz" to quit')
    word = input("Enter a word:")
    allWords = createList()
    getAnagrams(word, allWords)
    while word != "zzz":
        print("Anagrams for", word, getAnagrams(word, allWords))
        break
    if word == "zzz":
        print("You entered the sentinel value of zzz")


main()  # Call the main() function that repeatedly asks for words
