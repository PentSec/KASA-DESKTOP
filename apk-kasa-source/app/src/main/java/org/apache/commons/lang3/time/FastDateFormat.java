package org.apache.commons.lang3.time;

import com.tplink.libtpmediastatistics.SSLClient;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class FastDateFormat extends Format {
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private static final b<FastDateFormat> cache = new a();
    private static final long serialVersionUID = 2;
    private final FastDateParser parser;
    private final FastDatePrinter printer;

    class a extends b<FastDateFormat> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.apache.commons.lang3.time.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public FastDateFormat a(String str, TimeZone timeZone, Locale locale) {
            return new FastDateFormat(str, timeZone, locale);
        }
    }

    protected FastDateFormat(String str, TimeZone timeZone, Locale locale) {
        this(str, timeZone, locale, null);
    }

    public static FastDateFormat getDateInstance(int i11) {
        return (FastDateFormat) cache.b(i11, null, null);
    }

    public static FastDateFormat getDateTimeInstance(int i11, int i12) {
        return (FastDateFormat) cache.c(i11, i12, null, null);
    }

    public static FastDateFormat getInstance() {
        return (FastDateFormat) cache.e();
    }

    public static FastDateFormat getTimeInstance(int i11) {
        return (FastDateFormat) cache.h(i11, null, null);
    }

    @Deprecated
    protected StringBuffer applyRules(Calendar calendar, StringBuffer stringBuffer) {
        return this.printer.applyRules(calendar, stringBuffer);
    }

    public boolean equals(Object obj) {
        if (obj instanceof FastDateFormat) {
            return this.printer.equals(((FastDateFormat) obj).printer);
        }
        return false;
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        stringBuffer.append(this.printer.format(obj));
        return stringBuffer;
    }

    public Locale getLocale() {
        return this.printer.getLocale();
    }

    public int getMaxLengthEstimate() {
        return this.printer.getMaxLengthEstimate();
    }

    public String getPattern() {
        return this.printer.getPattern();
    }

    public TimeZone getTimeZone() {
        return this.printer.getTimeZone();
    }

    public int hashCode() {
        return this.printer.hashCode();
    }

    public Date parse(String str) throws ParseException {
        return this.parser.parse(str);
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        return this.parser.parseObject(str, parsePosition);
    }

    public String toString() {
        return "FastDateFormat[" + this.printer.getPattern() + SSLClient.COMMA + this.printer.getLocale() + SSLClient.COMMA + this.printer.getTimeZone().getID() + "]";
    }

    protected FastDateFormat(String str, TimeZone timeZone, Locale locale, Date date) {
        this.printer = new FastDatePrinter(str, timeZone, locale);
        this.parser = new FastDateParser(str, timeZone, locale, date);
    }

    public static FastDateFormat getDateInstance(int i11, Locale locale) {
        return (FastDateFormat) cache.b(i11, null, locale);
    }

    public static FastDateFormat getDateTimeInstance(int i11, int i12, Locale locale) {
        return (FastDateFormat) cache.c(i11, i12, null, locale);
    }

    public static FastDateFormat getInstance(String str) {
        return (FastDateFormat) cache.f(str, null, null);
    }

    public static FastDateFormat getTimeInstance(int i11, Locale locale) {
        return (FastDateFormat) cache.h(i11, null, locale);
    }

    public String format(long j11) {
        return this.printer.format(j11);
    }

    public Date parse(String str, ParsePosition parsePosition) {
        return this.parser.parse(str, parsePosition);
    }

    public static FastDateFormat getDateInstance(int i11, TimeZone timeZone) {
        return (FastDateFormat) cache.b(i11, timeZone, null);
    }

    public static FastDateFormat getDateTimeInstance(int i11, int i12, TimeZone timeZone) {
        return getDateTimeInstance(i11, i12, timeZone, null);
    }

    public static FastDateFormat getInstance(String str, TimeZone timeZone) {
        return (FastDateFormat) cache.f(str, timeZone, null);
    }

    public static FastDateFormat getTimeInstance(int i11, TimeZone timeZone) {
        return (FastDateFormat) cache.h(i11, timeZone, null);
    }

    public String format(Date date) {
        return this.printer.format(date);
    }

    public boolean parse(String str, ParsePosition parsePosition, Calendar calendar) {
        return this.parser.parse(str, parsePosition, calendar);
    }

    public static FastDateFormat getDateInstance(int i11, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.b(i11, timeZone, locale);
    }

    public static FastDateFormat getDateTimeInstance(int i11, int i12, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.c(i11, i12, timeZone, locale);
    }

    public static FastDateFormat getInstance(String str, Locale locale) {
        return (FastDateFormat) cache.f(str, null, locale);
    }

    public static FastDateFormat getTimeInstance(int i11, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.h(i11, timeZone, locale);
    }

    public String format(Calendar calendar) {
        return this.printer.format(calendar);
    }

    public static FastDateFormat getInstance(String str, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.f(str, timeZone, locale);
    }

    @Deprecated
    public StringBuffer format(long j11, StringBuffer stringBuffer) {
        return this.printer.format(j11, stringBuffer);
    }

    @Deprecated
    public StringBuffer format(Date date, StringBuffer stringBuffer) {
        return this.printer.format(date, stringBuffer);
    }

    @Deprecated
    public StringBuffer format(Calendar calendar, StringBuffer stringBuffer) {
        return this.printer.format(calendar, stringBuffer);
    }

    public <B extends Appendable> B format(long j11, B b11) {
        return (B) this.printer.format(j11, b11);
    }

    public <B extends Appendable> B format(Date date, B b11) {
        return (B) this.printer.format(date, b11);
    }

    public <B extends Appendable> B format(Calendar calendar, B b11) {
        return (B) this.printer.format(calendar, b11);
    }
}
