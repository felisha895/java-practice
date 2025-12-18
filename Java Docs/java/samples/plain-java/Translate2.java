// Translate the following Python code to Java

/*
    def main():
    countryList = [
        "Argentina", 
        "Brazil",
        "Canada",
        "France",
        "Haiti",
        "Indonesia",
        "Japan",
        "Libya",
        "Mexico",
        "Norway"
    ]

    popList =   [45, 213, 38, 65, 11, 276, 126, 7, 130, 5]
    areaList =  [2796, 8516, 9985, 552, 28, 1911, 378, 1676, 1964, 324]
    expecList = [76, 75, 82, 82, 63, 71, 84, 72, 75, 82]

    # start functionality
    displayIntro()
    choice = ""
    while (choice != 4):
        displayMenu()
        choice = int(input())
        if (choice == 1):
            countryIndex = getValidCountryIndex(countryList)
            displayCountryData(countryList, popList, areaList, expecList, countryIndex)
        elif (choice == 2):
            cIndex1 = getValidCountryIndex(countryList)
            cIndex2 = getValidCountryIndex(countryList)
            displayTwoCountryData(countryList, popList, areaList, expecList, cIndex1, cIndex2)
        elif (choice == 3):
            displayAllData(countryList, popList, areaList, expecList)
        elif (choice == 4):
            print("Thanks for using our application. \nGood bye.")
        else:
            print("Invalid choice, enter 1-4.")


def displayIntro():
    print("****************************************************")
    print("*******         Welcome to the                ******")
    print("*******    Country Fact Application           ******")
    print("*******                                       ******")
    print("*******     Where you can learn facts         ******")
    print("*******   about countries of the world        ******")
    print("****************************************************")

def displayMenu():
    print()
    print("Here are your choices:")
    print("(1) Display facts about a country")
    print("(2) Compare facts for teo countries")
    print("(3) Display all the facts four our list of countries")
    print("(4) End this program")
    print()
    print("Enter your choice: ", end="")

def getValidCountryIndex(countryList):
    country = input("Enter a country name: ")
    countryIndex = sequentialSearch(countryList, country)
    while (countryIndex == -1):
        print("Country not found.")
        country = input("Enter a country name: ")
        countryIndex = sequentialSearch(countryList, country)
    return countryIndex

def sequentialSearch(aList, target):
    for index in range(len(aList)): # looping through each index from the list
        if target == aList[index]: # Return the item that was found from the list
            return index
    return -1 # If the item wasn't found, it returns the last item by default

def displayCountryData(countryList, popList, areaList, expecList, index):
    print("\n=======================================")
    print("Country:", countryList[index])
    print("Population:", popList[index])
    print("Area:", areaList[index])
    print("Life expectancy:", expecList[index])

def displayAllData(countryList, popList, areaList, expecList):
    print("\n=======================================")
    print("Country Population Area Life Expectancy")
    for index in range(len(countryList)):
        print(countryList[index], popList[index], areaList[index], expecList[index])

def displayTwoCountryData(countryList, popList, areaList, expecList, index1, index2):
    print("\n=======================================")
    print("Country:", countryList[index1], countryList[index2])
    print("Population:", popList[index1], popList[index2])
    print("Area:", areaList[index1], areaList[index2])
    print("Life expectancy:", expecList[index1], expecList[index2])



# do not add anything after this
main()
*/

import java.util.Scanner;

public class Translate2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) { // Main function containing the lists and function calls
        String[] countryList = {
            "Argentina", 
            "Brazil",
            "Canada",
            "France",
            "Haiti",
            "Indonesia",
            "Japan",
            "Libya",
            "Mexico",
            "Norway"
        };

        int[] popList =   {45, 213, 38, 65, 11, 276, 126, 7, 130, 5};
        int[] areaList =  {2796, 8516, 9985, 552, 28, 1911, 378, 1676, 1964, 324};
        int[] expecList = {76, 75, 82, 82, 63, 71, 84, 72, 75, 82};

        displayIntro();
        int choice = 0;
        while (choice != 4) {
            displayMenu();
            choice = sc.nextInt();
            sc.nextLine(); // consume newline
            if (choice == 1) {
                int countryIndex = getValidCountryIndex(countryList);
                displayCountryData(countryList, popList, areaList, expecList, countryIndex);
            } else if (choice == 2) {
                int cIndex1 = getValidCountryIndex(countryList);
                int cIndex2 = getValidCountryIndex(countryList);
                displayTwoCountryData(countryList, popList, areaList, expecList, cIndex1, cIndex2);
            } else if (choice == 3) {
                displayAllData(countryList, popList, areaList, expecList);
            } else if (choice == 4) {
                System.out.println("Thanks for using our application. \nGood bye.");
            } else {
                System.out.println("Invalid choice, enter 1-4.");
            }
        }
    }
    public static void displayIntro() { // Function to display the introduction message
        System.out.println("****************************************************");
        System.out.println("*******         Welcome to the                ******");
        System.out.println("*******    Country Fact Application           ******");
        System.out.println("*******                                       ******");
        System.out.println("*******     Where you can learn facts         ******");
        System.out.println("*******   about countries of the world        ******");
        System.out.println("****************************************************");
    }
    public static void displayMenu() { // Function to display the menu options
        System.out.println();
        System.out.println("Here are your choices:");
        System.out.println("(1) Display facts about a country");
        System.out.println("(2) Compare facts for two countries");
        System.out.println("(3) Display all the facts for our list of countries");
        System.out.println("(4) End this program");
        System.out.println();
        System.out.print("Enter your choice: ");
    }
    public static int getValidCountryIndex(String[] countryList) { // Function to get a valid country index from user input
        System.out.print("Enter a country name: ");
        String country = sc.nextLine();
        int countryIndex = sequentialSearch(countryList, country);
        while (countryIndex == -1) {
            System.out.println("Country not found.");
            System.out.print("Enter a country name: ");
            country = sc.nextLine();
            countryIndex = sequentialSearch(countryList, country);
        }
        return countryIndex;
    }
    public static int sequentialSearch(String[] aList, String target) { // Function to look for the target in the list and return its index
        for (int index = 0; index < aList.length; index++) {
            if (target.equals(aList[index])) {
                return index;
            }
        }
        return -1;
    }
    public static void displayCountryData(String[] countryList, int[] popList, int[] areaList, int[] expecList, int index) {
        System.out.println("\n=======================================");
        System.out.println("Country: " + countryList[index]);
        System.out.println("Population: " + popList[index]);
        System.out.println("Area: " + areaList[index]);
        System.out.println("Life expectancy: " + expecList[index]);
    }
    public static void displayAllData(String[] countryList, int[] popList, int[] areaList, int[] expecList) {
        System.out.println("\n=======================================");
        System.out.println("Country Population Area Life Expectancy");
        for (int index = 0; index < countryList.length; index++) {
            System.out.println(countryList[index] + " " + popList[index] + " " + areaList[index] + " " + expecList[index]);
        }
    }
    public static void displayTwoCountryData(String[] countryList, int[] popList, int[] areaList, int[] expecList, int index1, int index2) {
        System.out.println("\n=======================================");
        System.out.println("Country: " + countryList[index1] + " " + countryList[index2]);
        System.out.println("Population: " + popList[index1] + " " + popList[index2]);
        System.out.println("Area: " + areaList[index1] + " " + areaList[index2]);
        System.out.println("Life expectancy: " + expecList[index1] + " " + expecList[index2]);
    }
}
