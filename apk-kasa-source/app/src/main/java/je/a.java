package je;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import un.b;

/* JADX INFO: compiled from: DevicePickerItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements b<DeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f79976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79978c = true;

    a(DeviceContext deviceContext) {
        this.f79976a = deviceContext;
    }

    public static List<a> h(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i(it.next()));
        }
        return arrayList;
    }

    public static a i(DeviceContext deviceContext) {
        return new a(deviceContext);
    }

    @Override // un.b
    public void b(boolean z11) {
        this.f79977b = z11;
    }

    @Override // un.b
    /* JADX INFO: renamed from: c */
    public boolean getIsSelected() {
        return this.f79977b;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d */
    public boolean getIsSelectable() {
        return this.f79978c;
    }

    @Override // un.b
    public String getId() {
        return this.f79976a.getDeviceId();
    }

    @Override // un.b
    public String getName() {
        return this.f79976a.getDeviceAlias();
    }

    public DeviceContext j() {
        return this.f79976a;
    }
}
