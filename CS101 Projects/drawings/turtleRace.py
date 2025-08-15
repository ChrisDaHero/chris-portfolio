import turtle
import random
# Programmer Chris Pena
# This program will simulate a randomly generated race between two turtles

Sora = turtle.Turtle()
Cloud = turtle.Turtle()
goal = turtle.Turtle()
goal.hideturtle()
Cloud.hideturtle()
Sora.hideturtle()
Cloud.shape("turtle")
Sora.shape("turtle")
Cloud.color('blue')
Sora.color('red')
Cloud.speed(1)
Sora.speed(1)
goal.speed(2)
Cloud.width(2)
Sora.width(2)
goal.width(4)
Cloud.penup()
Sora.penup()
goal.penup()
Cloud.goto(-190, 0)
Cloud.showturtle()
Sora.goto(-190, 30)
Sora.showturtle()
goal.goto(260, 0)
goal.color('purple')
goal.pendown()
goal.goto(260, -30)
goal.dot(15, 'purple')
goal.goto(260, 60)
goal.dot(15, 'purple')

while True:
    Cloud.pendown()
    Sora.pendown()
    Cloud.forward(random.randint(10, 20))
    Sora.forward(random.randint(10, 20))
    if Cloud.xcor() > 260 or Sora.xcor() > 260:
        if Cloud.xcor() > Sora.xcor():
            Cloud.write('             Cloud wins')
        if Sora.xcor() > Cloud.xcor():
            Sora.write('              Sora wins')
        break
turtle.done()
