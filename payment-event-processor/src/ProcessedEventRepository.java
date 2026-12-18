public interface ProcessedEventRepository {

    boolean registerIfNew(String eventId);

}
