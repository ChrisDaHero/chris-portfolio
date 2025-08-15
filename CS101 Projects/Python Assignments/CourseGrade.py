# Programmer Chris Pena
print("This program will compute a final course grade! ")
print("Please enter the five assignment grades when prompted!")

# I)nput
assignments = float(input("Assignments: "))
test1 = float(input("Test #1: "))
test2 = float(input("Test #2: "))
finalexam = float(input("Final Exam: "))
ocafeedback = float(input("OCAFEEDBACK: "))
ica = float(input("ICA: "))


# P)rocessing
courseGrade = assignments * 0.45 + test1 * 0.15 + test2 * 0.15\
    + finalexam * 0.15 + ocafeedback * 0.06 + ica * 0.04

# O)utput
print()
print('Final Course grade: ', courseGrade)
