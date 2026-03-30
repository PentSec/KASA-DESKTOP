package ak;

import android.content.Context;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LocationTipsTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ti.b> f623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f626e;

    public a(DeviceContext deviceContext, boolean z11) {
        this.f624c = deviceContext;
        this.f625d = z11;
    }

    private List<ti.b> h() {
        return this.f626e.f(this.f624c, this.f625d);
    }

    @Override // qi.a, qi.c
    public List a(Context context) {
        this.f626e = new b(context.getResources());
        ArrayList arrayList = new ArrayList(super.a(context));
        this.f623b = arrayList;
        arrayList.addAll(h());
        return this.f623b;
    }

    @Override // qi.c
    public List b() {
        return this.f623b;
    }
}
