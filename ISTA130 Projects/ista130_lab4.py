'''
ISTA 130: For Loops
Date:
'''

import turtle

def square(side_length, color):
    '''
    Write a function that takes two parameters, a side length (integer) and a color (string), and uses turtle to draw a square.
    The function should use a for loop (for i in range... do something)
    '''
    turtle.right(90)
    for x in range(4):
        turtle.shape('turtle')
        turtle.color(color)
        turtle.forward(side_length)
        turtle.left(90)
        turtle.forward(side_length)
        turtle.left(90)
        turtle.forward(side_length)
        turtle.left(90)
        turtle.forward(side_length)





def print_word(word):
    '''
    Write a function that takes one parameter, a word (string). Using a for loop, the function should print each letter of
    the word on a new line, printing the first letter once, then the second letter twice, etc. To access a character in a 
    string, you will index the string using string[index] (if my string is 'ABC', then string[0] = 'A'). 
    
    Ex. word = 'ABC'
    output:
    A
    BB
    CCC
    '''
    count = 1
    for index  in range(len(word)):
        print(word[index] * count)
        count += 1



def main():
    '''
    Use your draw_rectangle() function to draw the windown shape from last week
    '''
    square(100, "blue")
    print_word("chris")

    #This line keeps the window where the turtle draws open after the code is finished executing. 
    turtle.getscreen().exitonclick()
    
    '''
    Use your word function to print your name
    '''

if __name__ == "__main__":
    main()