<a name="readme-top"></a>

# CS 3230 Assignment #5

Goal: use a lambda and get everything ready for Alexa to call your code.

Instructions:

● Do “git checkout -b assignment5” from the branch that has your work for assignment #4.

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-05%2022-03-14.png)

● Write some code:

○ Rewrite the getIntentFromString method in AlexaIntent to find a match by converting the
enum values into a stream, filtering, and finding the first match. The filter call should take
in a lambda that does the string comparison.

○ Change the AlexaIntentHandler to return null if the result of getIntentFromString is null

○ Add the Alexa SDK to your project:

■ Add this to your build.gradle:

configurations {

all*.exclude module: 'spring-boot-starter-logging'

}

■ Add this to the dependencies section of your build.gradle:

implementation 'com.amazon.alexa:alexa-skills-kit:1.8.1'

implementation group: 'org.springframework.boot', name: 'spring-boot-starter-log4j2'

■ Be sure to refresh your gradle project

○ Copy down these two .java files and include them in your project:

https://drive.google.com/file/d/11AS4kpTp8oT2FbbU3n5BWzSohFKD2HsX/view?usp=sharing

https://drive.google.com/file/d/1YYfLNiRzkzv9f2VeQ9PJ-AlJx7bBAzRq/view?usp=sharing

○ Create a class called HandlerSpeechlet that implements SpeechletV2

■ Make sure it is getting referenced by the correct package in AlexaConfig.java

■ hint: SpeechletV2 is in the com.amazon.speech.servlet package

■ Annotate the class with @Component (like in AlexaIntentHandler)

■ Have an AlexaIntentHandler instance variable that gets passed in via a
constructor and annotate the constructor with @Autowired (like in
MainRestController)

■ Your implementations of onSessionStarted and onSessionEnded don’t need to
do anything

■ Your implementation of onLaunch should return what comes back from calling
the getOnLaunchResponse method from AlexaUtils (hint: to get the Session to
pass into that method you can get it off the request envelope by doing
“requestEnvelope.getSession()”)

■ Your implementation of onIntent should return what comes back from calling the
getNormalResponse method from AlexaUtils

● Get the session like you did in onLaunch

● The text you pass in should come from calling the AlexaIntentHandler

● hint: to get the name of the intent to pass into the intent handler you can
do “requestEnvelope.getRequest().getIntent().getName()”

● If the Answer from AlexaIntentHandler is null you should return the result
of getUnrecognizedResponse in AlexaUtils (pass whatever text you want)

○ Changing the MainRestController to no longer have a getAnswerForIntent method but
instead have it be a “health check”. A method that has no args and just returns a string
and have the string be up and running” or something like that. Change the request
mapping to be “/health”.

■ This means you can get rid of the AlexaIntentHandler dependency injection stuff
in here as well as the constructor

■ Once you deploy this to heroku, I recommend saving a bookmark of the
https://<nameofyourapp>.herokuapp.com/health URL because this is a nice and
easy way to “warm up” your Heroku API before using your Alexa skill (since
Heroku will shut down your API after a period of inactivity)

○ To test your changes follow the instructions in this PDF:

https://drive.google.com/file/d/1cxZgkGYy-oyvnJFUUkS9rdE2VwL4oRNP/view?usp=sha
ring

● Double check that the project compiles and everything works

● Stage your changes: git add .

● Commit your changes: git commit -m “write a good commit message here”

● Push your commit: git push -u origin assignment5

● Push your changes to heroku: git push heroku assignment5:main

● Run the generateAssignmentFile gradle task

● Upload the submitToCanvas.asn file to Canvas

Here’s the rubric for how the 30 total points are divvied up:

Points Item

10 The project compiles

5 You used a lambda in the getIntentFromString method in AlexaIntent to
achieve the same functionality as the for-loop way of doing it.

5 You added the AlexaConfig and AlexaUtils .java files and made the changes
to the build.gradle to add the Alexa SDK

5 You have a class called HandlerSpeechlet that implements Speechlet V2
and calls AlexaIntentHandler

5 You have a health check endpoint in MainRestController (instead of what it’s
doing today)




the below HandlerSpeechlet.java has no errors:

package com.weber.cs3230.alexa;

import com.amazon.speech.json.SpeechletRequestEnvelope;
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
    public void onSessionStarted(SpeechletRequestEnvelope<SessionStartedRequest> speechletRequestEnvelope) {

    }

    @Override
    public SpeechletResponse onLaunch(SpeechletRequestEnvelope<LaunchRequest> speechletRequestEnvelope) {
        return null;
    }

    @Override
    public SpeechletResponse onIntent(SpeechletRequestEnvelope<IntentRequest> speechletRequestEnvelope) {
        return null;
    }

    @Override
    public void onSessionEnded(SpeechletRequestEnvelope<SessionEndedRequest> speechletRequestEnvelope) {

    }
}



--------------------------------------------------------------------------------------------------------------------------
== We're Using GitHub Under Protest ==

This project is currently hosted on GitHub.  This is not ideal; GitHub is a
proprietary, trade-secret system that is not Free and Open Souce Software
(FOSS).  We are deeply concerned about using a proprietary system like GitHub
to develop our FOSS project. I have a [website](https://bellKevin.me) where the
project contributors are actively discussing how we can move away from GitHub
in the long term.  We urge you to read about the [Give up GitHub](https://GiveUpGitHub.org) campaign 
from [the Software Freedom Conservancy](https://sfconservancy.org) to understand some of the reasons why GitHub is not 
a good place to host FOSS projects.

If you are a contributor who personally has already quit using GitHub, please
email me at **bellKevin@pm.me** for how to send us contributions without
using GitHub directly.

Any use of this project's code by GitHub Copilot, past or present, is done
without our permission.  We do not consent to GitHub's use of this project's
code in Copilot.

![Logo of the GiveUpGitHub campaign](https://sfconservancy.org/img/GiveUpGitHub.png)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
