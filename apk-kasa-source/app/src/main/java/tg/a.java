package tg;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;

/* JADX INFO: compiled from: PresetsPickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<LightState> f90101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f90102b;

    public a(List<LightState> list, DeviceContext deviceContext) {
        this.f90101a = list;
        this.f90102b = deviceContext;
    }

    public DeviceContext a() {
        return this.f90102b;
    }

    public List<LightState> b() {
        return this.f90101a;
    }
}
