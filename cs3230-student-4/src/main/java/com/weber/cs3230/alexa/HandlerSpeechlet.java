package com.weber.cs3230.alexa;

import com.amazon.speech.speechlet.*;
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
    public void onSessionStarted(SessionStartedRequest request, Session session) throws SpeechletException {
        // No implementation needed
    }

    @Override
    public SpeechletResponse onLaunch(LaunchRequest request, Session session) throws SpeechletException {
        // Get the session from the request envelope
        Session sessionFromEnvelope = requestEnvelope.getSession();

        AlexaUtils alexaUtils = new AlexaUtils("Reprompt Text");
        return alexaUtils.getOnLaunchResponse(sessionFromEnvelope, "Title", "Text");
    }

    @Override
    public SpeechletResponse onIntent(IntentRequest request, Session session) throws SpeechletException {
        String intentName = request.getIntent().getName();
        String response = alexaIntentHandler.handleIntent(intentName);

        AlexaUtils alexaUtils = new AlexaUtils("Could you please repeat that?");
        if (response == null) {
            return alexaUtils.getUnrecognizedResponse(session, "Unrecognized Intent", "Sorry, I didn't understand that.");
        } else {
            return alexaUtils.getNormalResponse(session, "Intent Response", response);
        }
    }

    @Override
    public void onSessionEnded(SpeechletRequestEnvelope<SessionEndedRequest> requestEnvelope) throws SpeechletException {
        // No implementation needed
    }
}