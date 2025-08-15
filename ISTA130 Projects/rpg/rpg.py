"""
Name: Chris Peña
Date: 12/6/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""
import random


class Fighter:
    """
    Fighter class which will have all the functions required
    """

    def __init__(self, name):
        """
        Initialize the Fighter class
        :param name:
        """
        self.name = name
        self.hit_points = 10

    def __repr__(self):
        """
        Will return string representation of the Fighter
        :return: string representation of the Fighter
        """
        return self.name + " (HP: " + str(self.hit_points) + ")"

    def take_damage(self, damage):
        """
        Will simulate damage taken by the Fighter
        :param damage: hit points taken by the Fighter
        """
        self.hit_points -= damage
        if self.hit_points <= 0:
            print("\tAlas, " + self.name + " has fallen!")

        else:
            print("\t" + self.name + " has " + str(self.hit_points) + " hit points remaining.")

    def attack(self, other):
        """
        Will simulate an attack from one fighter to the other
        :param other: the "other" fighter
        """
        print(self.name + " attacks " + other.name + "!")
        hitchance = random.randrange(1, 21)
        if hitchance >= 12:
            damage = random.randrange(1, 7)
            print("\tHits for " + str(damage) + " hit points!")
            other.take_damage(damage)
        else:
            print("\tMisses!")

    def is_alive(self):
        """
        Will check if the Fighter is alive
        :return: True if fighter is alive, else False
        """
        if self.hit_points <= 0:
            return False
        else:
            return True


def combat_round(fighter1, fighter2):
    """
    Will simulate combat between two fighters
    :param fighter1:
    :param fighter2:
    """
    fighter1roll = random.randrange(1, 7)
    fighter2roll = random.randrange(1, 7)
    if fighter1roll == fighter2roll:
        print("Simultaneous!")
        fighter1.attack(fighter2)
        fighter2.attack(fighter1)

    elif fighter1roll > fighter2roll:
        fighter1.attack(fighter2)
        if fighter2.is_alive():
            fighter2.attack(fighter1)

    elif fighter2roll > fighter1roll:
        fighter2.attack(fighter1)
        if fighter1.is_alive():
            fighter1.attack(fighter2)


def main():
    """
    Main which loops a fighting rpg system between two fighters
    :return:
    """
    fighter1 = Fighter("Death_Mongrel")
    fighter2 = Fighter("Hurt_then_Pain")
    currround = 1
    while fighter1.is_alive() and fighter2.is_alive():
        print("=================== ROUND " + str(currround) + " ===================")
        print(repr(fighter1))
        print(repr(fighter2))
        input("Enter to Fight!\n")
        combat_round(fighter1, fighter2)
        currround += 1

    print("\n")
    print("The battle is over!")
    print(repr(fighter1))
    print(repr(fighter2))


if __name__ == "__main__":
    main()
