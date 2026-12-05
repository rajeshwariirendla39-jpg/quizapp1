package com.telusko.quizapp1.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="quiz_question")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String question;
    private String option_a;
    private String option_b;
    private String option_c;
    private String option_D;
    private String correct_answer;
    private String technology;

}
