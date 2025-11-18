// -------------------------------------------------------
// Assignment_4
// Written by: {name: Haonan LI Student ID:40187232}
// Date: 2023/11/26
// For COMP 248 Section {R} – Fall 2023
// --------------------------------------------------------

import com.sun.source.tree.NewArrayTree;

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        //Set a boolean to determine the loop
        boolean answer = true;
        //set a Scanner
        Scanner mykey = new Scanner(System.in);
        //write a driver,Creates at least 5 PoS.
        Sales S = new Sales(2, 1, 0, 4, 1);
        PrePaiCard Pre0 = new PrePaiCard("Vegetarian", 420825164, 25, 12);
        PrePaiCard Pre1 = new PrePaiCard("Carnivore", 21703195, 3, 12);
        PrePaiCard Pre2 = new PrePaiCard("Carnivore", 95432806, 7, 9);
        PrePaiCard[] PArray = new PrePaiCard[3];

        PArray[0] = Pre0;
        PArray[1] = Pre1;
        PArray[2] = Pre2;

        Sales S1 = new Sales(2, 1, 0, 4, 1);
        Sales S2 = new Sales(0, 1, 5, 2, 0);
        Sales S3 = new Sales(3, 2, 4, 1, 2);
        Sales S4 = new Sales(3, 2, 4, 1, 2);

        PrePaiCard Pre3 = new PrePaiCard("Pescatrian", 95432806, 1, 6);
        PrePaiCard Pre4 = new PrePaiCard("Halal", 42087913, 18, 12);
        PrePaiCard Pre5 = new PrePaiCard("Kosher", 40735421, 5, 4);
        PrePaiCard[] NewArray;
        NewArray = new PrePaiCard[3];
        NewArray[0] = Pre3;
        NewArray[1] = Pre4;
        NewArray[2] = Pre5;

        Pos p = new Pos(S, PArray);
        Pos p2 = new Pos(S, NewArray);
        Pos p3 = new Pos(S1, NewArray);
        Pos p4 = new Pos(S3, null);
        Pos p5 = new Pos(S4, null);

        Pos[] aPos = new Pos[5];
        aPos[0] = p;
        aPos[1] = p2;
        aPos[2] = p3;
        aPos[3] = p4;
        aPos[4] = p5;

        while (answer) {

            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println("| Welcome to Concordia CostLessBites Catering Sales Counter Application       |");
            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println("| What would you like to do?                                                  |");
            System.out.println("| 1 >> See the content of all PoSs                                            |");
            System.out.println("| 2 >> See the content of one PoS                                             |");
            System.out.println("| 3 >> List PoSs with same $ amount of sales                                  |");
            System.out.println("| 4 >> List PoSs with same number of Sales categories                         |");
            System.out.println("| 5 >> List PoSs with same $ amount of Sales and same number of prepaid cards |");
            System.out.println("| 6 >> Add a PrePaiCard to an existing PoS                                    |");
            System.out.println("| 7 >> Remove an existing prepaid card from a PoS                             |");
            System.out.println("| 8 >> Update the expiry date of an existing Prepaid card                     |");
            System.out.println("| 9 >> Add Sales to a PoS                                                     |");
            System.out.println("| 0 >> To quit                                                                |");
            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println();
            System.out.print("Please enter your choice and press <Enter>:");
            int MyChoice = mykey.nextInt();

            switch (MyChoice) {

                case 1: {
                    //See the content of all PoSs
                    System.out.println("Content of each PoS:");
                    System.out.println("---------------------");
                    for (int i = 0; i < aPos.length; i++) {
                        System.out.println("PoS #" + i + ":");
                        System.out.println(aPos[i].toString() + "\n");
                    }

                }
                break;

                case 2: {
                    //See the content of one PoS
                    System.out.print("Which PoS you want to see the content of? (Enter number 0 to 4):");
                    int NumPos = mykey.nextInt();
                    while (NumPos < 0 || NumPos > 4) {
                        System.out.println("Sorry but there is no PoS number " + NumPos);
                        System.out.print("--> Try again: (Enter number 0 to 4): ");
                        NumPos = mykey.nextInt();
                    }
                    System.out.println(aPos[NumPos].toString());
                }
                break;

                case 3: {
                    //List PoSs with same $ amount of sales
                    System.out.println("List of PoSs with same total $ Sales:");
                    for (int i = 0; i < aPos.length - 1; i++) {
                        for (int j = i + 1; j < aPos.length; j++) {
                            if (aPos[i].ReturnTotal() == aPos[j].ReturnTotal()) {
                                System.out.println("PoSs " + i + " and " + j + " both have " + aPos[i].ReturnTotal());
                            }
                        }
                    }

                }
                break;

                case 4: {
                    //List PoSs with same number of Sales categories
                    System.out.println("List of PoSs with same Sales categories:");
                    for (int i = 0; i < aPos.length - 1; i++) {
                        for (int j = i + 1; j < aPos.length; j++) {
                            if (aPos[i].ReturnTotal() == aPos[j].ReturnTotal()) {
                                System.out.println("PoSs " + i + " and " + j + " both have " + aPos[i].Breakdown());
                            }
                        }
                    }
                }
                break;

                case 5: {
                    //List PoSs with same $ amount of Sales and same number of prepaid cards
                    System.out.println("List of PoSs with same $ amount of sales and same number of PrePaiCards :");
                    for (int i = 0; i < aPos.length - 1; i++) {
                        for (int j = i + 1; j < aPos.length; j++) {
                            if (aPos[i].ReturnTotal() == aPos[j].ReturnTotal() && aPos[i].ReturnNumOfPrepaidCard() == aPos[j].ReturnNumOfPrepaidCard()) {
                                System.out.println("PoSs " + i + " and " + j);
                            }
                        }
                    }
                }
                break;

                case 6: {
                    //Add a PrePaiCard to an existing PoS
                    System.out.print("Which PoS to you want to add an PrePaiCard to? (Enter number 0 to 4): ");
                    int NumPrePaiCard = mykey.nextInt();
                    while (NumPrePaiCard < 0 || NumPrePaiCard > 4) {
                        System.out.println("Sorry but there is no PoS number " + NumPrePaiCard);
                        System.out.print("--> Try again: (Enter number 0 to 4): ");
                        NumPrePaiCard = mykey.nextInt();
                    }
                    System.out.println("Please enter the following information so that we may complete the PrePaiCard-");

                    System.out.println("--> Type of PrePaiCard (Carnivore, Halal, Kosher, Pescatarian, Vegetarian, Vigan):");
                    String CardType = mykey.next();
                    System.out.print("--> Id of the prepaid card owner: ");
                    int cardHolderId = mykey.nextInt();

                    System.out.print("--> Expiry day number and month (seperate by a space): ");
                    int expiryDay = mykey.nextInt();
                    int expiryMonth = mykey.nextInt();

                    PrePaiCard newCard = new PrePaiCard(CardType, cardHolderId, expiryDay, expiryMonth);

                    aPos[NumPrePaiCard].AddNewPrePaiCard(newCard);
                    System.out.println("You now have " + aPos[NumPrePaiCard].ReturnNumOfPrepaidCard() + " PrePaiCard");
                }
                break;

                case 7: {
                    //Remove an existing prepaid card from a PoS
                    System.out.print("Which PoS you want to remove an PrePaiCard from? (Enter number 0 to 4): ");
                    int PosRemove = mykey.nextInt();
                    int NumRemove;
                    while (PosRemove < 0 || PosRemove > 4) {
                        System.out.println("Sorry but there is no PoS number " + PosRemove);
                        System.out.print("--> Try again: (Enter number 0 to 4): ");
                        PosRemove = mykey.nextInt();
                    }
                    System.out.println("Enter number 0 to 2: ");
                    NumRemove = mykey.nextInt();
                    //Sorry that PoS has no PrePaiCards
                    if (aPos[PosRemove].RemovePrePaidCard(NumRemove)) {
                        System.out.println("PrePaiCard was removed successfully");
                    } else {
                        System.out.println("Sorry that PoS has no PrePaiCards");
                    }

                }
                break;

                case 8: {
                    //Update the expiry date of an existing Prepaid card
                    System.out.print("Which PoS do you want to update an PrePaiCard from? (Enter number 0 to 4) ");
                    int NumUpdate = mykey.nextInt();
                    while (NumUpdate < 0 || NumUpdate > 4) {
                        System.out.println("Sorry but there is no PoS number " + NumUpdate);
                        System.out.print("--> Try again: (Enter number 0 to 4): ");
                        NumUpdate = mykey.nextInt();
                    }
                    System.out.println("Which PrePaiCard do you want to update? (Enter number 0 to 0): ");
                    NumUpdate = mykey.nextInt();

                    System.out.print("--> Enter new expiry date day number and month (seperate by a space):");
                    int expiryDay = mykey.nextInt();
                    int expiryMonth = mykey.nextInt();
                    aPos[NumUpdate].UpdateExpiryDM(expiryDay,expiryMonth,NumUpdate);
                }
                System.out.println("Expiry Date updated.");
                break;

                case 9: {
                    //Add Sales to a PoS
                    System.out.print("Which PoS do you want to add Sales to? (Enter number 0 to 4): ");
                    int NumAddSales = mykey.nextInt();
                    while (NumAddSales < 0 || NumAddSales > 4) {
                        System.out.println("Sorry but there is no PoS number " + NumAddSales);
                        System.out.print("--> Try again: (Enter number 0 to 4): ");
                        NumAddSales = mykey.nextInt();
                    }
                        System.out.println("How many junior, teen ,medium,big and family meal menu do you want to add?");
                        System.out.print("Enter 5 numbers (seperated by a space): ");
                        int Numjunior = mykey.nextInt();
                        int Numteen = mykey.nextInt();
                        int NumMedium = mykey.nextInt();
                        int Numbig = mykey.nextInt();
                        int Numfamily = mykey.nextInt();
                        aPos[NumAddSales].AddMealsSales(Numjunior,Numteen,NumMedium,Numbig,Numfamily);
                        System.out.println("You now have $" + aPos[NumAddSales].ReturnTotal());


                }
                break;

                case 0: {
                    //To quit
                    answer = false;
                    System.out.println("Thank you for using Concordia CostLessBites Catering Sales Counter Application!");
                }
                break;
            }
        }

    }
}