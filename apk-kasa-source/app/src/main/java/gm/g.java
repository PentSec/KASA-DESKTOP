package gm;

import com.tplink.hellotp.model.DeviceType;
import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;

/* JADX INFO: compiled from: QuickSetupInterface.java */
/* JADX INFO: loaded from: classes3.dex */
public interface g {
    void a(TPScanResult tPScanResult, String str);

    void b();

    void c(List list);

    void d(TPScanResult tPScanResult);

    void e(boolean z11);

    void f();

    void g();

    DeviceContext getDeviceContext();

    DeviceType getDeviceType();

    void h();
}
