import turtle
# Programmer Chris Pena


def up():
    turtle.setheading(90)
    turtle.forward(60)
    turtle.onkey(up, "u")


def right():
    turtle.setheading(0)
    turtle.forward(60)
    turtle.onkey(right, "r")


def left():
    turtle.setheading(180)
    turtle.forward(60)
    turtle.onkey(left, "l")


def down():
    turtle.setheading(270)
    turtle.forward(60)
    turtle.onkey(down, "d")


def offevent():
    turtle.penup()
    turtle.onkey(offevent, "n")


def onevent():
    turtle.pendown()
    turtle.onkey(onevent, "y")


def function(x, y):
    turtle.penup()
    turtle.goto(x, y)
    turtle.dot(5)


turtle.listen()
turtle.hideturtle()
turtle.onkey(up, 'u')
turtle.onkey(right, "r")
turtle.onkey(left, "l")
turtle.onkey(down, "d")
turtle.onkey(offevent, "n")
turtle.onkey(onevent, "y")
turtle.onscreenclick(function)

turtle.mainloop()
