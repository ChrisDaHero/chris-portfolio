'''
Author: Chris Peña
Date: 9/3/24
Class: ISTA 130
Section Leader: Brooke Hesse

Description:
This program will use at least three functions that each draw one letter which
will then be called in the main function to spell out my first name!!!!
'''


import turtle


def write_C(cool_turtle):
    """
    The write_C function will pilot the turtle forward and begin writing the letter C.
    The function will make sure to point the turtle east to make sure the next letter is
    written correctly.
    """
    cool_turtle.forward(25)
    cool_turtle.backward(25)
    cool_turtle.left(90)
    cool_turtle.forward(25)
    cool_turtle.right(90)
    cool_turtle.forward(25)
    cool_turtle.penup()
    cool_turtle.right(90)
    cool_turtle.forward(25)
    cool_turtle.left(90)
    cool_turtle.setheading(0)


def write_H(cool_turtle):
    """
    The write_H function will first turn the turtle orange and begin drawing the necessary
    lines to create the letter H next to the letter C.
    :param cool_turtle:
    :return:
    """
    cool_turtle.color('orange')
    cool_turtle.forward(25)
    cool_turtle.left(90)
    cool_turtle.pendown()
    cool_turtle.forward(25)
    cool_turtle.backward(12.5)
    cool_turtle.right(90)
    cool_turtle.forward(25)
    cool_turtle.left(90)
    cool_turtle.forward(12.5)
    cool_turtle.left(180)
    cool_turtle.forward(25)
    cool_turtle.left(90)
    cool_turtle.penup()
    cool_turtle.setheading(0)


def write_R(cool_turtle):
    """
    The write_R function changes the letters color to be blue then begins drawing the
    lines to create an R next to the H creating half of the name.
    :param cool_turtle:
    :return:
    """
    cool_turtle.color('blue')
    cool_turtle.forward(25)
    cool_turtle.pendown()
    cool_turtle.left(90)
    cool_turtle.forward(25)
    cool_turtle.right(90)
    cool_turtle.forward(25)
    cool_turtle.penup()
    cool_turtle.setheading(0)


def write_I(cool_turtle):
    """
    The write_I function will turn the turtle yellow and then begin drawing up the i
    in my name.
    :param cool_turtle:
    :return:
    """
    cool_turtle.color('yellow')
    cool_turtle.forward(25)
    cool_turtle.right(90)
    cool_turtle.pendown()
    cool_turtle.forward(0.5)
    cool_turtle.penup()
    cool_turtle.forward(5)
    cool_turtle.pendown()
    cool_turtle.forward(20)
    cool_turtle.penup()
    cool_turtle.left(90)
    cool_turtle.setheading(0)


def write_S(cool_turtle):
    """
    The write_S function will draw up the last letter in my name first by
    turning the turtle red and then finishing the required letters by drawing up
    the S in Chris.
    :param cool_turtle:
    :return:
    """
    cool_turtle.color('red')
    cool_turtle.forward(25)
    cool_turtle.pendown()
    cool_turtle.forward(15)
    cool_turtle.left(90)
    cool_turtle.forward(15)
    cool_turtle.left(90)
    cool_turtle.forward(15)
    cool_turtle.right(90)
    cool_turtle.forward(15)
    cool_turtle.right(90)
    cool_turtle.forward(15)
    cool_turtle.penup()
    cool_turtle.setheading(0)


#==========================================================
def main():
    """
    When this script runs the functions will be called which will then write out my name!!!
    First the main function will set the speed, background color, shape, pensize and color
    before calling the functions. Once all the setup is complete all the functions will be
    called one by one leading to my name being drawn each with a different color on a black
    background.
    """
    epicTurtle = turtle.Turtle()
    epicTurtle.speed(0)
    turtle.bgcolor('black')           # want to make the background a tad more stylish
    epicTurtle.shape('turtle')        # let's make the shape a turtle
    epicTurtle.penup()
    epicTurtle.pensize(5)
    epicTurtle.backward(150)
    epicTurtle.color('purple')        # sets up the color of the first letter here
    epicTurtle.pendown()
    write_C(epicTurtle)
    write_H(epicTurtle)
    write_R(epicTurtle)
    write_I(epicTurtle)
    write_S(epicTurtle)
    epicTurtle.forward(25)

    turtle.getscreen().exitonclick()  # keeps the turtle graphics window open


if __name__ == '__main__':
    main()
