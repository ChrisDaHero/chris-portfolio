'''
Author: <your name>
Date: <the date>
Class: ISTA 130
Section Leader: <your section leader>

Description:
<summary of this program>
'''

# put all of your import statements below this line and then delete this comment

# put all of your function definitions below this line and then delete this comment

def find_insert_position(mammal,list):
    index = 0
    while index < len(list) and mammal > list[index]:
        index +=1
    return index

def populate_lists(m_names,m_body,m_brain):
    file_reader = open('BrainBodyWeightKilos.csv','r')
    for line in file_reader:
        lline = line.strip()
        lline = lline.split(',')
        lline[0] = lline[0].title()
        m_names.append(lline[0])
        m_body.append(float(lline[1]))
        m_brain.append(float(lline[2]))

    
    
def write_converted_csv(new_filen,m_names,m_body,m_brain):
    #float_body = [float(item) for item in m_body]
    #float_brain = [float(item) for item in m_brain]
    filewriter = open(new_filen, 'w')
    for i in range(len(m_body)):
        m_body[i]*=2.205
    #    m_body[i] = float_body[i]*2.205
    for i in range(len(m_brain)):
        m_brain[i]*=0.0022
    #    m_brain[i] = float_brain[i]*0.0022
    for i in range(len(m_names)):

        filewriter.write(m_names[i].title() + ',' + str(round(float(m_body[i]), 2)) + ',' +  str(round(float(m_brain[i]), 2)) + '\n')
    filewriter.close()
#==========================================================
def main():
    '''
    Write a description of what happens when you run
    this file here.
    '''
    # put main code here, make sure each line is indented one level, and delete this comment

   

if __name__ == '__main__':
    main()

names = []
body = []
brain = []
populate_lists(names,body,brain)
while True:
    print("\n")
    animal_n = input('Enter animal name (or "q" to quit):')
    if animal_n == 'q' or animal_n == 'Q':
        write_converted_csv('BrainBodyWeightPounds.csv',names,body,brain)
        break
    animal_n = animal_n.title()
    if animal_n not in names:
        print('File does not contain "' + animal_n + '".')
        yorn = input('Add "' + animal_n + '" to file? (y|n)')
        if yorn == 'y' or yorn == 'Y':
            bodyweight = float(input('Enter body weight for "' + animal_n + '"in kilograms:'))
            brainweight = float(input('Enter brain weight for "' + animal_n + '"in grams:'))
            index = find_insert_position(animal_n,names)
            names.insert(index,animal_n)
            body.insert(index,bodyweight)
            brain.insert(index,brainweight)
            True
        else:
            True
    else:
        index2 = names.index(animal_n)
        print(names[index2] + ': body = ' + str(body[index2]) + ', brain = ' + str(brain[index2]))
        yorn2 = input('Delete "' + animal_n + '"? (y|n)')
        if yorn2 == 'y' or yorn2 == 'Y':
            del names[index2]
            del body[index2]
            del brain[index2]
            True