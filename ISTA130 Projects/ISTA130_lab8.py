'''
ISTA 130: String Methods
Date:
'''

def count_letter(letter, string):
    '''
    Write a function that takes two parameters, a letter (as a string) and another string.
    Count how many times the letter occurs in the string and return the result.
    '''
    count = 0
    for index in range(len(string)):
        if string[index] == letter:
            count += 1

    return count



def count_word(word, string):
    '''
    Write a function that takes two parameters, a word and another string.
    Count how many times the word occurs in the string and return the result.
    '''
    count = 0
    split_string = string.split()
    for words in split_string:
        if words == word:
            count += 1
    return count



def reverse_string(string):
    '''
    Write a function that takes one parameter, a string. 
    Return the string in reverse (use a while loop).
    ex. input 'abc', return 'cba'
    '''
    index = len(string) - 1
    new_string = ''
    while  index > 0:
        new_string += string[index]
        index -= 1
    return new_string



def count_vowels_while_loop(string):
    '''
    Write a function that takes one parameter, a string. 
    Count how many vowels occur in the string and return the result. 
    Use a while loop. 
    '''
    count = 0
    index = 0
    length = len(string)
    smallString = string.lower()
    while index < length:
        if smallString[index] == "a" or smallString[index] == "e" or smallString[index] == "i" or smallString[index] == "o" or smallString[index] == "u":
            count += 1
        index += 1
    return count



def count_vowels_for_loop(string):
    '''
    Write a function that takes one parameter, a string. 
    Count how many vowels occur in the string and return the result. 
    Use a for loop.
    '''
    count = 0
    for index in range(len(string)):
        if string[index] == "a" or string[index] == "e" or string[index] == "i" or string[index] == "o" or string[index] == "u":
            count += 1
    return count
 

def main():
    '''
    Test all of your functions!
    '''
    print(count_letter('e', 'everyone likes the letter e'))
    print(count_word("count", "count the count of the word count should be 3"))
    print(reverse_string("abba is an icelandic pop group, abba number 1"))
    print(count_vowels_while_loop("abba is awesome"))
    print(count_vowels_for_loop("abba is awesome"))

if __name__ == "__main__":
    main()