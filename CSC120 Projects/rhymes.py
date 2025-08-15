openfile = open(input(), "r")
perfectrhymes = []
pronunciationdic = {}
for words in openfile:
    newwords = words.strip().split(" ", 1)
    pronunciationdic[newwords[0]] = [newwords[1].strip()]
# the above will create a dictionary from the words in openfile


word_input = input().upper()
pronunciationofword = pronunciationdic[word_input]
new = [piece for line in pronunciationofword for piece in line.split()]
# the above code will take a input value and store it in word_input
# the code will then make a list from the phonemes in word_input named new


count = 0
index = 0
for items in new:
    if "1" in items:
        index = count
    else:
        count = count + 1
# this part of code will find the index of the strong phoneme in new


finalcount = 0
superindex = 0
for values in pronunciationdic:
    inside_values = pronunciationdic[values]
    fixedinside = [piece for line in inside_values for piece in line.split()]
    finalcount = 0
    superindex = 0
    # the above will make a list of the phonemes in each word
    for newitems in fixedinside:
        if "1" in newitems:
            superindex = finalcount
        else:
            finalcount = finalcount + 1
        # then it will find the index of the strong phoneme
        if fixedinside[superindex:] == new[index:] and \
                fixedinside[superindex - 1] != new[index - 1]:
            for key, value in pronunciationdic.items():
                if inside_values == value and key not in perfectrhymes:
                    perfectrhymes.append(key)
# and finally it will check to see if the word is a perfect rhymes
# if the word is a perfect rhyme it will be appended into a list.


for new in sorted(perfectrhymes):
    # this list will then be sorted alphabetically
    # and will print each word in alphabetical order
    print(new)
