package com.telusko.quizapp1.Repo;

import com.telusko.quizapp1.Model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepo extends JpaRepository<Quiz,Integer> {
}
