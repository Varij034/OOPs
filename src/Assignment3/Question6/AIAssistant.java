package Assignment3.Question6;
public class AIAssistant implements Speaker ,Translator {
    @Override
    public void speak(String speak) {
        System.out.println("AI-powered Virtual Assistant Speaking : " + speak);
    }
    public void translate(String text , String language){
        System.out.println("Translating \" "+ text + " \" to " + language);
    }
}
