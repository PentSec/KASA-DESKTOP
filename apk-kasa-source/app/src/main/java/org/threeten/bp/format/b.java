package org.threeten.bp.format;

import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Period;
import org.threeten.bp.ZoneId;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.format.c;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.IsoFields;
import org.threeten.bp.temporal.h;

/* JADX INFO: compiled from: DateTimeFormatter.java */
/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f85978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f85979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f85980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f85981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f85982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f85983m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f85984n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f85985o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f85986p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f85987q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f85988r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f85989s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f85990t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f85991u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f85992v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final h<Period> f85993w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final h<Boolean> f85994x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateTimeFormatterBuilder.g f85995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Locale f85996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f85997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ResolverStyle f85998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<org.threeten.bp.temporal.f> f85999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.threeten.bp.chrono.e f86000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ZoneId f86001g;

    /* JADX INFO: compiled from: DateTimeFormatter.java */
    static class a implements h<Period> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Period a(org.threeten.bp.temporal.b bVar) {
            return bVar instanceof org.threeten.bp.format.a ? ((org.threeten.bp.format.a) bVar).f85977g : Period.ZERO;
        }
    }

    /* JADX INFO: renamed from: org.threeten.bp.format.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DateTimeFormatter.java */
    static class C0665b implements h<Boolean> {
        C0665b() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(org.threeten.bp.temporal.b bVar) {
            return bVar instanceof org.threeten.bp.format.a ? Boolean.valueOf(((org.threeten.bp.format.a) bVar).f85976f) : Boolean.FALSE;
        }
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        ChronoField chronoField = ChronoField.YEAR;
        SignStyle signStyle = SignStyle.EXCEEDS_PAD;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF = dateTimeFormatterBuilder.n(chronoField, 4, 10, signStyle).f('-');
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF2 = dateTimeFormatterBuilderF.m(chronoField2, 2).f('-');
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        DateTimeFormatterBuilder dateTimeFormatterBuilderM = dateTimeFormatterBuilderF2.m(chronoField3, 2);
        ResolverStyle resolverStyle = ResolverStyle.STRICT;
        b bVarX = dateTimeFormatterBuilderM.x(resolverStyle);
        IsoChronology isoChronology = IsoChronology.INSTANCE;
        b bVarL = bVarX.l(isoChronology);
        f85978h = bVarL;
        f85979i = new DateTimeFormatterBuilder().s().a(bVarL).i().x(resolverStyle).l(isoChronology);
        f85980j = new DateTimeFormatterBuilder().s().a(bVarL).r().i().x(resolverStyle).l(isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        ChronoField chronoField4 = ChronoField.HOUR_OF_DAY;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF3 = dateTimeFormatterBuilder2.m(chronoField4, 2).f(':');
        ChronoField chronoField5 = ChronoField.MINUTE_OF_HOUR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF4 = dateTimeFormatterBuilderF3.m(chronoField5, 2).r().f(':');
        ChronoField chronoField6 = ChronoField.SECOND_OF_MINUTE;
        b bVarX2 = dateTimeFormatterBuilderF4.m(chronoField6, 2).r().c(ChronoField.NANO_OF_SECOND, 0, 9, true).x(resolverStyle);
        f85981k = bVarX2;
        f85982l = new DateTimeFormatterBuilder().s().a(bVarX2).i().x(resolverStyle);
        f85983m = new DateTimeFormatterBuilder().s().a(bVarX2).r().i().x(resolverStyle);
        b bVarL2 = new DateTimeFormatterBuilder().s().a(bVarL).f('T').a(bVarX2).x(resolverStyle).l(isoChronology);
        f85984n = bVarL2;
        b bVarL3 = new DateTimeFormatterBuilder().s().a(bVarL2).i().x(resolverStyle).l(isoChronology);
        f85985o = bVarL3;
        f85986p = new DateTimeFormatterBuilder().a(bVarL3).r().f('[').t().o().f(']').x(resolverStyle).l(isoChronology);
        f85987q = new DateTimeFormatterBuilder().a(bVarL2).r().i().r().f('[').t().o().f(']').x(resolverStyle).l(isoChronology);
        f85988r = new DateTimeFormatterBuilder().s().n(chronoField, 4, 10, signStyle).f('-').m(ChronoField.DAY_OF_YEAR, 3).r().i().x(resolverStyle).l(isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilderF5 = new DateTimeFormatterBuilder().s().n(IsoFields.f86037d, 4, 10, signStyle).g("-W").m(IsoFields.f86036c, 2).f('-');
        ChronoField chronoField7 = ChronoField.DAY_OF_WEEK;
        f85989s = dateTimeFormatterBuilderF5.m(chronoField7, 1).r().i().x(resolverStyle).l(isoChronology);
        f85990t = new DateTimeFormatterBuilder().s().d().x(resolverStyle);
        f85991u = new DateTimeFormatterBuilder().s().m(chronoField, 4).m(chronoField2, 2).m(chronoField3, 2).r().h("+HHMMss", "Z").x(resolverStyle).l(isoChronology);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        f85992v = new DateTimeFormatterBuilder().s().u().r().j(chronoField7, map).g(", ").q().n(chronoField3, 1, 2, SignStyle.NOT_NEGATIVE).f(' ').j(chronoField2, map2).f(' ').m(chronoField, 4).f(' ').m(chronoField4, 2).f(':').m(chronoField5, 2).r().f(':').m(chronoField6, 2).q().f(' ').h("+HHMM", "GMT").x(ResolverStyle.SMART).l(isoChronology);
        f85993w = new a();
        f85994x = new C0665b();
    }

    b(DateTimeFormatterBuilder.g gVar, Locale locale, f fVar, ResolverStyle resolverStyle, Set<org.threeten.bp.temporal.f> set, org.threeten.bp.chrono.e eVar, ZoneId zoneId) {
        this.f85995a = (DateTimeFormatterBuilder.g) vk0.d.h(gVar, "printerParser");
        this.f85996b = (Locale) vk0.d.h(locale, AuthenticationConstants.FACET_LOCALE);
        this.f85997c = (f) vk0.d.h(fVar, "decimalStyle");
        this.f85998d = (ResolverStyle) vk0.d.h(resolverStyle, "resolverStyle");
        this.f85999e = set;
        this.f86000f = eVar;
        this.f86001g = zoneId;
    }

    private DateTimeParseException a(CharSequence charSequence, RuntimeException runtimeException) {
        String string;
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        return new DateTimeParseException("Text '" + string + "' could not be parsed: " + runtimeException.getMessage(), charSequence, 0, runtimeException);
    }

    private org.threeten.bp.format.a i(CharSequence charSequence, ParsePosition parsePosition) {
        String string;
        ParsePosition parsePosition2 = parsePosition != null ? parsePosition : new ParsePosition(0);
        c.b bVarJ = j(charSequence, parsePosition2);
        if (bVarJ != null && parsePosition2.getErrorIndex() < 0 && (parsePosition != null || parsePosition2.getIndex() >= charSequence.length())) {
            return bVarJ.f();
        }
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        if (parsePosition2.getErrorIndex() >= 0) {
            throw new DateTimeParseException("Text '" + string + "' could not be parsed at index " + parsePosition2.getErrorIndex(), charSequence, parsePosition2.getErrorIndex());
        }
        throw new DateTimeParseException("Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition2.getIndex(), charSequence, parsePosition2.getIndex());
    }

    private c.b j(CharSequence charSequence, ParsePosition parsePosition) {
        vk0.d.h(charSequence, "text");
        vk0.d.h(parsePosition, "position");
        c cVar = new c(this);
        int i11 = this.f85995a.parse(cVar, charSequence, parsePosition.getIndex());
        if (i11 < 0) {
            parsePosition.setErrorIndex(~i11);
            return null;
        }
        parsePosition.setIndex(i11);
        return cVar.v();
    }

    public String b(org.threeten.bp.temporal.b bVar) {
        StringBuilder sb2 = new StringBuilder(32);
        c(bVar, sb2);
        return sb2.toString();
    }

    public void c(org.threeten.bp.temporal.b bVar, Appendable appendable) {
        vk0.d.h(bVar, "temporal");
        vk0.d.h(appendable, "appendable");
        try {
            d dVar = new d(bVar, this);
            if (appendable instanceof StringBuilder) {
                this.f85995a.print(dVar, (StringBuilder) appendable);
                return;
            }
            StringBuilder sb2 = new StringBuilder(32);
            this.f85995a.print(dVar, sb2);
            appendable.append(sb2);
        } catch (IOException e11) {
            throw new DateTimeException(e11.getMessage(), e11);
        }
    }

    public org.threeten.bp.chrono.e d() {
        return this.f86000f;
    }

    public f e() {
        return this.f85997c;
    }

    public Locale f() {
        return this.f85996b;
    }

    public ZoneId g() {
        return this.f86001g;
    }

    public <T> T h(CharSequence charSequence, h<T> hVar) {
        vk0.d.h(charSequence, "text");
        vk0.d.h(hVar, "type");
        try {
            return (T) i(charSequence, null).C(this.f85998d, this.f85999e).h(hVar);
        } catch (DateTimeParseException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            throw a(charSequence, e12);
        }
    }

    DateTimeFormatterBuilder.g k(boolean z11) {
        return this.f85995a.a(z11);
    }

    public b l(org.threeten.bp.chrono.e eVar) {
        return vk0.d.c(this.f86000f, eVar) ? this : new b(this.f85995a, this.f85996b, this.f85997c, this.f85998d, this.f85999e, eVar, this.f86001g);
    }

    public b m(ResolverStyle resolverStyle) {
        vk0.d.h(resolverStyle, "resolverStyle");
        return vk0.d.c(this.f85998d, resolverStyle) ? this : new b(this.f85995a, this.f85996b, this.f85997c, resolverStyle, this.f85999e, this.f86000f, this.f86001g);
    }

    public String toString() {
        String string = this.f85995a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
