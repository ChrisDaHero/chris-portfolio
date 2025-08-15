'''
Author: Chris Peña
Date: 09/04/24
Class: ISTA 130
Section Leader: Brooke Hesse

Description:
This program will use multiple functions to draw a picture! These functions will be
triangle, square, pentagon and hexagon!
'''

import turtle


def triangle(coolturtle, length):
    """
    The triangle function will set the color of the turtle depending on which turtle
    it is drawing and then will draw it depending on the length provided in the argument.
    After the drawing the first triangle it will change colors then draw the last four
    triangles.
    :param coolturtle:
    :param length:
    :return:
    """
    coolturtle.color("blue")       # first triangle down
    coolturtle.goto(-200, 50)
    coolturtle.right(90)
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.right(120)
    coolturtle.forward(length)
    coolturtle.right(120)
    coolturtle.forward(length)

    coolturtle.right(30)          # second triangle down
    coolturtle.penup()
    coolturtle.forward(length)
    coolturtle.color('yellow')
    coolturtle.pendown()
    coolturtle.right(90)
    coolturtle.forward(length)
    coolturtle.left(120)
    coolturtle.forward(length)
    coolturtle.left(120)
    coolturtle.forward(length)
    coolturtle.right(180)
    coolturtle.forward(length * 2)

    jumppoint = coolturtle.pos()      # wraps up the remaining triangles
    coolturtle.left(120)
    coolturtle.forward(length)
    coolturtle.left(120)
    coolturtle.forward(length)

    coolturtle.goto(jumppoint)
    coolturtle.right(180)

    coolturtle.forward(length * 2)
    coolturtle.right(120)
    coolturtle.forward(length)
    coolturtle.right(120)
    coolturtle.forward(length * 2)
    goorigin(coolturtle)


def square(coolturtle, length):
    """
    The square function is a bit more simple as it only requires the drawing of one shape!
    This function will turn the turtle light blue and travel to the necessary location in
    the space to draw the lines and construct the square segment of the square.
    :param coolturtle:
    :param length:
    :return:
    """
    coolturtle.color('light blue')     # only need to create one square
    coolturtle.right(180)
    coolturtle.goto(-200, 50)
    coolturtle.left(30)
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.right(90)
    coolturtle.forward(length)
    coolturtle.right(90)
    coolturtle.forward(length)
    goorigin(coolturtle)


def hexagon(coolturtle, length):
    """
    Like the other functions hexagon will turn the turtle into a different color and begin
    drawing the lines that form the hexagon pieces of the snakes' bodies.
    :param coolturtle:
    :param length:
    :return:
    """
    coolturtle.color('purple')      # following code finishes hex one
    coolturtle.right(180)
    coolturtle.goto(-200, 50)
    coolturtle.forward(length)
    coolturtle.left(30)
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.right(60)
    coolturtle.forward(length)
    coolturtle.penup()
    coolturtle.right(60)
    coolturtle.forward(length)
    coolturtle.right(60)
    jumppointhex = coolturtle.pos()
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.right(60)
    coolturtle.forward(length)
    coolturtle.penup()
    coolturtle.goto(jumppointhex)

    coolturtle.right(180)           # finishes hex two
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.left(60)
    coolturtle.forward(length)
    coolturtle.left(60)
    coolturtle.penup()
    coolturtle.forward(length)
    coolturtle.left(60)
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.left(60)
    coolturtle.forward(length)
    goorigin(coolturtle)


def pentagon(coolturtle, length):
    """
    Pentagon function will change the turtles color and finish constructing the tail of
    the snake which is a pentagon!
    :param coolturtle:
    :param length:
    :return:
    """
    coolturtle.color('green')
    coolturtle.right(210)
    coolturtle.goto(-8.76, -20)
    coolturtle.forward(length + 51)
    coolturtle.left(90)
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.right(78)
    coolturtle.forward(length)
    coolturtle.right(58)
    coolturtle.forward(length)
    coolturtle.right(88)
    coolturtle.forward(length)
    coolturtle.right(60)
    coolturtle.forward(length)
    goorigin(coolturtle)


def goorigin(coolturtle):
    """
    goorigin is a helper function which moves the turtle to a standard origin in the space.
    This method is called at the end of each shape function.
    :param coolturtle:
    :return:
    """
    coolturtle.penup()
    coolturtle.color('white')   # set the color to white mostly so I can see the turtle lol
    coolturtle.goto(-300, 10)


#==========================================================
def main():
    """
    When you run this program you will see a complete picture of a snake!! First it will set the
    turtle name, background color, shape and pensize. The main method will first call the origin
    function then call the triangle, square, hexagon and pentagon fuctions to finish drawing the
    picture of the snake.
    """
    epicTurtle = turtle.Turtle()
    epicTurtle.speed(0)         # speed must be 0
    turtle.bgcolor('black')     # want to make the background a tad more stylish
    epicTurtle.shape('turtle')  # let's make the shape a turtle
    epicTurtle.pensize(10)      # pensize has to remain 10
    goorigin(epicTurtle)
    triangle(epicTurtle, 70)    # ive scaled down the sizes for the sake of my screen :)
    square(epicTurtle, 70)
    hexagon(epicTurtle, 70)
    pentagon(epicTurtle, 70)

    turtle.getscreen().exitonclick()  # keeps the turtle graphics window open


if __name__ == '__main__':
    main()
