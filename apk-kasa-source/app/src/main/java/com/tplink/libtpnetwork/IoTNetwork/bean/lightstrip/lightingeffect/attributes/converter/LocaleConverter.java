package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.converter;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class LocaleConverter implements AttributeConverter<Locale> {
    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.converter.AttributeConverter
    public Locale convert(Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        String[] strArrSplit = ((String) obj).replaceAll("-", "_").split("_");
        int length = strArrSplit.length;
        if (length == 2) {
            return new Locale(strArrSplit[0], strArrSplit[1]);
        }
        if (length == 1) {
            return new Locale(strArrSplit[0]);
        }
        return null;
    }
}
