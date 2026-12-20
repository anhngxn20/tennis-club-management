package bookingtennisclub;

import java.util.HashMap;
import java.util.Map;

public class SessionRegistry {

    private final Map<String, Session> sessions = new HashMap<>();

    public boolean registerSession(Session session) {
        if (session == null) throw new IllegalArgumentException("Session must not be null");
        return sessions.putIfAbsent(session.getSessionId(), session) == null;
    }

    public int getSessionCount() {
        return sessions.size();
    }

    public Session retrieveSessionInfo(String sessionId) {
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("Session id must not be blank");
        }
        sessionId = sessionId.strip();
        return sessions.get(sessionId);
    }
}
