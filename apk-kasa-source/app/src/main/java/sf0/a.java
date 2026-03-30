package sf0;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: Thread.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aJ\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000e"}, d2 = {"", "start", "isDaemon", "Ljava/lang/ClassLoader;", "contextClassLoader", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "priority", "Lkotlin/Function0;", "Lpf0/j;", "block", "Ljava/lang/Thread;", "a", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: sf0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Thread.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"sf0/a$a", "Ljava/lang/Thread;", "Lpf0/j;", "run", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class C0725a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ yf0.a<j> f88925a;

        C0725a(yf0.a<j> aVar) {
            this.f88925a = aVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f88925a.invoke();
        }
    }

    public static final Thread a(boolean z11, boolean z12, ClassLoader classLoader, String str, int i11, yf0.a<j> block) {
        kotlin.jvm.internal.j.h(block, "block");
        C0725a c0725a = new C0725a(block);
        if (z12) {
            c0725a.setDaemon(true);
        }
        if (i11 > 0) {
            c0725a.setPriority(i11);
        }
        if (str != null) {
            c0725a.setName(str);
        }
        if (classLoader != null) {
            c0725a.setContextClassLoader(classLoader);
        }
        if (z11) {
            c0725a.start();
        }
        return c0725a;
    }

    public static /* synthetic */ Thread b(boolean z11, boolean z12, ClassLoader classLoader, String str, int i11, yf0.a aVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i12 & 2) != 0) {
            z12 = false;
        }
        boolean z14 = z12;
        ClassLoader classLoader2 = (i12 & 4) != 0 ? null : classLoader;
        String str2 = (i12 & 8) != 0 ? null : str;
        if ((i12 & 16) != 0) {
            i11 = -1;
        }
        return a(z13, z14, classLoader2, str2, i11, aVar);
    }
}
