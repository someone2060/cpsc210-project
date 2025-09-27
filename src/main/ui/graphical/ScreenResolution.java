package ui.graphical;

public class ScreenResolution {
    private static ScreenResolution singleton;
    private static int width;
    private static int height;

    private ScreenResolution() {
        width = 900;
        height = 600;
    }

    public static ScreenResolution getInstance() {
        if (singleton == null) {
            singleton = new ScreenResolution();
        }
        return singleton;
    }

    public static int getWidth() {
        return width;
    }

    public static int getHeight() {
        return height;
    }
}
