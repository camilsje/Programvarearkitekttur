package com.badlogic.guesswho.model.questionModels;

import java.util.ArrayList;
import java.util.List;


/**
 * Manager for questions.
 */
public class QuestionsManager {
    private final List<QuestionsModel> questions = new ArrayList<>();

    /**
     * Set all questions
     * @param newQuestions new questions
     */
    public void setQuestions(List<QuestionsModel> newQuestions) {
        questions.clear();
        questions.addAll(newQuestions);
    }

    /**
     * Get all questions
     * @return all questions
     */
    public List<QuestionsModel> getAll() {
        return new ArrayList<>(questions);
    }

    /**
     * Find a question by text
     * @param questionText question text
     * @return question
     */
    public QuestionsModel findByText(String questionText) {
        for (QuestionsModel q : questions) {
            if (q.getQuestion().equals(questionText)) {
                return q;
            }
        }
        return null;
    }

    /**
     * Remove a question after a question has been answered
     * @param question question
     */
    public void remove(QuestionsModel question) {
        questions.remove(question);
    }
}

