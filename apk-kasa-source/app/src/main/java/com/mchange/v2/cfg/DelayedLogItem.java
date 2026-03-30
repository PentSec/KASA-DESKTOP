package com.mchange.v2.cfg;

/* JADX INFO: loaded from: classes3.dex */
public final class DelayedLogItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Level f10089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Throwable f10091c;

    public enum Level {
        ALL,
        CONFIG,
        FINE,
        FINER,
        FINEST,
        INFO,
        OFF,
        SEVERE,
        WARNING
    }

    public DelayedLogItem(Level level, String str, Throwable th2) {
        this.f10089a = level;
        this.f10090b = str;
        this.f10091c = th2;
    }

    public Throwable a() {
        return this.f10091c;
    }

    public Level b() {
        return this.f10089a;
    }

    public String c() {
        return this.f10090b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DelayedLogItem)) {
            return false;
        }
        DelayedLogItem delayedLogItem = (DelayedLogItem) obj;
        return this.f10089a.equals(delayedLogItem.f10089a) && this.f10090b.equals(delayedLogItem.f10090b) && h6.b.a(this.f10091c, delayedLogItem.f10091c);
    }

    public int hashCode() {
        return (this.f10089a.hashCode() ^ this.f10090b.hashCode()) ^ h6.b.b(this.f10091c);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(DelayedLogItem.class.getName());
        stringBuffer.append(String.format(" [ level -> %s, text -> \"%s\", exception -> %s]", this.f10089a, this.f10090b, this.f10091c));
        return stringBuffer.toString();
    }

    public DelayedLogItem(Level level, String str) {
        this(level, str, null);
    }
}
