<a name="readme-top"></a>

# CS 3230 Assignment #5

Heroku.com login email address: kevinBell4@mail.weber.edu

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

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2021-16-37.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2020-56-40.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2020-56-28.png)

○ To test your changes follow the instructions in this PDF:

https://drive.google.com/file/d/1cxZgkGYy-oyvnJFUUkS9rdE2VwL4oRNP/view?usp=sha

Alexa Local Testing Instructions:

How to simulate Alexa calls to your locally running service

Testing Alexa skill APIs in a local dev environment can be a pain because one of the
requirements that Amazon has for the API is that it can only accept skill-related calls from
Amazon. To make calls from your local machine (which is of course not Amazon) you need to
disable this check.

*Important: don’t do any of this in your Heroku app. You want the Heroku app to only allow calls
from Amazon to guarantee it is secure. These steps are only for your local dev environment.

● In IntelliJ edit the run configuration of your AlexaServiceApplication and in the “VM
Options” field paste this in:

-Dcom.amazon.speech.speechlet.servlet.disableRequestSignatureCheck=true

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2019-47-01.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2019-47-28.png)

● If your service is already running from IntelliJ, restart it.

● In something like Postman or curl you just need to make a POST to

http://localhost:8080/alexa with this JSON request body:

{

"version":"1.0",

"session":{

"new":false,

"sessionId":"test",

"application":{

"applicationId":"test"

},

"attributes":{

"conversation":"true"

}

},

"request":{

"type":"IntentRequest",

"requestId":"123212321",

"locale":"en-US",

"timestamp":"2022-06-10T05:18:13Z",

"intent":{

"name":"intentNameFromYourEnum",

"confirmationStatus":"NONE"

}

}

}

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2020-01-47.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2020-01-14.png)

The only part of that request body that needs to change is the “intentNameFromYourEnum”.

Change that to test the different possible intents.

That’s it! It should work now and you can debug it also.

Here’s a step-by-step guide on how to make a POST request using curl on Ubuntu:

1. Open Terminal: You can do this by pressing Ctrl + Alt + T on your keyboard.

2. Prepare the JSON Request Body: You need to create a JSON file with the request body. You can use a text editor like nano to do this. In your terminal, type nano request.json and press Enter. This will open a new file in nano.
   
3. Enter the JSON: Now, you need to enter the following JSON into the nano editor:

{

  "version":"1.0",
  
  "session":{
  
    "new":false,
    
    "sessionId":"test",
    
    "application":{
    
      "applicationId":"test"
      
    },
    
    "attributes":{
    
      "conversation":"true"
      
    }
    
  },
  
  "request":{
  
    "type":"IntentRequest",
    
    "requestId":"123212321",
    
    "locale":"en-US",
    
    "timestamp":"2022-06-10T05:18:13Z",
    
    "intent":{
    
      "name":"HowAreYou",
      
      "confirmationStatus":"NONE"
      
    }
    
  }
  
}

Remember to replace "HOW_ARE_YOU" with the name of the intent you want to test. The intent names are defined in your AlexaIntent enum. For example, if you want to test the “TellMeAJoke” intent, you would replace "HOW_ARE_YOU" with "TellMeAJoke".

4. Save and Close the File: Once you’ve entered the JSON, you can save and close the file by pressing Ctrl + X, then Y, then Enter.

5. Make the POST Request: Now, you can make the POST request. In your terminal, type the following command and press Enter:

curl -X POST -H "Content-Type: application/json" -d @request.json http://localhost:8080/alexa

This command sends a POST request to http://localhost:8080/alexa with the JSON you saved in request.json as the request body.

bell@bell-desktop:~$ curl -X POST -H "Content-Type: application/json" -d @request.json http://localhost:8080/alexa
{"version":"1.0","response":{"shouldEndSession":true,"outputSpeech":{"type":"PlainText","text":"I'm just a program, so I don't have feelings."},"card":{"type":"Standard","title":"Intent Response","text":"I'm just a program, so I don't have feelings."}},"userAgent":"ask-java/1.8.1 Java/17.0.11"}

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2020-33-08.png)

● Double check that the project compiles and everything works

● Stage your changes: git add .

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2021-13-17.png)

● Commit your changes: git commit -m “write a good commit message here”

● Push your commit: git push -u origin assignment5

● Push your changes to heroku: git push heroku assignment5:main

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2021-13-41.png)

● Run the generateAssignmentFile gradle task

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2021-14-43.png)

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
