# Programmer Chris Pena
# This program will determine the difference between two different departure times
import math
print('This program will determine the difference between two different departure times!')
trainA = int(input("Train A departs at: "))
trainB = int(input("Train B departs at: "))
trainAhours = trainA // 100
trainAminutes = trainA % 100
trainBhours = trainB // 100
trainBminutes = trainB % 100
trainAoutputminutes = trainAhours * 60 + trainAminutes
trainBoutputminutes = trainBhours * 60 + trainBminutes
Differenceminutes = math.trunc(trainAoutputminutes - trainBoutputminutes).__abs__()
Fixedhours = Differenceminutes // 60
Fixedminutes = Differenceminutes % 60
print("Difference:", Fixedhours, "hours and", Fixedminutes, "minutes")
