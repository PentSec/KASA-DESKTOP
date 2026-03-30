package nk0;

import java.util.Date;

/* JADX INFO: compiled from: DateConverter.java */
/* JADX INFO: loaded from: classes8.dex */
final class f extends a implements h, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final f f83583a = new f();

    protected f() {
    }

    @Override // nk0.c
    public Class<?> e() {
        return Date.class;
    }

    @Override // nk0.a, nk0.h
    public long k(Object obj, org.joda.time.a aVar) {
        return ((Date) obj).getTime();
    }
}
