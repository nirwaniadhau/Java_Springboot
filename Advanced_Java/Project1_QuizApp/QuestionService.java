import java.util.Scanner;
public class QuestionService {
    Question[] questions=new Question[5];

    public QuestionService(){
        questions[0]=new Question(1,"What is the capital of France?","Berlin","Madrid","Paris","Rome","Paris");
        questions[1]=new Question(2,"Which planet is known as the Red Planet?","Earth","Mars","Jupiter","Saturn","Mars");
        questions[2]=new Question(3,"Who wrote 'To Kill a Mockingbird'?","Harper Lee","Mark Twain","Ernest Hemingway","F. Scott Fitzgerald","Harper Lee");
        questions[3]=new Question(4,"What is the largest ocean on Earth?","Atlantic Ocean","Indian Ocean","Arctic Ocean","Pacific Ocean","Pacific Ocean");
        questions[4]=new Question(5,"What is the chemical symbol for gold?","Au","Ag","Fe","Pb","Au");
    }

    String selection[] =new String[5];
    
    public void displayQuestions(){
        for(Question q:questions){

            System.out.println(q.getId());
            System.out.println(q.getQuestion());
            System.out.println("1. "+q.getOpt1());
            System.out.println("2. "+q.getOpt2());
            System.out.println("3. "+q.getOpt3());
            System.out.println("4. "+q.getOpt4());

            Scanner sc= new Scanner(System.in);
            selection[q.getId()-1]=sc.nextLine();

        }

        System.out.println("Your selections are: ");
        for(String s: selection){
            System.out.println(s);
        }
        
       
    }

    public void displayResults(){
        int score=0;

        for(int i=0;i<questions.length;i++){

            Question que=questions[i];

            String answer=que.getAnswer();
            String userSelection=selection[i];

            if(answer.equals(userSelection)){
                score+=1;
            }


        }

        System.out.println("Your total score is: "+score);
    }

}
