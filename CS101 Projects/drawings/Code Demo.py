# Programmer: Chris Pena
import turtle
import random
turtle.penup()
turtle.goto(0, 20)
turtle.write(random.randint(20, 30), random.randint(20, 30))
if turtle.xcor() >= 0:
    turtle.penup()
    turtle.goto(0, 0)
    turtle.write(random.randint(20, 30), random.randint(20, 30))
if turtle.xcor() >= 0:
    turtle.penup()
    turtle.goto(0, -20)
    turtle.write(random.randint(20, 30), random.randint(20, 30))
if turtle.xcor() >= 0:
    turtle.goto(-10, 20)
    turtle.done()

