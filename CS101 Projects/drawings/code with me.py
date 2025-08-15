import turtle
import random

blue = turtle.Turtle()
green = turtle.Turtle()
blue.shape("turtle")
green.shape("turtle")
blue.color('blue')
green.color('green')
blue.hideturtle()
green.hideturtle()


blue.showturtle()
green.showturtle()
while True:
    blue.forward(random.randint(10, 20))
    green.forward(random.randint(10, 20))
    blue.dot(5)
    green.dot(5)
    if blue.xcor() > 200 or green.xcor() > 200:
        if blue.xcor() > green.xcor():
            blue.write('          blue wins')
        if green.xcor() > blue.xcor():
            green.write('            green wins')
        break

turtle.done()