import java.util.List;
import java.util.ArrayList;

public class ValuePublisher {
    private List<NumericBaseObserver> observers;

    public ValuePublisher() {
        this.observers = new ArrayList<>();
    }

    public void updateState(int value) {
        for (NumericBaseObserver nbo:this.observers) {
            nbo.updateState(value);
        }
    }
    
    public void subscribe(NumericBaseObserver observer) {
        this.observers.add(observer);
    }

    public void unsubscribe(NumericBaseObserver observer) {
        this.observers.remove(observer);
    }
}