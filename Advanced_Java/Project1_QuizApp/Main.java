public class Main{
    public static void main(String[] args) {
       System.out.println("Welcome to the Quiz App!");

        QuestionService service=new QuestionService();
         service.displayQuestions();
         service.displayResults();

    }


}