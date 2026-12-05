package com.telusko.quizapp1.Service;

import com.telusko.quizapp1.Model.Question;
import com.telusko.quizapp1.Repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService
{
    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions()
    {
        try{
            return new ResponseEntity<>(questionRepo.findAll(),HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);


//        List<Question> list = questionRepo.findAll();
//        System.out.println(list);
//        return list;
    }


    public ResponseEntity<List<Question>> getByTechnology(String technology)
    {
        try {
            return new ResponseEntity<>(questionRepo.findBytechnology(technology), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }



    public ResponseEntity<String> addQuestion(Question question) {

         questionRepo.save(question);
         return new ResponseEntity<>("question added succesfully",HttpStatus.CREATED);
    }

    public void deleteQuestion(int id) {

        questionRepo.deleteById(id);

    }
}
