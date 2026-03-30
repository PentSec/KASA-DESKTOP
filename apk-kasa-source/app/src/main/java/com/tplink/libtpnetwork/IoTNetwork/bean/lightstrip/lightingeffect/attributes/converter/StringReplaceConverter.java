package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.converter;

import g80.v;

/* JADX INFO: loaded from: classes6.dex */
public final class StringReplaceConverter implements AttributeConverter<String> {
    private final String regex;
    private final String replacement;

    public StringReplaceConverter(String str, String str2) {
        this.regex = str;
        this.replacement = str2;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.converter.AttributeConverter
    public String convert(Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if (v.e(str) && v.e(this.regex) && v.e(this.replacement)) {
            return str.replaceAll(this.regex, this.replacement);
        }
        return null;
    }
}
