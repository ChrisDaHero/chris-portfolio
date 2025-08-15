'''
ISTA 130: Functions
Date: 9/11/2024
'''

import turtle

def draw_rectangle(turtle, color, width, height):
    '''
    Write a function that takes three parameters: color (string), width (integer), and height (integer).
    The function should draw a rectangle using turtle. 
    '''
    turtle.shape('turtle')
    turtle.color(color)
    turtle.forward(width)
    turtle.left(90)
    turtle.forward(height)
    turtle.left(90)
    turtle.forward(width)
    turtle.left(90)
    turtle.forward(height)

def draw_rectangle2(turtle, color, width, height):
    '''
    Write a function that takes three parameters: color (string), width (integer), and height (integer).
    The function should draw a rectangle using turtle.
    '''
    turtle.shape('turtle')
    turtle.color(color)
    turtle.forward(width)
    turtle.right(90)
    turtle.forward(height)
    turtle.right(90)
    turtle.forward(width)
    turtle.right(90)
    turtle.forward(height)




def main():
    '''
    Use your draw_rectangle() function to draw the windown shape from last week
    '''
    finalturtle = turtle.Turtle()
    finalturtle.pensize(5)
    finalturtle.speed(0)
    draw_rectangle(finalturtle, "yellow", 100, 200)
    finalturtle.right(90)
    draw_rectangle(finalturtle, "red", 100, 200)
    finalturtle.right(90)
    draw_rectangle2(finalturtle, "blue", 100, 200)
    finalturtle.left(90)
    draw_rectangle2(finalturtle, "purple", 100, 200)







    #This line keeps the window where the turtle draws open after the code is finished executing. 
    turtle.getscreen().exitonclick()
if __name__ == "__main__":
    main()