package com.cheatsheet.quiz.feature.learning;

public record Skill(String id, String name, String slug, int version, String prerequisite, String goal,
                    Challenge immediate, Challenge delayed) {}
