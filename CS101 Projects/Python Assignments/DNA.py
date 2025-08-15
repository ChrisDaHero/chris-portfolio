# Programmer Chris Pena
# This program will search through a DNA strand split it and then place the new imputed strand within it!
print('This program will search through a DNA strand split it and then place the new imputed strand within it!')
originalinput = input("Original:")
newinput = input("New:")
searchinput = input('Search:')
index = originalinput.find(searchinput)
finalstring = originalinput[0:index] + newinput + originalinput[index:]
print("Increased:", finalstring)
