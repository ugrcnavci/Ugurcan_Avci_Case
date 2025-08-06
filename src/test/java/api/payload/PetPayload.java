package api.payload;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PetPayload {
    public static Map<String, Object> createPetPayload(int id, String name, String status) {
        Map<String, Object> category = new HashMap<>();
        category.put("id", 1);
        category.put("name", "dog");

        Map<String, Object> tag = new HashMap<>();
        tag.put("id", 1);
        tag.put("name", "tag1");

        Map<String, Object> payload = new HashMap<>();
        payload.put("id", id);
        payload.put("category", category);
        payload.put("name", name);
        payload.put("photoUrls", List.of("http://example.com/photo.jpg"));
        payload.put("tags", List.of(tag));
        payload.put("status", status);

        return payload;
    }
}