package com.tplinkra.common.attributes.converter;

/* JADX INFO: loaded from: classes7.dex */
public final class IntegerConverter implements AttributeConverter<Integer> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.common.attributes.converter.AttributeConverter
    public Integer convert(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof String) {
            return Integer.valueOf(Integer.parseInt((String) obj));
        }
        return null;
    }
}
