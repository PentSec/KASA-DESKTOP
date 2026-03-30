package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.converter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import qb0.a;

/* JADX INFO: loaded from: classes6.dex */
public class DateConverter implements AttributeConverter<Date> {
    protected String format;
    protected Locale locale;

    public DateConverter(String str) {
        this.format = str;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.converter.AttributeConverter
    public Date convert(Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        try {
            return (this.locale == null ? new SimpleDateFormat(this.format) : new SimpleDateFormat(this.format, this.locale)).parse(str);
        } catch (ParseException e11) {
            a.h(e11, "parse exception on " + str + " with format : " + this.format, e11);
            return null;
        }
    }

    public DateConverter(String str, Locale locale) {
        this.format = str;
        this.locale = locale;
    }
}
