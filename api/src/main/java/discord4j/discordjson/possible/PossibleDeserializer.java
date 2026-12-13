package discord4j.discordjson.possible;

import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.ValueInstantiator;
import tools.jackson.databind.deser.std.ReferenceTypeDeserializer;
import tools.jackson.databind.jsontype.TypeDeserializer;

import java.util.Optional;
import org.jspecify.annotations.Nullable;

public class PossibleDeserializer extends ReferenceTypeDeserializer<Possible<?>> {

    private final boolean readNullAsAbsent;

    public PossibleDeserializer(JavaType fullType, @Nullable ValueInstantiator vi, TypeDeserializer typeDeser, ValueDeserializer<?> deser,
                                boolean readNullAsAbsent) {
        super(fullType, vi, typeDeser, deser);
        this.readNullAsAbsent = readNullAsAbsent;
    }

    @Override
    protected PossibleDeserializer withResolved(TypeDeserializer typeDeser, ValueDeserializer<?> valueDeser) {
        return new PossibleDeserializer(_fullType, _valueInstantiator, typeDeser, valueDeser, readNullAsAbsent);
    }

    @Override
    public Possible<?> getNullValue(DeserializationContext ctxt) {
        if (readNullAsAbsent) {
            return Possible.absent();
        }
        return Possible.of(Optional.empty());
    }

    @Override
    public Possible<?> referenceValue(Object contents) {
        return Possible.of(contents);
    }

    @Override
    public Possible<?> updateReference(Possible<?> reference, Object contents) {
        return Possible.of(contents); // Possible is immutable. The old reference is irrelevant.
    }

    @Nullable
    @Override
    public Object getReferenced(Possible<?> reference) {
        return reference.toOptional().orElse(null);
    }
}
