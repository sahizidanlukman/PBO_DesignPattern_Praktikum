import java.util.ArrayList;
import java.util.List;

class ActivityLogger {
    private static ActivityLogger instance;
    private List<String> logs = new ArrayList<>();

    private ActivityLogger() { }                  // constructor private

    public static ActivityLogger getInstance() {
        if (instance == null) {
            instance = new ActivityLogger();
        }
        return instance;
    }

    public void log(String module, String message) {
        logs.add("[" + module + "] " + message);
        System.out.println("Log dicatat: [" + module + "] " + message);
    }

    public int totalLogs() {
        return logs.size();
    }
}

public class Main {
    public static void main(String[] args) {
        ActivityLogger a = ActivityLogger.getInstance();
        ActivityLogger b = ActivityLogger.getInstance();

        a.log("LoginModule", "User berhasil login");
        b.log("OrderModule", "Pesanan dibuat");

        System.out.println("Objek a sama dengan b? " + (a == b));
        System.out.println("Total log: " + b.totalLogs());
    }
}