package discord4j.discordjson.json.component.attribute;

public interface IHasValueData {

    String value();

    interface Builder {
        Object value(String value);
    }
}
