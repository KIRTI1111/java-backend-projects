import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryProcessedEventRepository implements ProcessedEventRepository {
    // private final Set<String> processedEventIds = new HashSet<>();
    private final Set<String> processedEventIds = ConcurrentHashMap.newKeySet();

    @Override
    public boolean registerIfNew(String eventId) {

        return processedEventIds.add(eventId);

    }

    // @Override
    // public synchronized boolean registerIfNew(String eventId) {
    // if (processedEventIds.contains(eventId)) {
    // return false;
    // }
    // try {
    // Thread.sleep(1000);
    // } catch (InterruptedException e) {
    // Thread.currentThread().interrupt();
    // return false;

    // }
    // processedEventIds.add(eventId);
    // return true;
    // }
}
