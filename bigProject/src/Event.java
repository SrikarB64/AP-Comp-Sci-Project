public class Event {
    int sChange;
    int rChange;
    int mChange;
    boolean isItem;
    String description;
    String name;

    Event(int s, int r, int m, String d){
        sChange = s;
        rChange = r;
        mChange = m;
        isItem = false;
        description = d;
    }
    Event(String d, boolean i, String n){
        description = d;
        isItem = i;
        name = n;
        sChange = 0;
        rChange = 0;
        mChange = 0;
    }
}
