package btsciel;

import com.google.gson.*;


import java.lang.reflect.Type;
import java.time.LocalTime;

public class LocalDateAdapter implements JsonDeserializer<LocalTime>, JsonSerializer<LocalTime> {


    @Override
    public LocalTime deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return LocalTime.ofSecondOfDay(jsonElement.getAsInt());
    }

    @Override
    public JsonElement serialize(LocalTime localTime, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonPrimitive(localTime.toSecondOfDay());
    }
}
