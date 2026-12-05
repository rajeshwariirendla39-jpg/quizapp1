package com.telusko.quizapp1.Service;

import com.telusko.quizapp1.Model.Question;
import com.telusko.quizapp1.Model.QuestionWrapper;
import com.telusko.quizapp1.Model.Quiz;
import com.telusko.quizapp1.Repo.QuestionRepo;
import com.telusko.quizapp1.Repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;
    @Autowired
    QuestionRepo questionRepo;


    public ResponseEntity<String> createQuiz(String technology, int numQ, String title) {

        List<Question> questions = questionRepo.findRandomQuestionBytechnology(technology, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizRepo.save(quiz);
        return new ResponseEntity<>("Success", HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizquestion(Integer id) {
        Optional<Quiz> quiz= quizRepo.findById(id);
        List<Question> questionFromB = quiz.get().getQuestions();
        List<QuestionWrapper> questionForUser = new ArrayList<>();

          for(Question q : questionFromB) {
              QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestion(), q.getOption_a(), q.getOption_b(), q.getOption_c(), q.getOption_D());

              questionForUser.add(qw);
          }
        return new ResponseEntity<>(questionForUser,HttpStatus.OK);

    }
}
