package a8;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.appwidget.camera.CameraWidgetData;
import com.tplinkra.common.utils.Utils;
import fd0.c;
import java.util.Map;

/* JADX INFO: compiled from: SingleEventWidgetRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends fd0.b<CameraWidgetData> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<Integer, CameraWidgetData> f127c;

    public b(c cVar) {
        super(cVar);
        f127c = cVar.b();
    }

    @Override // fd0.b
    @NonNull
    protected Map<Integer, CameraWidgetData> a() {
        return f127c;
    }

    @Nullable
    public CameraWidgetData g(int i11) {
        try {
            return (CameraWidgetData) Utils.C(Utils.A0(super.b(i11)), CameraWidgetData.class);
        } catch (Exception e11) {
            qb0.a.f("SingleEventWidgetRepository", e11.getMessage());
            return null;
        }
    }
}
