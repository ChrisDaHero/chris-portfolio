import turtle


# Programmer: Chris Pena
# This program draws a whole bunch of octagons along with a whole bunch of squares! Both shapes must be drawn with specific parameters!


def octagon(pixels):
    # TODO: Use a for loop to draw an octagon with pixels length sides
    turtle.goto(-75, 75)
    for side in range(8):
        turtle.forward(pixels)
        turtle.left(45)


turtle.speed(100)
turtle.color('pink')
for figure in range(36):
    octagon(30)
    turtle.left(10)


    def square(pixels):  # TODO: Use a for loop to draw a square with pixels length sides
        turtle.goto(75, -75)
        for side in range(4):
            turtle.forward(pixels)
            turtle.left(90)


turtle.speed(100)
turtle.color('green')
for figure in range(36):
    square(70)
    turtle.left(10)
# TODO: Use a for loop to draw 36 octagons of pixels length 30 in "pink".
#       Change the direction by 10 degrees left each time.
#       The center of this drawing must be at x = -75 and y = 75.


# TODO: Use a for loop to draw 36 squares of pixels length 70 in "green".
#       Change the direction by 10 degrees left each time.
#       The center of this drawing must be at x = 75 and y = -75.


turtle.done()   # keep the window open
