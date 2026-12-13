import org.vosk.Model;

public class TestVosk {
    public static void main(String[] args) throws Exception {
    	Model model = new Model("C:\\vosk-model\\vosk-model-small-en-us-0.15");
        System.out.println("Vosk Installed Successfully!");
    }
}