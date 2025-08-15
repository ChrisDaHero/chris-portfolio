'''
Author: Sarah Stueve
Date: today
Class: ISTA 130
Section Leader: I'm the (wo)man

Description:
The program draws the name "COCA-COLA". 
Credit for the development of this script goes to Rich Thompson.
'''

# all import statements here, for example:
import turtle  # this is only needed if you're using turtle graphics

# all function definitions here, we'll define functions soon


#==========================================================
def main():
    '''
    Construct a turtle and use it write 'COCO-COLA'.
    '''
    # your code goes here, make sure it's indented one level
    
    # prepare the turtle - set its state and initial position
    my_turtle = turtle.Turtle()
    my_turtle.forward(50)
    my_turtle.left(90)
    my_turtle.forward(50)
    my_turtle.right(90)
    my_turtle.forward(20)
    my_turtle.right(90)
    my_turtle.forward(50)
    my_turtle.left(90)
    my_turtle.forward(50)
    my_turtle.right(90)
    my_turtle.forward(20)
    my_turtle.right(90)
    my_turtle.forward(50)
    my_turtle.left(90)
    my_turtle.forward(50)
    my_turtle.right(90)
    my_turtle.forward(20)
    my_turtle.right(90)
    my_turtle.forward(50)
    my_turtle.left(90)
    my_turtle.forward(50)
    my_turtle.right(90)
    my_turtle.forward(20)

    turtle.getscreen().exitonclick()  # keeps the turtle graphics window open

if __name__ == '__main__':
    main()
