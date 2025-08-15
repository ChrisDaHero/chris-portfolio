# This program will compute the minimum amount of coins you will receive between 0...99 cents!
# Programmer Chris Pena
print('This program will compute the minimum amount of coins you will receive between 0...99 cents!')
totalChange = int(input("Enter the amount of change [0...99] please!: "))
remainderhalfdollar = totalChange % 50
Half = totalChange // 50
remainderquarter = remainderhalfdollar % 50
Quarter = remainderquarter // 25
remainderdime = remainderquarter % 25
Dime = remainderdime // 10
remaindernickel = remainderdime % 10
Nickel = remaindernickel // 5
remainderpenny = remaindernickel % 5
Penny = remainderpenny // 1
print(Half, "Half(ves)")
print(Quarter, "Quarter(s)")
print(Dime, "Dime(s)")
print(Nickel, "Nickel(s)")
print(Penny, "Penny(ies)")
