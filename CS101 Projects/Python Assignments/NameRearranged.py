# Programmer Chris Pena
# This program will rearrange an inputed name and write it in a new format!
print("This program will rearrange an inputed name!")
inputedname = input("Enter a name like 'Chris G. Pena': ")
search = inputedname.find(".")
firstandinitial = inputedname[0:search+1]
lastname = inputedname[search+1:]
print(lastname, ",", firstandinitial)
