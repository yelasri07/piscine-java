import java.util.*;

public class HexaBaseObserver implements NumericBaseObserver {
    private List<String> events;

    public HexaBaseObserver() {
        this.events = new ArrayList<>();
    }

    public void updateState(int state) {
        events.add(Integer.toHexString(state));
    }

    public List<String> getEvents() {
        return this.events;
    }
}