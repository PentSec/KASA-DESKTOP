package qb;

import com.tplinkra.iot.devices.camera.SpotlightTime;

/* JADX INFO: compiled from: CameraDeviceDataManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f87070b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SpotlightTime f87071a;

    public static a b() {
        if (f87070b == null) {
            synchronized (a.class) {
                if (f87070b == null) {
                    a aVar = new a();
                    f87070b = aVar;
                    return aVar;
                }
            }
        }
        return f87070b;
    }

    public SpotlightTime a() {
        return this.f87071a;
    }

    public void c(SpotlightTime spotlightTime) {
        this.f87071a = spotlightTime;
    }
}
