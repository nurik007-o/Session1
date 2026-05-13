package Session;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.Date;
public class SessionContext {

    private static volatile SessionContext instance;
    private final Map<String, Long> activeSessions;

    private SessionContext() {
        this.activeSessions = new ConcurrentHashMap<>();
    }
    public static SessionContext getInstance() {
        if (instance == null) {
            synchronized (SessionContext.class) {
                if (instance == null) {
                    instance = new SessionContext();
                }
            }
        }
        return instance;
    }
    public void beginSession(String userId) {
        activeSessions.put(userId, System.currentTimeMillis());
        System.out.println("Пайдаланушы сессиясы басталды: " + userId);
    }
    public void terminateSession(String userId) {
        activeSessions.remove(userId);
        System.out.println("Пайдаланушы сессиясы жойылды: " + userId);
    }
    public void touchSession(String userId) {
        if (activeSessions.containsKey(userId)) {
            activeSessions.put(userId, System.currentTimeMillis());
        }
    }
    public String getSessionState(String userId) {
        if (activeSessions.containsKey(userId)) {
            long lastActive = activeSessions.get(userId);
            return "Белсенді. Соңғы әрекет: " + new Date(lastActive);
        }
        return "Сессия табылмады немесе аяқталған.";
    }
    public void cleanupInactiveSessions(long timeoutMillis) {
        long currentTime = System.currentTimeMillis();
        activeSessions.entrySet().removeIf(entry ->
                (currentTime - entry.getValue()) > timeoutMillis
        );
        System.out.println("Уақыты өткен сессияларды тазалау аяқталды.");
    }
}