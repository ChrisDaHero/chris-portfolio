"ISTA 130: Traversing Strings"
"Date: "

'''
This week, we'll be writing functions that will help us traverse and modify strings. We will also be using the input function.
'''

def get_name():
    '''
    Write a function that asks the user for their name then prints their name in the following format: "Hello, [name]!"
    '''
    name = input("Hello Can You Please Give Me Your Name???: ")
    print("Hello, " + name + "!")


def area(width, height):
    '''
    Write a function that calculates the area of a rectangle using the height and width that are given by a user input given in main. Write a print statement on one line that reports the area of the rectangle ("The area of the rectangle is [number])
    '''
    print("The area of the rectangle is", int(width) * int(height))

def counting():
    '''
    Write a function that takes four numbers from the user then sums the numbers given. Use a for loop and write a print statment reporting the sum.
    '''
    total = 0
    for i in range(4):
        num = input("Enter num: ")
        total += int(num)

    print("The sum is: ", total)

def letters_index():
    '''
    Write a function that loops through a string using the index and prints every leter of the word.
    '''
    word = input("Enter the word: ")
    for index  in range(len(word)):
        print(word[index])
    
def letters_el():
    '''
    Write a function that loops through a string using the element and prints every letter of the word.
    '''
    word = input("Enter the word: ")
    for letter in word:
        print(letter)


def reverse():
    '''
    Write a function that takes a string input from the user and reverses the letters of the string.
    '''
    input_string = input("Enter the string: ")
    reversed_string = input_string[::-1]
    print(reversed_string)
    
#==========================================================
def main():
    '''
    When you are running these functions, first initialize the variables you will pass into the functions
    '''
    get_name()
    width = input("Enter the width of a rectangle: ")
    height = input("Enter the height of a rectangle: ")
    area(width, height)
    counting()
    letters_index()
    letters_el()
    reverse()



    
    
if __name__ == '__main__':
    main()
