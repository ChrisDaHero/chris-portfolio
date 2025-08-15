class TVshow:
    def __init__(self, title, seasons, episodes, airtime, genre, ratings):
        self.title = title
        self.seasons = seasons
        self.episodes = episodes
        self.airtime = airtime
        self.genre = genre
        self.ratings = ratings

    def __repr__(self):
        stringofratings = ""
        for rating in self.ratings:
            stringofratings = stringofratings + str(rating) + ", "
        truefinalstring = stringofratings[:-2]
        return "Title: " + self.title + "\n" + "Seasons: " + str(self.seasons) + "\n" + "Episodes: " + str(
            self.episodes) + "\n" + "Airs on: " + self.airtime + "\n" + "Genre: " + self.genre + "\n" + "Ratings: " + truefinalstring

    def rating_stats(self):
        tvDict = {}
        lowestRating = 10.0
        highestRating = 0.0
        for rating in self.ratings:
            if rating < lowestRating:
                lowestRating = rating
            elif rating > highestRating:
                highestRating = rating

        averageRating = 0.0
        for rating in self.ratings:
            averageRating = averageRating + rating


        averageRating = averageRating / len(self.ratings)
        listofrating = [round(lowestRating, 1), round(highestRating, 1), round(averageRating, 1)]

        tvDict[self.title] = listofrating
        return tvDict



def main():
    currShow = TVshow('Rick and Morty', 6, 60, 'Sundays @ 9pm', 'Cartoon, Comedy', [9.1, 8.7, 9.3])
    print(currShow)
    print(currShow.rating_stats())




if __name__ == '__main__':
    main()
