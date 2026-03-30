package zd0;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.tplink.hellotp.discovery.DeviceList;
import com.tplink.smarthome.model.AntiTheftRule;
import com.tplink.smarthome.model.CountDownRule;
import com.tplink.smarthome.model.ScheduleRule;
import com.tplink.smarthome.model.SmartDevice;
import com.tplink.smarthome.model.TimeControlRule;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import x7.i;

/* JADX INFO: compiled from: AppContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static List<String> f93792i = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zd0.a f93793a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f93795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScheduleRule f93796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownRule f93797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TimeControlRule f93798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AntiTheftRule f93799g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<SmartDevice> f93794b = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f93800h = "";

    /* JADX INFO: compiled from: AppContext.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static c f93801a = new c();
    }

    public c() {
        this.f93793a = null;
        if (this.f93793a == null) {
            this.f93793a = zd0.a.s(i.e());
        }
    }

    public static c i() {
        return a.f93801a;
    }

    public void a(ScheduleRule scheduleRule) {
        if (scheduleRule != null) {
            if (this.f93798f == null) {
                this.f93798f = new TimeControlRule();
            }
            this.f93798f.addTimeRule(scheduleRule);
        }
    }

    @Deprecated
    public SmartDevice b() {
        if (this.f93795c == null && this.f93793a.D() != null) {
            l(SmartDevice.getSmartDevice(this.f93793a.D()));
        }
        DeviceContext deviceContext = this.f93795c;
        if (deviceContext == null) {
            return null;
        }
        SmartDevice smartDevice = SmartDevice.getSmartDevice(deviceContext);
        DeviceContext byDeviceId = ((DeviceList) i.u().c().getSavedDevices()).getByDeviceId(smartDevice.getDeviceId());
        if (byDeviceId != null) {
            smartDevice.setDeviceContext(byDeviceId);
        }
        return smartDevice;
    }

    @Deprecated
    public DeviceContext c() {
        return this.f93795c;
    }

    public ScheduleRule d() {
        return this.f93796d;
    }

    public zd0.a e() {
        if (this.f93793a == null) {
            this.f93793a = zd0.a.s(i.e());
        }
        return this.f93793a;
    }

    public synchronized String f() {
        return b.b() + "." + b.c();
    }

    public TimeControlRule g() {
        return this.f93798f;
    }

    public boolean h() {
        return this.f93793a.c0();
    }

    public boolean j() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) i.e().getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public void k(AntiTheftRule antiTheftRule) {
        this.f93799g = antiTheftRule;
    }

    @Deprecated
    public void l(SmartDevice smartDevice) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) smartDevice.getDeviceContext();
        this.f93793a.z0(deviceContextImpl);
        this.f93795c = deviceContextImpl;
    }

    @Deprecated
    public void m(DeviceContext deviceContext) {
        this.f93795c = deviceContext;
    }

    public void n(ScheduleRule scheduleRule) {
        this.f93796d = scheduleRule;
    }

    public void o(CountDownRule countDownRule) {
        this.f93797e = countDownRule;
    }

    public void p(TimeControlRule timeControlRule) {
        this.f93798f = timeControlRule;
    }

    public void q(ScheduleRule scheduleRule) {
        TimeControlRule timeControlRule;
        if (scheduleRule == null || (timeControlRule = this.f93798f) == null) {
            return;
        }
        timeControlRule.updateRule(scheduleRule);
    }
}
