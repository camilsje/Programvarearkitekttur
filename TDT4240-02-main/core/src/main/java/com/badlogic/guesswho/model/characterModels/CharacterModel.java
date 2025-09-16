package com.badlogic.guesswho.model.characterModels;

import com.badlogic.guesswho.model.questionModels.QuestionsModel;

public class CharacterModel {

    private String imagePath;
    private String age;
    private String beard;
    private String eyes;
    private String gender;
    private String glasses;
    private String hair;
    private String mustache;
    private String name;
    private String shirtColor;
    private String skinColor;

    public CharacterModel() {
    }
    public CharacterModel(String name) {
        this.name = name;
    }
    public CharacterModel(String name, String imagePath) {
        this.name = name;
        this.imagePath = imagePath;
    }


    /**
     * Check if the question matches the character
     * @param question The question to check
     * @return True if the question matches the character, false otherwise
     */
    public boolean questionMatch(QuestionsModel question) {
        String field = question.getField();
        String value = question.getValue();
        String actual = null;


        switch (field) {
            case "name":
                actual = name;
                break;

            case "gender":
                actual = gender;
                break;

            case "hair":
                actual = hair;
                break;

            case "eyes":
                actual = eyes;
                break;
            case "glasses":
                actual = glasses;
                break;
            case "beard":
                actual = beard;
                break;
            case "mustache":
                actual = mustache;
                break;
            case "shirtColor":
                actual = shirtColor;
                break;
            case "skinColor":
                actual = skinColor;
                break;
            case "age":
                actual = age;
                break;

        }

        return value.equalsIgnoreCase(actual);
    }

    /**
     * Getter and setters to be used in later settings if needed
     * Now only getImagePath, getName and setName is used
     */
    public String getImagePath() {
        return imagePath;
    }


    public String getAge() {
        return this.age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getBeard() {
        return this.beard;
    }

    public void setBeard(String beard) {
        this.beard = beard;
    }

    public String getEyes() {
        return this.eyes;
    }

    public void setEyes(String eyes) {
        this.eyes = eyes;
    }

    public String getGender() {
        return this.gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGlasses() {
        return this.glasses;
    }

    public void setGlasses(String glasses) {
        this.glasses = glasses;
    }

    public String getHair() {
        return this.hair;
    }

    public void setHair(String hair) {
        this.hair = hair;
    }

    public String getMustache() {
        return this.mustache;
    }

    public void setMustache(String mustache) {
        this.mustache = mustache;
    }

    public String getName() {
        return this.name;
    }



    public void setName(String name) {
        this.name = name;
    }

    public String getShirtColor() {
        return this.shirtColor;
    }

    public void setShirtColor(String shirtColor) {
        this.shirtColor = shirtColor;
    }

    public String getSkinColor() {
        return this.skinColor;
    }

    public void setSkinColor(String skinColor) {
        this.skinColor = skinColor;
    }


}
