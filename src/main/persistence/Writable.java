package persistence;

import org.json.JSONObject;

/**
 * Based on the JsonSerializationDemo repo provided in the Phase 1 description.
 */
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
