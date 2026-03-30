package ah;

import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigResponse;
import java.util.List;

/* JADX INFO: compiled from: DimmerMotionSensorParameter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f430c;

    public static a a(GetMotionSensorConfigResponse getMotionSensorConfigResponse) {
        a aVar = new a();
        aVar.f428a = getMotionSensorConfigResponse.getEnable();
        aVar.f429b = getMotionSensorConfigResponse.getTriggerIndex();
        aVar.f430c = getMotionSensorConfigResponse.getSensitivityArray();
        return aVar;
    }

    public List<Integer> b() {
        return this.f430c;
    }

    public Integer c() {
        return this.f428a;
    }

    public Integer d() {
        return this.f429b;
    }
}
