package tarea;

import java.util.Random;

public class MathChallenge {
    private int num1;
    private int num2;
    private int answer;

    public MathChallenge() {
        Random rand = new Random();
        this.num1 = rand.nextInt(50) + 1;
        this.num2 = rand.nextInt(50) + 1;
        this.answer = num1 + num2;
    }

    public String getChallengePrompt() {
        return "¿Cuánto es " + num1 + " + " + num2 + "?";
    }

    public boolean checkAnswer(int input) {
        return input == this.answer;
    }
}