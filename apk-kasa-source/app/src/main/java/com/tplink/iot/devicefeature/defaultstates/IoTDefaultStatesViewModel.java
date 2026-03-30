package com.tplink.iot.devicefeature.defaultstates;

import android.app.Application;
import androidx.annotation.StringRes;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTDefaultStatesViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b)\u0010*J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\b\u0010\f\u001a\u00020\tH\u0007R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R'\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0#0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!¨\u0006+"}, d2 = {"Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "v", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "w", "", "p", "t", "q", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "a", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "s", "()Lcom/tplink/libtapoiotnetwork/ThingContext;", "mThingContext", "", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "u", "()Landroidx/databinding/ObservableBoolean;", "isSupportBrightness", "Landroidx/lifecycle/LiveData;", "d", "Lpf0/f;", "r", "()Landroidx/lifecycle/LiveData;", "defaultStatesLiveData", "", "e", "o", "brightnessPresetsLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class IoTDefaultStatesViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ThingContext mThingContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportBrightness;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f defaultStatesLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f brightnessPresetsLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IoTDefaultStatesViewModel(Application application, ThingContext mThingContext) {
        super(application);
        j.h(application, "application");
        j.h(mThingContext, "mThingContext");
        this.mThingContext = mThingContext;
        String deviceIdMD5 = mThingContext.getDeviceIdMD5();
        this.mDeviceIdMD5 = deviceIdMD5 == null ? "" : deviceIdMD5;
        this.isSupportBrightness = new ObservableBoolean(false);
        ALIoTDevice ioTDevice = mThingContext.getIoTDevice();
        if (ioTDevice != null) {
            v(ioTDevice);
        }
        this.defaultStatesLiveData = kotlin.b.b(new IoTDefaultStatesViewModel$defaultStatesLiveData$2(this));
        this.brightnessPresetsLiveData = kotlin.b.b(new yf0.a<LiveData<List<? extends Integer>>>() { // from class: com.tplink.iot.devicefeature.defaultstates.IoTDefaultStatesViewModel$brightnessPresetsLiveData$2
            {
                super(0);
            }

            @Override // yf0.a
            public final LiveData<List<? extends Integer>> invoke() {
                ALIoTDevice ioTDevice2 = this.this$0.getMThingContext().getIoTDevice();
                return ioTDevice2 == null ? new MutableLiveData() : ioTDevice2.isWiFiSwitchDevice() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.this$0.getMThingContext(), WiFiSwitchRepository.class)).Q2() : ioTDevice2.isTapoDimmerPlug() ? ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.this$0.getMThingContext(), DimmerPlugRepository.class)).c2() : new MutableLiveData();
            }
        });
    }

    public final LiveData<List<Integer>> o() {
        return (LiveData) this.brightnessPresetsLiveData.getValue();
    }

    @StringRes
    public final int p() {
        ALIoTDevice ioTDevice = this.mThingContext.getIoTDevice();
        return ioTDevice == null ? R.string.when_turning_on_tips : ioTDevice.isTapoSwitchChildDevice() ? R.string.wifi_dimmer_switch_default_states_instr : ioTDevice.isWiFiSwitchDevice() ? R.string.wifi_switch_default_states_instr : R.string.when_turning_on_tips;
    }

    @StringRes
    public final int q() {
        return R.string.last_on_state;
    }

    public final LiveData<DefaultStatesBean> r() {
        Object value = this.defaultStatesLiveData.getValue();
        j.g(value, "<get-defaultStatesLiveData>(...)");
        return (LiveData) value;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final ThingContext getMThingContext() {
        return this.mThingContext;
    }

    @StringRes
    public final int t() {
        ALIoTDevice ioTDevice = this.mThingContext.getIoTDevice();
        if (ioTDevice == null || !ioTDevice.isTapoSwitchChildDevice()) {
            return R.string.when_power_cuts_off_tips;
        }
        ds.a aVar = ds.a.f74850a;
        String deviceIdMD5 = ioTDevice.getDeviceIdMD5();
        j.g(deviceIdMD5, "alIoTDevice.deviceIdMD5");
        if (aVar.k(deviceIdMD5)) {
            return R.string.ks240_dimmer_switch_when_power_cuts_off_tips;
        }
        String deviceIdMD52 = ioTDevice.getDeviceIdMD5();
        j.g(deviceIdMD52, "alIoTDevice.deviceIdMD5");
        return aVar.l(deviceIdMD52) ? R.string.ks240_ceiling_fan_when_power_cuts_off_tips : R.string.when_power_cuts_off_tips;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final ObservableBoolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }

    public final void v(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        this.isSupportBrightness.set(so.b.a(baseALIoTDevice, EnumIoTComponent.BRIGHTNESS));
    }

    public final void w(DefaultStatesBean defaultStatesBean) {
        ALIoTDevice ioTDevice = this.mThingContext.getIoTDevice();
        if (ioTDevice == null) {
            return;
        }
        if (ioTDevice.isWiFiSwitchDevice()) {
            ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.mThingContext, WiFiSwitchRepository.class)).M3(defaultStatesBean).C();
        } else if (ioTDevice.isTapoDimmerPlug()) {
            ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(this.mThingContext, DimmerPlugRepository.class)).y2(defaultStatesBean).C();
        }
    }
}
