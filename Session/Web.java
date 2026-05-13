package Session;

public class Web {
    public static void main(String[] args) {
        SessionContext sessionManager = SessionContext.getInstance();

        String user = "Nurmuhamed";
        sessionManager.beginSession(user);
        sessionManager.touchSession(user);
        System.out.println(sessionManager.getSessionState(user));

        sessionManager.cleanupInactiveSessions(30 * 60 * 1000);
        sessionManager.terminateSession(user);
    }
}