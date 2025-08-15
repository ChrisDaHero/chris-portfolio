import turtle
# Programmer Chris Pena


def click(x, y):
    turtle.penup()
    turtle.goto(x, y)
    if turtle.xcor() > 0:
        turtle.color('green')
    if turtle.xcor() < 0:
        turtle.color('red')
    turtle.write(turtle.pos())


turtle.listen()
turtle.onscreenclick(click)


turtle.done()
