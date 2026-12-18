class TimeMap {
    private record Entry(int timestamp, String value) {}

    private final Map<String, List<Entry>> store = new HashMap<>();

    public TimeMap() {}
    
    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, t -> new ArrayList<>()).add(new Entry(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        final var entries = store.get(key);

        if (entries == null) {
            return "";
        }

        var lo = 0;
        var hi = entries.size() - 1;
        var val = "";

        while (lo <= hi) {
            var mid = lo + (hi - lo) / 2;

            if (entries.get(mid).timestamp() <= timestamp) {
                val = entries.get(mid).value();
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return val;
    }
}
