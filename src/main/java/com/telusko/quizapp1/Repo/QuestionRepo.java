package com.telusko.quizapp1.Repo;


import com.telusko.quizapp1.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo  extends JpaRepository<Question,Integer> {

    List<Question> findBytechnology (String technology);

    @Query(value = "SELECT * FROM quiz_question q WHERE q.technology=:technology ORDER BY  RAND() LIMIT :numQ",nativeQuery = true)
    List<Question> findRandomQuestionBytechnology(String technology, int numQ);
}
