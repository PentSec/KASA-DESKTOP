package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.util.RawValue;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class JsonNodeFactory implements Serializable {
    private static final JsonNodeFactory decimalsAsIs;
    private static final JsonNodeFactory decimalsNormalized;
    public static final JsonNodeFactory instance;
    private static final long serialVersionUID = 1;
    private final boolean _cfgBigDecimalExact;

    static {
        JsonNodeFactory jsonNodeFactory = new JsonNodeFactory(false);
        decimalsNormalized = jsonNodeFactory;
        decimalsAsIs = new JsonNodeFactory(true);
        instance = jsonNodeFactory;
    }

    public JsonNodeFactory(boolean z11) {
        this._cfgBigDecimalExact = z11;
    }

    public static JsonNodeFactory withExactBigDecimals(boolean z11) {
        return z11 ? decimalsAsIs : decimalsNormalized;
    }

    protected boolean _inIntRange(long j11) {
        return ((long) ((int) j11)) == j11;
    }

    public ArrayNode arrayNode() {
        return new ArrayNode(this);
    }

    public ObjectNode objectNode() {
        return new ObjectNode(this);
    }

    public ValueNode pojoNode(Object obj) {
        return new POJONode(obj);
    }

    public ValueNode rawValueNode(RawValue rawValue) {
        return new POJONode(rawValue);
    }

    public ArrayNode arrayNode(int i11) {
        return new ArrayNode(this, i11);
    }

    /* JADX INFO: renamed from: booleanNode, reason: merged with bridge method [inline-methods] */
    public BooleanNode m30booleanNode(boolean z11) {
        return z11 ? BooleanNode.getTrue() : BooleanNode.getFalse();
    }

    /* JADX INFO: renamed from: nullNode, reason: merged with bridge method [inline-methods] */
    public NullNode m31nullNode() {
        return NullNode.getInstance();
    }

    /* JADX INFO: renamed from: textNode, reason: merged with bridge method [inline-methods] */
    public TextNode m38textNode(String str) {
        return TextNode.valueOf(str);
    }

    protected JsonNodeFactory() {
        this(false);
    }

    /* JADX INFO: renamed from: binaryNode, reason: merged with bridge method [inline-methods] */
    public BinaryNode m28binaryNode(byte[] bArr) {
        return BinaryNode.valueOf(bArr);
    }

    /* JADX INFO: renamed from: binaryNode, reason: merged with bridge method [inline-methods] */
    public BinaryNode m29binaryNode(byte[] bArr, int i11, int i12) {
        return BinaryNode.valueOf(bArr, i11, i12);
    }

    /* JADX INFO: renamed from: numberNode, reason: merged with bridge method [inline-methods] */
    public NumericNode m32numberNode(byte b11) {
        return IntNode.valueOf(b11);
    }

    public ValueNode numberNode(Byte b11) {
        return b11 == null ? m31nullNode() : IntNode.valueOf(b11.intValue());
    }

    /* JADX INFO: renamed from: numberNode, reason: merged with bridge method [inline-methods] */
    public NumericNode m37numberNode(short s11) {
        return ShortNode.valueOf(s11);
    }

    public ValueNode numberNode(Short sh2) {
        return sh2 == null ? m31nullNode() : ShortNode.valueOf(sh2.shortValue());
    }

    /* JADX INFO: renamed from: numberNode, reason: merged with bridge method [inline-methods] */
    public NumericNode m35numberNode(int i11) {
        return IntNode.valueOf(i11);
    }

    public ValueNode numberNode(Integer num) {
        return num == null ? m31nullNode() : IntNode.valueOf(num.intValue());
    }

    /* JADX INFO: renamed from: numberNode, reason: merged with bridge method [inline-methods] */
    public NumericNode m36numberNode(long j11) {
        return LongNode.valueOf(j11);
    }

    public ValueNode numberNode(Long l11) {
        if (l11 == null) {
            return m31nullNode();
        }
        return LongNode.valueOf(l11.longValue());
    }

    public ValueNode numberNode(BigInteger bigInteger) {
        if (bigInteger == null) {
            return m31nullNode();
        }
        return BigIntegerNode.valueOf(bigInteger);
    }

    /* JADX INFO: renamed from: numberNode, reason: merged with bridge method [inline-methods] */
    public NumericNode m34numberNode(float f11) {
        return FloatNode.valueOf(f11);
    }

    public ValueNode numberNode(Float f11) {
        return f11 == null ? m31nullNode() : FloatNode.valueOf(f11.floatValue());
    }

    /* JADX INFO: renamed from: numberNode, reason: merged with bridge method [inline-methods] */
    public NumericNode m33numberNode(double d11) {
        return DoubleNode.valueOf(d11);
    }

    public ValueNode numberNode(Double d11) {
        return d11 == null ? m31nullNode() : DoubleNode.valueOf(d11.doubleValue());
    }

    public ValueNode numberNode(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return m31nullNode();
        }
        if (this._cfgBigDecimalExact) {
            return DecimalNode.valueOf(bigDecimal);
        }
        return bigDecimal.compareTo(BigDecimal.ZERO) == 0 ? DecimalNode.ZERO : DecimalNode.valueOf(bigDecimal.stripTrailingZeros());
    }
}
