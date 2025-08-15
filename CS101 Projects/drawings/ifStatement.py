# Programmer Chris Pena
# This program will go to 33 random points, label them then change color
import turtle
import random
turtle.penup()
turtle.goto(-300, 0)
turtle.pendown()
turtle.goto(300, 0)
turtle.penup()
turtle.goto(0, -270)
turtle.pendown()
turtle.goto(0, 270)
turtle.penup()
for i in range(33):
    turtle.goto(random.randint(-300, 270), random.randint(-300, 270))
    if turtle.xcor() > 0:
        if turtle.ycor() > 0:
            turtle.color('green')
    if turtle.xcor() < 0:
        if turtle.ycor() < 0:
            turtle.color('red')
    if turtle.xcor() > 0:
        if turtle.ycor() < 0:
            turtle.color('orange')
    if turtle.xcor() < 0:
        if turtle.ycor() > 0:
            turtle.color('blue')
    turtle.dot(6)
    turtle.speed(5)
    turtle.write(turtle.pos())

turtle.done()
