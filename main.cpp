#include <iostream>
#include <string>
#include <random>
#include <array>

using namespace std;

void rules() {
    // Rules of the game
    cout << "Rules of the BulCow Game:" << endl;
    cout << "1. You and the computer will take turns guessing each other's 5-digit numbers." << endl;
    cout << "   - A 'bull' indicates a correct digit in the correct position." << endl;
    cout << "   - A 'cow' indicates a correct digit but in the wrong position." << endl;
    cout << "2. The game continues until either you or the computer achieves more than 10 bulls or more than 15 cows." << endl;
}

bool whoWin(array<int, 2> userScore, array<int, 2> computerScore) {
    // Determining if someone has won
    int bullThreshold = 10;
    int cowThreshold = 15;

    bool userHasMoreBulls = userScore[0] > computerScore[0] && userScore[0] > bullThreshold;
    bool userHasMoreCows = userScore[1] > computerScore[1] && userScore[1] > cowThreshold;
    bool userWon = userHasMoreBulls || userHasMoreCows;

    bool computerHasMoreBulls = computerScore[0] > userScore[0] && computerScore[0] > bullThreshold;
    bool computerHasMoreCows = computerScore[1] > userScore[1] && computerScore[1] > cowThreshold;
    bool computerWon = computerHasMoreBulls || computerHasMoreCows;

    if (userWon) {
        cout << "Congratulations! You won!" << endl;
        return false;
    } else if (computerWon) {
        cout << "Sorry... Computer won" << endl;
        return false;
    }
    return true;
}

string computerNumberGenerator() {
    // Generating random 5-digit number
    random_device rd;
    mt19937 gen(rd());
    uniform_int_distribution<> dis(10000, 99999);
    return to_string(dis(gen));
}

array<string, 3> turn(array<string, 3> guessCorrect) {
    // Determining whose turn it is and getting the numbers
    string computerNumber = computerNumberGenerator();
    
    if (guessCorrect[2] == "0") {
        cout << "Your turn to guess! Computer will create a number for you" << endl;
        guessCorrect[0] = gameInput();
        guessCorrect[1] = computerNumber;
        guessCorrect[2] = "1";
    } else {
        cout << "Computer's turn to guess! Create a number for it to guess" << endl;
        guessCorrect[0] = computerNumber;
        guessCorrect[1] = gameInput();
        guessCorrect[2] = "0";
    }
}

string gameInput() {
    // Getting user input and validating it
    string userNumber;
    int userNumberInt = 0;
    while (true) {
        cout << "Write a 5-digit number: ";
        cin >> userNumber;
        try {
            userNumberInt = stoi(userNumber);
            if (userNumberInt <= 10000 || userNumberInt >= 99999) {
                cout << "You need to write a 5 digit number!" << endl;
                continue;
            }
            break;
        } catch (const exception& e) {
            cout << "The error was: " << e.what() << endl;
        }
    }
    return userNumber;
}

array<int, 2> game(array<string, 3> guessCorrect) {
    // Comparing 2 numbers and counting bulls and cows
    string tempGuessed = guessCorrect[0];
    string tempCorrect = guessCorrect[1];
    int guesserBull = 0;
    int guesserCow = 0;
    char guessed, correct;

    for (int i = 0; i < 5; i++) {
        correct = tempCorrect[i];
        for (int j = 0; j < 5; j++) {
            guessed = tempGuessed[j];
            // Checking if characters are equal and at which position
            if (correct == guessed && i == j) {
                // Avoiding double counting
                tempCorrect[i] = 'A';
                tempGuessed[j] = 'B';
                guesserBull++;
                break;
            } else if (correct == guessed && i != j) {
                // Avoiding double counting
                tempCorrect[i] = 'A';
                tempGuessed[j] = 'B';
                guesserCow++;
                break;
            }
        }
    }

    cout << "Guessed number was: " << guessCorrect[0] << "\nCorrect number was: " << guessCorrect[1] << endl;
    cout << "Guesser got " << guesserBull << " bull(s) and " << guesserCow << " cow(s)" << endl;
    cout << "==========================================================" << endl;
    array<int, 2> score = {guesserBull, guesserCow};
    return score;
}

int main() {
    bool menuRunning = true;
    string menuChoice;
    bool gameRunning = true;
    array<int, 2> score;

    cout << "Welcome to the BulCow Game!" << endl;

    while (menuRunning) {
        array<string, 3> guessCorrect = {"0", "0", "0"}; // guessedNumber, correctNumber, turn(0-user, 1-computer)
        array<int, 2> userScore = {0, 0}; // Bull, cow
        array<int, 2> computerScore = {0, 0}; // Bull, cow

        cout << "==========================================================" << endl;
        cout << "What do you want to do:\n1.Start Game\n2.Rules\n3.Exit" << endl;
        cout << "Type your answer here: ";
        cin >> menuChoice;

        if (menuChoice == "1") {
            while (gameRunning) {
                cout << "==========================================================" << endl;
                guessCorrect = turn(guessCorrect);
                score = game(guessCorrect);
                
                if (guessCorrect[2] == "1") { // Who was the guesser
                    for (int i = 0; i < 2; i++) {
                        userScore[i] += score[i];  // Add bulls and cows
                    }
                } else {
                    for (int i = 0; i < 2; i++) {
                        computerScore[i] += score[i];  // Add bulls and cows
                    }
                }

                cout << "Your score: " << userScore[0] << " bull(s) and " << userScore[1] << " cow(s)" << endl;
                cout << "Computer score: " << computerScore[0] << " bull(s) and " << computerScore[1] << " cow(s)" << endl;
                gameRunning = whoWin(userScore, computerScore);
            }
        } else if (menuChoice == "2") {
            rules();
        } else if (menuChoice == "3") {
            menuRunning = false;
        } else {
            cout << "You need to type 1, 2 or 3!" << endl;
        }
    }

    cout << "\nDone." << endl;
    return 0;
}
