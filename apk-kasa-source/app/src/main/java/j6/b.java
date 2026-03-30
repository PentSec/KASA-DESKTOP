package j6;

import i6.c;
import java.util.logging.Level;

/* JADX INFO: compiled from: Jdk14LoggingUtils.java */
/* JADX INFO: loaded from: classes3.dex */
final class b {
    public static c a(Level level) {
        if (level == Level.ALL) {
            return c.f77859d;
        }
        if (level == Level.CONFIG) {
            return c.f77860e;
        }
        if (level == Level.FINE) {
            return c.f77861f;
        }
        if (level == Level.FINER) {
            return c.f77862g;
        }
        if (level == Level.FINEST) {
            return c.f77863h;
        }
        if (level == Level.INFO) {
            return c.f77864i;
        }
        if (level == Level.OFF) {
            return c.f77865j;
        }
        if (level == Level.SEVERE) {
            return c.f77866k;
        }
        if (level == Level.WARNING) {
            return c.f77867l;
        }
        throw new IllegalArgumentException("Unexpected Jdk14 logging level: " + level);
    }
}
