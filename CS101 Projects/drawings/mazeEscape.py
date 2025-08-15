# Programmer Chris Pena
import turtle  # 3.py

# This program will have a line looking for an escape from the maze
import turtle
def drawVerticalLine(x, y, pixels):
    turtle.penup()
    turtle.goto(x, y)
    turtle.setheading(270)
    turtle.pendown()
    turtle.forward(pixels)


def drawHorizontalLine(x, y, pixels):
    turtle.penup()
    turtle.goto(x, y)
    turtle.setheading(0)
    turtle.pendown()
    turtle.forward(pixels)


# Draw the Maze
turtle.speed(500)
turtle.width(3)
drawVerticalLine(-200, 200, 400)
drawVerticalLine(-140, 200, 340)
drawVerticalLine(-80, 140, 280)
drawHorizontalLine(-200, -200, 400)
drawVerticalLine(200, 200, 400)
drawHorizontalLine(-140, 200, 60)
drawHorizontalLine(-140, -140, 60)
drawHorizontalLine(0, 200, 200)
drawVerticalLine(40, 140, 280)
drawHorizontalLine(120, 140, 80)
drawVerticalLine(120, 70, 270)
drawVerticalLine(-20, 100, 300)
drawHorizontalLine(-80, 140, 120)

# Draw the escape route
turtle.speed(1)
turtle.width(1)
turtle.penup()
turtle.goto(-170, 200)
turtle.dot(15, 'blue')
turtle.pendown()
turtle.color('blue')
turtle.goto(-170, -180)
turtle.goto(-50, -180)
turtle.goto(-50, 120)
turtle.goto(-30, 120)
turtle.goto(0, 120)
turtle.goto(0, -180)
turtle.goto(60, -180)
turtle.goto(60, 180)
turtle.goto(-30, 180)
turtle.goto(-30, 210)
turtle.color('green')
turtle.dot(15, 'green')





turtle.done()  # keep the window open