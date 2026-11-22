public class Main {

    public static void main(String[] args) {

        VocabFunctions vocabFunctions = new VocabFunctions();
        vocabFunctions.loadFromFile();

        while (true) {
            IO.println("Academic Vocabulary Organizer");
            IO.println("------------------------------");
            IO.println("1) Add an new vocabulary");
            IO.println("2) Search an existing vocabulary");
            IO.println("3) View all vocabulary");
            IO.println("4) Review vocabulary by course");
            IO.println("5) Delete an existing vocabulary");
            IO.println("6) Exit");
            IO.println("------------------------------");
            String choice = IO.readln("Enter your choice:\n");

            /* This block of code uses the switch statements instead of if-else if-else statements because
             * I think switch statements are much more efficient and quicker here. If-else if-else requires
             * more lines of code and more repetitive code (e.g. choice.equals("#") for six times).
             */
            switch (choice) {
                case "1" -> vocabFunctions.addVocabulary();
                case "2" -> vocabFunctions.searchVocabulary();
                case "3" -> vocabFunctions.viewVocabulary();
                case "4" -> vocabFunctions.reviewVocabularyByCourse();
                case "5" -> vocabFunctions.deleteVocabulary();
                case "6" -> {
                    IO.println("Exit");
                    return;
                }
                default -> IO.println("Invalid choice. Please try again.\n");
            }
        }
    }
}
