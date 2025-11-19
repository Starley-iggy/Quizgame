package com.example.quizgame;

import java.util.Scanner;

class QuizGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] vragen = {
                "Hoeveel botten heeft het menselijk lichaam?",
                "Wat is de hoofdstad van Rwanda?",
                "Wat is Grootste stad in Azië?",
                "Wat is de hoofdstad van Nigeria",
                "In welke stad kan je de Erasmusbrug zien",
                "Welk team wordt ook wel de Super Eagles genoemd",
                "Wat is de rijkste bedrijf in de wereld",
                "Wat is het enige voedingsmiddel dat nooit bederft?",
                "Welke uitvinding kwam eerder: het potlood of het luciferdoosje?",
                "Wat is de grootste vogel die niet kan vliegen"


        };

        String[] antwoorden = {
                "206",
                "kigali",
                "chongqing| chong qing",
                "abuja",
                "rotterdam|roffa",
                "nigeria|nigeriaans voetbalteam|naija", // hier beide correcte antwoorden
                "nvidia",
                "honing",
                "het potlood| potlood",
                "struisvogel"
        };

        int score = 0;

        for (int i = 0; i < vragen.length; i++) {
            System.out.println(vragen[i]);
            String input = scanner.nextLine().toLowerCase().trim();

            boolean correct = false;
            String[] mogelijkeAntwoorden = antwoorden[i].split("\\|"); // splits bij '|'
            for (String a : mogelijkeAntwoorden) {
                if (input.contains(a.trim())) {
                    correct = true;
                    break;
                }
            }

            if (correct) {
                System.out.println("Goed!");
                score++;
            } else {
                System.out.println("Fout! Het juiste antwoord is: " + antwoorden[i].replace("|", " of "));
            }

            System.out.println();
        }

        System.out.println("Je eindscore is: " + score + "/" + vragen.length);
        // Bereken percentage
        double percentage = ((double) score / vragen.length) * 100;
        System.out.println("Dat is " + String.format("%.2f", percentage) + "%");
        // Feedback op basis van percentage
        if (percentage == 100) {
            System.out.println("Uitstekend!");
        } else  if ( percentage >= 80) {
            System.out.println("Goed gedaan!");
        } else  if ( percentage >= 60) {
            System.out.println("meh");
        }    else {
                System.out.println("Je bent een noob!");

        }
System.out.println("Bedankt voor het spelen, stay tuned voor meer van mijn projecten");
        scanner.close();
    }
}
