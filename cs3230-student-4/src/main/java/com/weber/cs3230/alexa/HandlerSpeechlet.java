package com.weber.cs3230.alexa;

import com.amazon.speech.json.SpeechletRequestEnvelope;
import com.amazon.speech.speechlet.*;
import com.amazon.speech.slu.Intent;
import com.weber.cs3230.AlexaIntentHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HandlerSpeechlet implements SpeechletV2 {
    private final AlexaIntentHandler alexaIntentHandler;

    @Autowired
    public HandlerSpeechlet(AlexaIntentHandler alexaIntentHandler) {
        this.alexaIntentHandler = alexaIntentHandler;
    }

    @Override
    public void onSessionStarted(SpeechletRequestEnvelope<SessionStartedRequest> requestEnvelope) {
        // No implementation needed
    }

    @Override
    public SpeechletResponse onLaunch(SpeechletRequestEnvelope<LaunchRequest> requestEnvelope) {
        Session session = requestEnvelope.getSession();
        AlexaUtils alexaUtils = new AlexaUtils("Reprompt Text");
        return alexaUtils.getOnLaunchResponse(session, "Title", "Text");
    }

    @Override
    public SpeechletResponse onIntent(SpeechletRequestEnvelope<IntentRequest> requestEnvelope) {
        Session session = requestEnvelope.getSession();
        Intent intent = requestEnvelope.getRequest().getIntent();
        String intentName = intent.getName();

        String response = alexaIntentHandler.handleIntent(intentName);
        AlexaUtils alexaUtils = new AlexaUtils("Could you please repeat that?");

        if (response == null) {
            return alexaUtils.getUnrecognizedResponse(session, "Unrecognized Intent", "Sorry, I didn't understand that.");
        } else {
            return alexaUtils.getNormalResponse(session, "Intent Response", response);
        }
    }

    @Override
    public void onSessionEnded(SpeechletRequestEnvelope<SessionEndedRequest> requestEnvelope) {
        // No implementation needed
    }
}
