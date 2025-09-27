package ui.console;

public class MainConsole {
    private static SpecializationFinderConsole specializationFinderConsole;
    
    public static void main(String[] args) throws Exception {
        specializationFinderConsole = new SpecializationFinderConsole();
        
        specializationFinderConsole.run();
    }
}
