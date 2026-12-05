package com.telusko.quizapp1.Controller;

import com.telusko.quizapp1.Model.QuestionWrapper;
import com.telusko.quizapp1.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String technology, @RequestParam int numQ , @RequestParam String title)
    {
        return quizService.createQuiz(technology,numQ,title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizquestion(@PathVariable Integer id)
    {
        return  quizService.getQuizquestion(id);
    }


}
