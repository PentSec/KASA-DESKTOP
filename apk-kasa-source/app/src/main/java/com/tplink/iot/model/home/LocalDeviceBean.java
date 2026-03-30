package com.tplink.iot.model.home;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.iot.Utils.iot.q;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.y;
import nt.g;

/* JADX INFO: loaded from: classes4.dex */
public class LocalDeviceBean extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BaseALIoTDevice f46586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HomeCacheBean f46587c;

    public LocalDeviceBean(HomeCacheBean homeCacheBean) {
        x(homeCacheBean);
    }

    private void m() {
        if (this.f46587c == null) {
            this.f46587c = new HomeCacheBean();
        }
    }

    public void A(int i11) {
        m();
        this.f46587c.setSortValue(i11);
    }

    @Override // nt.g
    @NonNull
    public String d() {
        String strH = h();
        return strH == null ? "" : strH;
    }

    @Override // nt.g
    public String e() {
        HomeCacheBean homeCacheBean;
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        String deviceIdMD5 = baseALIoTDevice != null ? baseALIoTDevice.getDeviceIdMD5() : null;
        if (TextUtils.isEmpty(deviceIdMD5) && (homeCacheBean = this.f46587c) != null) {
            deviceIdMD5 = homeCacheBean.getDeviceIdMD5();
        }
        return deviceIdMD5 == null ? "" : deviceIdMD5;
    }

    @Override // nt.g
    @NonNull
    public String f() {
        return q.f(AppContext.f64084c, this.f46586b);
    }

    public BaseALIoTDevice g() {
        return this.f46586b;
    }

    public String h() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.getDeviceId();
        }
        return null;
    }

    public String i() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.getFamilyId();
        }
        return null;
    }

    public long j() {
        m();
        return this.f46587c.getFirstDiscoverTime();
    }

    public HomeCacheBean k() {
        return this.f46587c;
    }

    public String l() {
        m();
        return this.f46587c.getDeviceIdMD5();
    }

    public boolean n() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.isCommonDevice();
        }
        return true;
    }

    public boolean o() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.isFirmwareSupportIoTCloud();
        }
        return false;
    }

    public boolean p() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.isKasaCamera();
        }
        return false;
    }

    public boolean q() {
        m();
        return this.f46587c.isNewDevice() && y.l(System.currentTimeMillis()) - j() < 259200000;
    }

    public boolean r() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.isSupportIoTCloud();
        }
        return false;
    }

    public boolean s() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.isTapoProtocolEnergy();
        }
        return false;
    }

    public boolean t() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.isTapoCamera();
        }
        return false;
    }

    public String toString() {
        return "LocalDeviceBean{alIoTDevice=" + this.f46586b + ", homeCacheBean=" + this.f46587c + '}';
    }

    public boolean u() {
        BaseALIoTDevice baseALIoTDevice = this.f46586b;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    public void v(BaseALIoTDevice baseALIoTDevice) {
        this.f46586b = baseALIoTDevice;
    }

    public void w(long j11) {
        m();
        this.f46587c.setFirstDiscoverTime(y.l(j11));
    }

    public void x(HomeCacheBean homeCacheBean) {
        this.f46587c = homeCacheBean;
    }

    public void y(String str) {
        m();
        this.f46587c.setDeviceIdMD5(str);
    }

    public void z(boolean z11) {
        m();
        this.f46587c.setNewDevice(z11);
    }

    public LocalDeviceBean(BaseALIoTDevice baseALIoTDevice) {
        z(true);
        w(System.currentTimeMillis());
        y(baseALIoTDevice.getDeviceIdMD5());
        v(baseALIoTDevice);
    }
}
