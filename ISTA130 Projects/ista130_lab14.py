'''
ISTA 130: Classes
Date:
'''

'''
Create a class called Student. 


Init will take two arguments, a name and student ID.
Init will also initialize an empty list for the object, which will store grades. 

Repr will return the student's information (name and student ID). 
Remember, anything returned by repr must be a printable version of the string. 

Make a method called add_grade, which takes a grade and adds it to the list of grades
for the student. 

Make a method that returns the average grade for a student. 
'''

class Student:
    def __init__(self, name, id):
        self.grades = []
        self.name = name
        self.id = id


    def __repr__(self):
        return "Name: " + self.name + "\nID: " + str(self.id)

    def add_grade(self, grade):
        self.grades.append(grade)

    def average(self):
        return sum(self.grades) / len(self.grades)



'''
Create a student instance. 
'''
chris = Student("Chris", 2369140)


'''
Add three grades for your student.
'''
chris.add_grade(28)
chris.add_grade(78)
chris.add_grade(100)

'''
Print the student's details and their average grade. 
'''
print(chris)
print(chris.average())

