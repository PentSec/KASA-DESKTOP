package com.tplink.iot.viewmodel.iotcommon;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.n0;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import df0.g;

/* JADX INFO: loaded from: classes5.dex */
public class IoTSettingNameViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SingleLiveEvent<Integer> f58661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPBaseDeviceContext f58662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EnumDeviceType f58663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f58664d;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            IoTSettingNameViewModel.this.f58661a.postValue(0);
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                n0.f();
            } else {
                IoTSettingNameViewModel.this.f58661a.postValue(-1);
            }
        }
    }

    public IoTSettingNameViewModel(@NonNull Application application, TPBaseDeviceContext tPBaseDeviceContext) {
        super(application);
        this.f58661a = new SingleLiveEvent<>();
        this.f58663c = EnumDeviceType.TAPO_PLUG;
        this.f58662b = tPBaseDeviceContext;
        if (tPBaseDeviceContext != null && tPBaseDeviceContext.getIoTDevice() != null) {
            this.f58663c = EnumDeviceType.fromType(tPBaseDeviceContext.getIoTDevice().getDeviceType());
        }
        this.f58664d = tPBaseDeviceContext instanceof TPCameraDeviceContext ? 32 : 64;
    }

    private String t() {
        return (this.f58662b.getIoTDevice() == null || this.f58662b.getIoTDevice().getDeviceName() == null) ? "" : this.f58662b.getIoTDevice().getDeviceName();
    }

    private ze0.a y(TPCameraDeviceContext tPCameraDeviceContext, String str) {
        return tPCameraDeviceContext.getIoTDevice() != null && tPCameraDeviceContext.getIoTDevice().isCameraHub() ? ((CameraHubSettingRepository) d.b(tPCameraDeviceContext, CameraHubSettingRepository.class)).Z0(str) : ((CameraSettingRepository) d.e(tPCameraDeviceContext.getDeviceIdMD5(), CameraSettingRepository.class)).H1(str).b0();
    }

    private ze0.a z(ThingContext thingContext, String str) {
        ThingBaseRepository thingBaseRepositoryH = c30.b.h(thingContext);
        return thingBaseRepositoryH instanceof AbstractThingRepository ? ((AbstractThingRepository) thingBaseRepositoryH).setNickname(str) : thingBaseRepositoryH instanceof AbstractSubThingRepository ? ((AbstractSubThingRepository) thingBaseRepositoryH).setNickname(str) : ze0.a.p(new Throwable("Null Device Repository"));
    }

    @SuppressLint({"CheckResult"})
    public void A(String str) {
        TPBaseDeviceContext tPBaseDeviceContext = this.f58662b;
        (tPBaseDeviceContext instanceof ThingContext ? z((ThingContext) tPBaseDeviceContext, str) : tPBaseDeviceContext instanceof TPCameraDeviceContext ? y((TPCameraDeviceContext) tPBaseDeviceContext, str) : ze0.a.p(new Throwable("Unknown device context."))).u(bf0.a.a()).E(new a(), new b());
    }

    public int p(String str) {
        return this.f58662b.getIoTDevice().isTapoProtocolSwitch() ? pr.a.e(EnumSwitchAvatarType.fromString(str), this.f58662b.getIoTDevice().getDeviceModel()) : this.f58662b.getIoTDevice().isTapoPowerStrip() ? z.f(str, this.f58662b.getIoTDevice().getDeviceModel(), this.f58662b.getIoTDevice().getSpecs(), this.f58662b.getIoTDevice().isBulb(), false) : this.f58662b.getIoTDevice().isTapoSensor() ? a0.k(this.f58662b.getIoTDevice().getDeviceIcon(), this.f58662b.getIoTDevice().getDeviceModel(), this.f58662b.getIoTDevice().getSpecs()) : R.drawable.icon_p105_us_2;
    }

    public String q(Context context) {
        EnumDeviceType enumDeviceType = this.f58663c;
        return enumDeviceType != null ? q.h(context, enumDeviceType.getDeviceType(), t(), s()) : "";
    }

    public int r() {
        return (this.f58662b.getIoTDevice() == null || this.f58662b.getIoTDevice().getDeviceIcon() == null || this.f58662b.getIoTDevice().getDeviceModel() == null) ? R.mipmap.iot_switch_s210_48 : this.f58662b.getIoTDevice().isTapoProtocolSwitch() ? pr.a.e(EnumSwitchAvatarType.fromString(this.f58662b.getIoTDevice().getDeviceIcon()), this.f58662b.getIoTDevice().getDeviceModel()) : this.f58662b.getIoTDevice().isTapoPowerStrip() ? z.e(this.f58662b.getIoTDevice()) : this.f58662b.getIoTDevice().isTapoSensor() ? a0.k(this.f58662b.getIoTDevice().getDeviceIcon(), this.f58662b.getIoTDevice().getDeviceModel(), this.f58662b.getIoTDevice().getSpecs()) : R.mipmap.iot_switch_s210_48;
    }

    public String s() {
        return (this.f58662b.getIoTDevice() == null || this.f58662b.getIoTDevice().getDeviceModel() == null) ? "" : this.f58662b.getIoTDevice().getDeviceModel();
    }

    public String u() {
        return (this.f58662b.getIoTDevice() == null || this.f58662b.getIoTDevice().getSpecs() == null) ? "" : this.f58662b.getIoTDevice().getSpecs();
    }

    public int v() {
        return this.f58664d;
    }

    public String w() {
        return t();
    }
}
