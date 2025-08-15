# Programmer Chris Pena
print("This program will compute a final course grade! ")
print("Please enter the five assignment grades when prompted!")

# I)nput
Aleksobjectives = float(input("Aleksobjectives: "))
writtenassignments = float(input("writtenassignments: "))
Aleksquizzes = float(input("Aleksquizzes: "))
test1 = float(input("Test #1: "))
test2 = float(input("Test #2: "))
test3 = float(input("Test #3: "))
finalexam = float(input("Final Exam: "))

# P)rocessing
courseGrade = Aleksobjectives * 0.108 + writtenassignments * 0.117 + test1 * 0.167 + test2 * 0.167\
    + Aleksquizzes * .025 + finalexam * 0.25 + test3 * 0.167

# O)utput
print()
print('Final Course grade: ', courseGrade)
