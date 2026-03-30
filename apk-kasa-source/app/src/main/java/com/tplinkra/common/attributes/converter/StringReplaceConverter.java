package com.tplinkra.common.attributes.converter;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public final class StringReplaceConverter implements AttributeConverter<String> {
    private final String regex;
    private final String replacement;

    public StringReplaceConverter(String str, String str2) {
        this.regex = str;
        this.replacement = str2;
    }

    @Override // com.tplinkra.common.attributes.converter.AttributeConverter
    public String convert(Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if (Utils.k0(str) && Utils.k0(this.regex) && Utils.k0(this.replacement)) {
            return str.replaceAll(this.regex, this.replacement);
        }
        return null;
    }
}
