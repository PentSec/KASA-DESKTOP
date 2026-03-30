package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: ToStringBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile ToStringStyle f84738d = ToStringStyle.DEFAULT_STYLE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuffer f84739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f84740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ToStringStyle f84741c;

    public c(Object obj, ToStringStyle toStringStyle, StringBuffer stringBuffer) {
        toStringStyle = toStringStyle == null ? b() : toStringStyle;
        stringBuffer = stringBuffer == null ? new StringBuffer(512) : stringBuffer;
        this.f84739a = stringBuffer;
        this.f84741c = toStringStyle;
        this.f84740b = obj;
        toStringStyle.appendStart(stringBuffer, obj);
    }

    public static ToStringStyle b() {
        return f84738d;
    }

    public c a(String str, Object obj, boolean z11) {
        this.f84741c.append(this.f84739a, str, obj, Boolean.valueOf(z11));
        return this;
    }

    public Object c() {
        return this.f84740b;
    }

    public StringBuffer d() {
        return this.f84739a;
    }

    public ToStringStyle e() {
        return this.f84741c;
    }

    public String toString() {
        if (c() == null) {
            d().append(e().getNullText());
        } else {
            this.f84741c.appendEnd(d(), c());
        }
        return d().toString();
    }
}
