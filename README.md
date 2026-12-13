# Voice-to-Text Assistant for Visually Impaired Users

An offline speech-to-text application developed using Java and Vosk that converts spoken words into written text and automatically types the recognized text into Windows Notepad.

The project aims to make basic computer text entry more accessible to visually impaired users by allowing them to dictate instead of manually typing.

## Project Overview

Typing on a computer can be challenging for visually impaired individuals, especially when using applications that require text input.

This project addresses that challenge through a voice-based text entry system. It listens to the user's speech through a microphone, processes the audio using the Vosk Speech Recognition Engine, converts the speech into text, and automatically enters the recognized text into Notepad.

An important feature of this application is that speech recognition works offline, without requiring an internet connection.

## Features

- **Offline Speech Recognition:** Uses Vosk to recognize speech without an internet connection.
- **Real-Time Audio Input:** Captures voice through the system microphone.
- **Speech-to-Text Conversion:** Converts spoken sentences into readable text.
- **Automatic Text Entry:** Uses Java Robot and clipboard functionality to enter recognized text into Notepad.
- **Windows Integration:** Automatically launches Notepad when the application starts.
- **Lightweight Implementation:** Developed using Java and freely available libraries.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Vosk API | Offline speech recognition |
| Java Sound API | Microphone and audio input |
| Java AWT Robot | Keyboard automation |
| Java Clipboard API | Transferring recognized text into Notepad |
| JSON (org.json) | Parsing speech recognition results |
| JNA | Native library integration required by Vosk |

## How It Works

The application follows this workflow:

1. **Application Initialization:** The Java application starts and automatically opens Windows Notepad.
2. **Model Loading:** The Vosk English speech recognition model is loaded into the application.
3. **Audio Capture:** Java Sound API captures audio from the microphone.
4. **Speech Recognition:** Audio data is continuously processed by Vosk.
5. **Text Extraction:** Vosk generates a JSON response containing the recognized text.
6. **Text Processing:** The application extracts the recognized text using the JSON library.
7. **Automatic Typing:** Java Clipboard and Robot APIs paste the recognized text into Notepad.

### System Architecture

Microphone  
↓  
Java Sound API  
↓  
Vosk Speech Recognition Engine  
↓  
Speech-to-Text Conversion  
↓  
JSON Text Extraction  
↓  
Java Clipboard and Robot API  
↓  
Windows Notepad

## Project Structure

```text
VoiceAssistant/
│
├── src/
│   └── main/
│       └── TestVosk.java
│
├── lib/
│   ├── vosk.jar
│   ├── jna-5.18.1.jar
│   └── json-20251224.jar
│
├── models/
│   └── vosk-model-small-en-us-0.15/
│       ├── am/
│       ├── conf/
│       ├── graph/
│       └── ...
│
└── README.md
```

*Note: Actual JAR filenames may differ depending on the downloaded versions. The Vosk model should be downloaded and extracted separately.*

## Prerequisites

Before running the application, ensure you have:

- Java Development Kit (JDK).
- Eclipse IDE or another Java IDE.
- A working microphone.
- Windows operating system with Notepad.
- Vosk Java API.
- Vosk English language model.
- JSON library (org.json).

## Installation and Setup

### Step 1: Clone the Repository

Open a terminal and execute:

```bash
git clone https://github.com/YOUR-USERNAME/VoiceAssistant.git
```

Navigate into the project directory:

```bash
cd VoiceAssistant
```

### Step 2: Download the Vosk Model

Download the small English model from the official Vosk model repository:

https://alphacephei.com/vosk/models

Download:

`vosk-model-small-en-us-0.15`

Extract the downloaded ZIP file.

Create a folder named `models` inside your project and place the extracted model folder inside it.

The resulting structure should be:

```text
VoiceAssistant/
    models/
        vosk-model-small-en-us-0.15/
```

Make sure the model directory contains the actual model files and folders.

### Step 3: Add Required Libraries

Download and add the following libraries to your project:

**1. Vosk Java API**

https://github.com/alphacep/vosk-api

**2. JNA**

https://github.com/java-native-access/jna

**3. JSON Library (org.json)**

https://mvnrepository.com/artifact/org.json/json

Download the main `.jar` file, not the sources or javadoc file.

For example:

`json-20251224.jar`

Place the downloaded JAR files inside the `lib` folder.

### Step 4: Configure Eclipse

1. Open Eclipse IDE.
2. Import the project into your workspace.
3. Right-click the project.
4. Select **Build Path → Configure Build Path**.
5. Open the **Libraries** tab.
6. Select **Add JARs** or **Add External JARs**.
7. Add the Vosk, JNA, and JSON JAR files.
8. Click Apply and Close.

### Step 5: Configure the Model Path

In `TestVosk.java`, locate the model initialization statement:

```java
Model model = new Model("models/vosk-model-small-en-us-0.15");
```

Ensure that the path matches the actual location of your extracted Vosk model.

If necessary, use an absolute path:

```java
Model model = new Model(
    "C:/Users/YourUsername/eclipse-workspace/VoiceAssistant/models/vosk-model-small-en-us-0.15"
);
```

### Step 6: Run the Application

1. Connect a working microphone.
2. Open `TestVosk.java` in Eclipse.
3. Right-click the file.
4. Select **Run As → Java Application**.
5. Notepad will open automatically.
6. Start speaking into the microphone.
7. The recognized text will automatically appear in Notepad.

## Sample Output

**Voice Input:**

"Nice to meet you."

**Vosk Recognition Output:**

```json
{
    "text": "nice to meet you"
}
```

**Notepad Output:**

```text
nice to meet you
```

## Role of AI in Development

AI tools, particularly ChatGPT, were used as development assistance throughout this project.

The primary objective was to understand and implement the integration of speech recognition with Java-based desktop automation.

AI assistance was used for:

1. **Understanding Vosk Integration:** Helped understand how to initialize the Vosk model, configure the microphone, and process audio data.
2. **Code Development:** Assisted in developing and improving Java code for speech recognition and automatic text entry.
3. **Debugging:** Helped identify and resolve issues related to invalid keyboard key codes, JSON parsing, library dependencies, and Vosk model paths.
4. **Library Configuration:** Assisted with understanding how to download and integrate external JAR dependencies into Eclipse.
5. **Documentation:** Assisted in preparing the project documentation and GitHub README.

AI was used as a development and learning assistant. The implementation, integration, testing, and project execution were carried out by the developer.

## Current Limitations

- Currently designed for Windows systems because of its Notepad integration.
- Recognition accuracy depends on microphone quality, pronunciation, and background noise.
- Currently supports English speech recognition using the selected Vosk model.
- Recognized text is entered into the active text editor through keyboard automation.
- Advanced voice commands and complete hands-free application control are not yet implemented.

## Future Enhancements

The project can be extended with the following features:

- Voice commands such as "New Line", "Delete", and "Save File".
- Text-to-Speech feedback to help visually impaired users interact with the application.
- Voice-based control for opening and closing applications.
- Support for multiple languages.
- Improved speech recognition and noise handling.
- A complete voice-controlled desktop assistant.
- Start and stop listening through voice commands.

## Learning Outcomes

Through this project, the following concepts were explored:

- Offline Automatic Speech Recognition (ASR).
- Integration of external Java libraries.
- Audio processing using Java Sound API.
- JSON parsing in Java.
- Desktop automation using Java AWT Robot.
- Clipboard operations.
- Multithreading and continuous audio processing concepts.
- Debugging and integrating third-party APIs.

## Author
Arnav Patil

Java | Speech Recognition | Accessibility | Desktop Automation

---

If you find this project interesting, feel free to explore the repository!