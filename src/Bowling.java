public class Bowling {

    public static int computeScore(int[] arr){
        int score = 0;





        
        return score;
    }

    public static void main(String[] args) throws Exception {
        int[] pins1 = {10, 7, 2, 9, 1, 10, 10, 6, 3, 8, 2, 10, 7, 0, 10, 10, 9};
        int[] pins2 = {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10};
        int[] pins3 = {9, 1, 10, 6, 2, 10, 10, 8, 2, 9, 1, 10, 9, 0, 9, 1, 8};
        int[] pins4 = {10, 9, 1, 8, 0, 7, 3, 10, 10, 10, 9, 1, 8, 2, 10, 10, 8};
        int[] pins5 = {10, 10, 10, 10, 10, 10, 10, 10, 10, 9, 1, 10};
        int[] pins6 = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

        System.out.println("Game 1 score: " + computeScore(pins1));
        System.out.println("Game 2 score: " + computeScore(pins2));
        System.out.println("Game 3 score: " + computeScore(pins3));
        System.out.println("Game 4 score: " + computeScore(pins4));
        System.out.println("Game 5 score: " + computeScore(pins5));
        System.out.println("Game 6 score: " + computeScore(pins6));
    }
}
