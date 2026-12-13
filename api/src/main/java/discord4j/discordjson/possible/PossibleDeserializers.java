package discord4j.discordjson.possible;

import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.DeserializationConfig;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.Deserializers;
import tools.jackson.databind.jsontype.TypeDeserializer;
import tools.jackson.databind.type.ReferenceType;
import org.jspecify.annotations.Nullable;

public class PossibleDeserializers extends Deserializers.Base {

    private final boolean readNullAsAbsent;

    public PossibleDeserializers() {
        this(false);
    }

    public PossibleDeserializers(boolean readNullAsAbsent) {
        this.readNullAsAbsent = readNullAsAbsent;
    }

    @Override
    public boolean hasDeserializerFor(DeserializationConfig config, Class<?> valueType) {
        return Possible.class.isAssignableFrom(valueType);
    }

    @Nullable
    @Override
    public ValueDeserializer<?> findReferenceDeserializer(ReferenceType refType, DeserializationConfig config, BeanDescription.Supplier beanDescRef, TypeDeserializer contentTypeDeserializer, ValueDeserializer<?> contentDeserializer) {
        if (refType.isTypeOrSubTypeOf(Possible.class)) {
            return new PossibleDeserializer(refType, null, contentTypeDeserializer, contentDeserializer,
                    readNullAsAbsent);
        }
        return null;
    }
}
