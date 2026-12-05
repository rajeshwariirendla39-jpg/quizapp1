package com.telusko.quizapp1.Controller;

import com.telusko.quizapp1.Model.Question;
import com.telusko.quizapp1.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;


    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {

        return questionService.getAllQuestions();
    }


    @GetMapping("technology/{technology}")
    public ResponseEntity<List<Question>> getByTechnology(@PathVariable String technology) {

        return questionService.getByTechnology(technology);

    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {

        return questionService.addQuestion(question);

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable int id)
    {
        questionService.deleteQuestion(id);
        return new ResponseEntity<>("Delete the record succesfully", HttpStatus.OK);
    }

}