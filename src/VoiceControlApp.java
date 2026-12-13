import org.vosk.Model;
import org.vosk.Recognizer;

import javax.sound.sampled.*;

public class VoiceControlApp {

    public static void main(String[] args) throws Exception {

        Model model = new Model("C:\\vosk-model\\vosk-model-small-en-us-0.15");
        Recognizer recognizer = new Recognizer(model, 16000);

        AudioFormat format = new AudioFormat(16000.0f, 16, 1, true, false);
        DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
        TargetDataLine microphone = (TargetDataLine) AudioSystem.getLine(info);

        microphone.open(format);
        microphone.start();

        System.out.println("Voice Control Started...");
        System.out.println("Say: open google chrome");
        System.out.println("Say: close google chrome");

        byte[] buffer = new byte[4096];

        while (true) {

            int bytesRead = microphone.read(buffer, 0, buffer.length);

            if (recognizer.acceptWaveForm(buffer, bytesRead)) {

                String result = recognizer.getResult().toLowerCase();
                System.out.println(result);

                if (result.contains("open google chrome")) {

                    new ProcessBuilder("cmd", "/c", "start chrome").start();
                    System.out.println("Opening Chrome...");

                } else if (result.contains("close google chrome")) {

                    new ProcessBuilder("cmd", "/c", "taskkill /IM chrome.exe /F").start();
                    System.out.println("Closing Chrome...");

                }
            }
        }
    }
}