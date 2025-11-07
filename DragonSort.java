/*
I read through the assignment and resources and even did some googling,
but I don't understand how interfaces work.
So I just made a program that sorts objects,
as I belive that's the goal for the assignment.
*/
public class DragonSort {
    public static int RandomInt (int Min, int Max){//random number generator.
        return (int)(Math.random() * (Max - Min) + Min);
    }
    public static int[] Swap(int[]z, int x) {//swaps the integers in the inputed location
        int b=z[x];
        z[x]=z[x+1];
        z[x+1]=b;
        return z;
    }
    public static void main (String[] args) {

        int Y;
        System.out.println();
        System.out.println("Generating Dragons...");
        System.out.println();

        //So many dragons!
        Drake D1=new Drake();
        D1.SetupDrake("Itrenor", "Blue", RandomInt(0, 5));
        Y = 12*(D1.Stage+RandomInt(1,3));
        D1.SetupStats(Y, Y, D1.Stage+RandomInt(2,4), D1.Stage+RandomInt(2,3));
        System.out.println(D1.PrintStats());
        System.out.println();

        Drake D2=new Drake();
        D2.SetupDrake("Scorch", "Red", RandomInt(0, 5));
        Y = 10*(D2.Stage+RandomInt(1,3));
        D2.SetupStats(Y, Y, D2.Stage+RandomInt(2,4), D2.Stage+RandomInt(2,3));
        System.out.println(D2.PrintStats());
        System.out.println();
        
        Drake D3=new Drake();
        D3.SetupDrake("Gernarth", "Black", RandomInt(0, 5));
        Y = 15*(D3.Stage+RandomInt(1,3));
        D3.SetupStats(Y, Y, D3.Stage+RandomInt(2,4), D3.Stage+RandomInt(2,3));
        System.out.println(D3.PrintStats());
        System.out.println();

        Drake D4=new Drake();
        D4.SetupDrake("Blight_Blaze", "Green", RandomInt(0, 5));
        Y = 12*(D4.Stage+RandomInt(1,3));
        D4.SetupStats(Y, Y, D4.Stage+RandomInt(2,4), D4.Stage+RandomInt(2,3));
        System.out.println(D4.PrintStats());
        System.out.println();

        Drake D5=new Drake();
        D5.SetupDrake("Cronarth", "Black", RandomInt(0, 5));
        Y = 12*(D5.Stage+RandomInt(1,3));
        D5.SetupStats(Y, Y, D5.Stage+RandomInt(2,4), D5.Stage+RandomInt(2,3));
        System.out.println(D5.PrintStats());
        System.out.println();

        Drake D6=new Drake();
        D6.SetupDrake("Aldridyg", "White", RandomInt(0, 5));
        Y = 12*(D6.Stage+RandomInt(1,3));
        D6.SetupStats(Y, Y, D6.Stage+RandomInt(2,4), D6.Stage+RandomInt(2,3));
        System.out.println(D6.PrintStats());
        System.out.println();

        Drake D7=new Drake();
        D7.SetupDrake("Zirvirym", "Silver", RandomInt(0, 5));
        Y = 12*(D1.Stage+RandomInt(1,3));
        D7.SetupStats(Y, Y, D7.Stage+RandomInt(2,4), D7.Stage+RandomInt(2,3));
        System.out.println(D7.PrintStats());
        System.out.println();

        Drake D8=new Drake();
        D8.SetupDrake("Flame", "Red", RandomInt(0, 5));
        Y = 12*(D8.Stage+RandomInt(1,3));
        D8.SetupStats(Y, Y, D8.Stage+RandomInt(2,4), D8.Stage+RandomInt(2,3));
        System.out.println(D8.PrintStats());
        System.out.println();

        Drake D9=new Drake();
        D9.SetupDrake("Rannai", "Purple", RandomInt(0, 5));
        Y = 12*(D9.Stage+RandomInt(1,3));
        D9.SetupStats(Y, Y, D9.Stage+RandomInt(2,4), D9.Stage+RandomInt(2,3));
        System.out.println(D9.PrintStats());
        System.out.println();

        Drake D10=new Drake();
        D10.SetupDrake("Xevad", "Gold", RandomInt(0, 5));
        Y = 12*(D10.Stage+RandomInt(1,3));
        D10.SetupStats(Y, Y, D10.Stage+RandomInt(2,4), D10.Stage+RandomInt(2,3));
        System.out.println(D10.PrintStats());
        System.out.println();        
        
        System.out.println("Commence Sorting");
        System.out.println();
        int[]Dragons = {1,2,3,4,5,6,7,8,9,10};
        int[]Scores = {D1.Score(),D2.Score(),D3.Score(),D4.Score(),D5.Score(),D6.Score(),D7.Score(),D8.Score(),D9.Score(),D10.Score()};
        //As I bubble sort the Scores array every time I make a swap I will swap the same locations in the Dragons array.
        //This will allow me to keep the Dragons in the same order as their Scores.

        for (int c = 0; c<1;) {//This is adapted from my BubbleSort code.
            c++;//increments the loop
            for (int y=0; y<=(Scores.length-2); y++){//lists locations in Scores
                if(Scores[y] > Scores[y+1]) {//checks for a swap
                    int x = y;
                    c = 0;//resets the loop
                    Scores = Swap(Scores, x);//calls function with Scores and x
                    Dragons = Swap(Dragons, x);//calls function with Scores and x
                }
            }
        }

        System.out.println("Sorting Finished");
        System.out.println();
        int X;
        for (int Loops = 0; Loops < 10; Loops++) {//This should repet ten times.
            X = Dragons[Loops];
            if (X<6) {//1-5
                if (X<3) {//1-2
                    if (X<2) {//1
                        System.out.println(D1.PrintStats());
                        System.out.println();
                    }
                    else {//2
                        System.out.println(D2.PrintStats());
                        System.out.println();
                    }
                }
                else {//3-5
                    if (X<4) {//3
                        System.out.println(D3.PrintStats());
                        System.out.println();
                    }
                    else {//4-5
                        if (X<5) {//4
                        System.out.println(D4.PrintStats());
                        System.out.println();
                        }
                        else {//5
                        System.out.println(D5.PrintStats());
                        System.out.println();
                        }
                    }
                }
            }
            else {//6-10
                if (X<8) {//6-7
                    if (X<7) {//6
                    System.out.println(D6.PrintStats());
                    System.out.println();
                    }
                    else {//7
                    System.out.println(D7.PrintStats());
                    System.out.println();
                    }
                }
                else {//8-10
                    if (X<9) {//8
                    System.out.println(D8.PrintStats());
                    System.out.println();
                    }
                    else {//9-10
                        if (X<10) {//9
                        System.out.println(D9.PrintStats());
                        System.out.println();
                        }
                        else {//10
                        System.out.println(D10.PrintStats());
                        System.out.println();
                        }
                    }
                }
            }
        }
    }
}