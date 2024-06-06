package com.weber.cs3230;

import org.springframework.stereotype.Service;

@Service
public class AlexaIntentHandler {

    public String handleIntent(String intentName) {
        AlexaIntent intent = AlexaIntent.fromString(intentName);
        if (intent == null) {
            return null;
        }
        return intent.getAnswerGenerator().generateAnswer();
    }
}
