package main;

import dao.QuestionDAO;
import dao.ResponseDAO;
import dao.UserDAO;
import entity.Question;
import entity.Response;
import entity.User;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Initialize DAO objects
        QuestionDAO questionDAO = new QuestionDAO();
        ResponseDAO responseDAO = new ResponseDAO();
        UserDAO userDAO = new UserDAO();

        // ========== INSERT (CREATE) ==========

        // Create User
        User user = new User();
        user.setName("Pratik Shinde");
        user.setEmail("pratik.shinde@example.com");
        userDAO.saveUser(user);

        // Create Question
        Question question = new Question();
        question.setText("How satisfied are you with our service?");
        questionDAO.saveQuestion(question);

        // Create Response
        Response response = new Response();
        response.setAnswer("Very satisfied!");
        response.setUser(user);         // Link to user
        response.setQuestion(question); // Link to question
        responseDAO.saveResponse(response);

        // ========== VIEW (READ ALL) ==========

        System.out.println("\n--- All Questions ---");
        List<Question> questions = questionDAO.getAllQuestions();
        for (Question q : questions) {
            System.out.println("Q" + q.getId() + ": " + q.getText());
        }

        System.out.println("\n--- All Responses ---");
        List<Response> responses = responseDAO.getAllResponses();
        for (Response r : responses) {
            System.out.println("R" + r.getId() + ": " + r.getAnswer()
                    + " | User: " + r.getUser().getName()
                    + " | Question: " + r.getQuestion().getText());
        }

        System.out.println("\n--- All Users ---");
        List<User> users = userDAO.getAllUsers();
        for (User u : users) {
            System.out.println("U" + u.getId() + ": " + u.getName() + ", Email: " + u.getEmail());
        }
    }
}
