package com.pluralsight;

public class Main {
    public static void main(String[] args) {


        //Split the main string into two parts - names and scores - using the pipe "|" as the delimiter.
        String namesAndScores = "Slytherin:Gryffindor|24:59\"";
        System.out.println(namesAndScores);

        String [] namesAndScoresParts = namesAndScores.split("\\|") ;

        String nameCode= namesAndScoresParts[0];
        String scoresCode = namesAndScoresParts[1];
        System.out.println(nameCode);
        System.out.println(scoresCode);

        String[] names = nameCode.split("\\:");
        String name1 = names[0];
        String name2 = names [1];

        // Split the score part into individual score strings.
        String [] scores = scoresCode.split("\\:");

       //Convert the score strings into integers so they can be compared numerically.
        int score1 = Integer.parseInt(scores[0]);
        int score2 =Integer.parseInt(scores[1]);

        // Compare the scores and print the result.
        if(score1 == score2){
            System.out.println("It's a tie!");
        }
        else if(score1 > score2){
            System.out.println(name1 + " wins!");
        }
        else{
            System.out.println(name2 + " wins!");
        }

        }
    }