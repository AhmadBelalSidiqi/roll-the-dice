package com.pluralsight;

public class Dice {
        public static void main(String[] args) {
            int roll1;
            int roll2;
            int twoCounter =0;
            int fourCounter =0;
            int sixCounter =0;
            int sevenCounter =0;
            int sumOfRolls;

            for (int i = 0; i < 100; i++) {
                roll1 = roll();
                roll2 = roll();
                sumOfRolls= roll1 +roll2;
                System.out.println("Roll "+i+" :"+ roll1 + " - " +roll2+ " Sum:" +sumOfRolls);
                if (sumOfRolls== 2){
                    twoCounter++;
                }if (sumOfRolls== 4){
                    fourCounter++;
                }if (sumOfRolls== 6){
                    sixCounter++;
                }if (sumOfRolls== 7){
                    sevenCounter++;
                }

            }
            System.out.println("Counter Two: " +twoCounter+ " Counter Four :" + fourCounter);
            System.out.println("Counter Six: "+sixCounter+" Counter Seven :"+sevenCounter);

        }
        public static int roll(){
            return (int)(Math.random()*7+1);
        }
}
