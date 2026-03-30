package lt;

import com.tplink.iot.model.firmware.EnumIoTSeriesState;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;

/* JADX INFO: compiled from: IotDeviceStateBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f82097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BaseALIoTDevice f82098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f82099c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumIoTSeriesState f82100d = EnumIoTSeriesState.IDLE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82101e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f82102f;

    public i0(BaseALIoTDevice baseALIoTDevice) {
        this.f82098b = baseALIoTDevice;
    }

    public String a() {
        return this.f82098b.getDeviceIdMD5();
    }

    public int b() {
        return this.f82099c;
    }

    public EnumIoTSeriesState c() {
        return this.f82100d;
    }

    public String d() {
        return this.f82102f;
    }

    public BaseALIoTDevice e() {
        return this.f82098b;
    }

    public String f() {
        return this.f82098b.getDeviceName();
    }

    public int g() {
        return this.f82101e;
    }

    public String h() {
        return this.f82097a;
    }

    public boolean i() {
        return this.f82099c == -1004;
    }

    public boolean j() {
        return this.f82098b.isTapoCamera();
    }

    public boolean k() {
        return this.f82098b.isCameraHub();
    }

    public boolean l() {
        int i11 = this.f82099c;
        return (i11 == 3 || i11 == 4 || i11 == -1004 || i11 == -1003) ? false : true;
    }

    public boolean m() {
        int i11 = this.f82099c;
        return i11 == 3 || i11 == 4;
    }

    public boolean n() {
        return this.f82099c == 4;
    }

    public boolean o() {
        return this.f82098b.isKasa();
    }

    public boolean p() {
        return this.f82098b.isSubDevice();
    }

    public boolean q() {
        BaseALIoTDevice baseALIoTDevice = this.f82098b;
        if (baseALIoTDevice instanceof ALIoTDevice) {
            return ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.BATTERY_DETECT);
        }
        return false;
    }

    public boolean r() {
        return this.f82098b.isTapoPowerStrip();
    }

    public boolean s() {
        return this.f82098b.isTapoSwitchStrip();
    }

    public boolean t() {
        return this.f82099c == -1003;
    }

    public void u(int i11) {
        this.f82099c = i11;
    }

    public void v(EnumIoTSeriesState enumIoTSeriesState) {
        this.f82100d = enumIoTSeriesState;
    }

    public void w(String str) {
        this.f82102f = str;
    }

    public void x(int i11) {
        this.f82101e = i11;
    }

    public void y(String str) {
        this.f82097a = str;
    }
}
