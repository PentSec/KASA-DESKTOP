package com.tplinkra.common.attributes.converter;

import com.tplinkra.common.logging.SDKLogger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class DateConverter implements AttributeConverter<Date> {
    protected static final SDKLogger logger = SDKLogger.v(DateConverter.class);
    protected String format;
    protected Locale locale;

    public DateConverter(String str) {
        this.format = str;
    }

    @Override // com.tplinkra.common.attributes.converter.AttributeConverter
    public Date convert(Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        try {
            return (this.locale == null ? new SimpleDateFormat(this.format) : new SimpleDateFormat(this.format, this.locale)).parse(str);
        } catch (ParseException e11) {
            logger.n("parse exception on " + str + " with format : " + this.format, e11);
            return null;
        }
    }

    public DateConverter(String str, Locale locale) {
        this.format = str;
        this.locale = locale;
    }
}
