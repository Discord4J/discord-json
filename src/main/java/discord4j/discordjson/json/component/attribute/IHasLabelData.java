package discord4j.discordjson.json.component.attribute;

public interface IHasLabelData {

    String label();

    interface Builder {
        Object label(String label);
    }
}
