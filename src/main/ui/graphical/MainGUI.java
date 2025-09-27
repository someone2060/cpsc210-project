package ui.graphical;

public class MainGUI {
    
    public static void main(String[] args) throws Exception {

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            
            public void run() {
                try {
                    SpecializationFinderFrame specializationFinderFrame = new SpecializationFinderFrame();
        
                    specializationFinderFrame.display();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
