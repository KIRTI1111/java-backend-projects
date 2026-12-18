import java.util.HashSet;
import java.util.Set;

public class InMemoryProcessedEventRepository implements ProcessedEventRepository {
    private final Set<String> processedEventIds = new HashSet<>();

    @Override
    public boolean registerIfNew(String eventId){

        return processedEventIds.add(eventId);

    }
}
