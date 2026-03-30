package w30;

import android.os.HandlerThread;

/* JADX INFO: compiled from: EventsConsumeThread.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f91950a = new a("EventsConsumer");

    private a(String str) {
        super(str);
        start();
    }
}
