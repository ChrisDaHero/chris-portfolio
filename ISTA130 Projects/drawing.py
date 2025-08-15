'''
Author: Chris Peña
Date: 09/04/24
Class: ISTA 130
Section Leader: Brooke Hesse

Description:
This program will run and create multiple versions of my super cool drawing!!!!
'''


import turtle


def originpoint(coolturtle):
    """
    This function is used as a way to move the turtle to a standard "origin point" when
    constructing the shape.
    :param coolturtle:
    :return:
    """
    coolturtle.penup()
    coolturtle.color('white')  # set the color to white mostly so I can see the turtle lol
    coolturtle.goto(-300, 10)


def shape(coolturtle, length):  # I want to make trapezoids! (A top three shape in my opinion)
    """
    This shape method is called to draw a trapezoid given a required length. To do this nine
    instructions where given to the turtle to draw the shape!
    :param coolturtle:
    :param length:
    :return:
    """
    coolturtle.left(45)
    coolturtle.pendown()
    coolturtle.forward(length)
    coolturtle.right(45)
    coolturtle.forward(length)
    coolturtle.right(45)
    coolturtle.forward(length)
    coolturtle.right(135)
    coolturtle.forward(length * 2.4)


#==========================================================
def main():
    """
    The main function when called creates the turtle, shape, pensize, speed and background color.
    The origin point is then called moving the turtle to the origin spot then moves forward and
    the first shape is drawn. Then the originpoint is called again moved to new location and color
    and drawn again. Lastly the originpoint is called one last time in which a new location is
    found and the last trapezoid is drawn.
    """

    epicturtle = turtle.Turtle()      # turtle initialization plus makes background cooler
    epicturtle.shape('turtle')
    epicturtle.pensize(10)
    epicturtle.speed(0)
    turtle.bgcolor('black')
    originpoint(epicturtle)
    epicturtle.forward(200)           # move turtle to first location
    shape(epicturtle, 100)
    originpoint(epicturtle)

    epicturtle.right(180)             # move turtle to second location and draws in second color
    epicturtle.left(45)
    epicturtle.forward(300)
    epicturtle.right(45)
    epicturtle.color('green')
    shape(epicturtle, 50)
    originpoint(epicturtle)

    epicturtle.right(180)             # moves turtle to third location and draws in third color
    epicturtle.left(45)
    epicturtle.forward(400)
    epicturtle.right(135)
    epicturtle.forward(500)
    epicturtle.left(90)
    epicturtle.color('hotpink')
    shape(epicturtle, 20)
    originpoint(epicturtle)

    turtle.getscreen().exitonclick()  # keeps the turtle graphics window open


if __name__ == '__main__':
    main()
