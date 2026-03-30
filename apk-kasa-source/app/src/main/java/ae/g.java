package ae;

import android.text.TextUtils;
import com.tplink.hellotp.model.SmartBulb;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;

/* JADX INFO: compiled from: LightStateViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final LightMode f355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f356g;

    public g(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, LightMode lightMode, Integer num6) {
        this.f350a = num;
        this.f351b = num2;
        this.f352c = num3;
        this.f353d = num4;
        this.f354e = num5;
        this.f355f = lightMode;
        this.f356g = num6;
    }

    public static g a(SmartBulb smartBulb) {
        Integer numValueOf = Integer.valueOf(smartBulb.getLightStatusColorTemp());
        Integer numValueOf2 = Integer.valueOf(smartBulb.getLightStatusHue());
        Integer numValueOf3 = Integer.valueOf(smartBulb.getLightStatusSaturation());
        Integer numValueOf4 = Integer.valueOf(smartBulb.getLightStatusOnOff());
        Integer numValueOf5 = Integer.valueOf(smartBulb.getLightStatusBrightness());
        LightMode lightMode = LightMode.NORMAL;
        String lightStatusMode = smartBulb.getLightStatusMode();
        return new g(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, !TextUtils.isEmpty(lightStatusMode) ? LightMode.fromValue(lightStatusMode) : lightMode);
    }

    public static g b(LightState lightState) {
        return new g(lightState.getColorTemperature(), lightState.getHue(), lightState.getSaturation(), lightState.getRelayState(), lightState.getBrightness(), lightState.getMode(), lightState.getIndex());
    }

    public Integer c() {
        return this.f354e;
    }

    public Integer d() {
        return this.f350a;
    }

    public Integer e() {
        return this.f351b;
    }

    public Integer f() {
        return this.f356g;
    }

    public LightMode g() {
        LightMode lightMode = this.f355f;
        return lightMode == null ? LightMode.NORMAL : lightMode;
    }

    public Integer h() {
        return this.f353d;
    }

    public Integer i() {
        return this.f352c;
    }

    public boolean j() {
        Integer num = this.f353d;
        return num != null && num.intValue() == 1;
    }

    public boolean k() {
        Integer num;
        return g() == LightMode.NORMAL && (num = this.f350a) != null && num.intValue() > 0;
    }

    public g(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, LightMode lightMode) {
        this.f350a = num;
        this.f351b = num2;
        this.f352c = num3;
        this.f353d = num4;
        this.f354e = num5;
        this.f355f = lightMode;
    }
}
