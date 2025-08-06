import java.util.ArrayList;
import java.util.List;

public abstract class Source {
    private List<ScoreListener> list = new ArrayList<>();

    public void add(ScoreListener observer) {
        list.add(observer);
    }

    public void remove(ScoreListener observer) {
        list.remove(observer);
    }

    public void fireScoreEvent(ScoreEvent e) {
        for (int i = 0; i < list.size(); i++) {
            list.get(i).scoreChange(e);
        }
    }
}
