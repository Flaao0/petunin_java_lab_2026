import config.ApplicationConfig;

public class Main {
    public static void main(String[] args) {
        try (ApplicationConfig applicationConfig = new ApplicationConfig()) {
            applicationConfig.build().run();
        }
    }
}
