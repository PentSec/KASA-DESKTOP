package org.quartz;

/* JADX INFO: compiled from: SimpleScheduleBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class k extends i<SimpleTrigger> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f85862a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85863b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85864c = 0;

    protected k() {
    }

    public static k a() {
        return new k();
    }

    public k b(long j11) {
        this.f85862a = j11;
        return this;
    }

    public k c() {
        this.f85864c = 1;
        return this;
    }

    public k d() {
        this.f85864c = 5;
        return this;
    }

    public k e() {
        this.f85864c = 4;
        return this;
    }

    public k f() {
        this.f85864c = 2;
        return this;
    }

    public k g() {
        this.f85864c = 3;
        return this;
    }

    public k h(int i11) {
        this.f85863b = i11;
        return this;
    }
}
