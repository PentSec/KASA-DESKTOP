package hc0;

/* JADX INFO: compiled from: InputEngineFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static d a() {
        return m40.c.o() ? new b() : new c();
    }

    public static d b(boolean liveStream) {
        return m40.c.o() ? new b(liveStream) : new c(liveStream);
    }

    public static float c(int angle, int x11, int width) {
        return na0.a.z(angle, x11, width);
    }
}
