package com.tplinkra.common.attributes.converter;

/* JADX INFO: loaded from: classes7.dex */
public final class LongConverter implements AttributeConverter<Long> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.common.attributes.converter.AttributeConverter
    public Long convert(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return new Long(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            return Long.valueOf(Long.parseLong((String) obj));
        }
        return null;
    }
}
