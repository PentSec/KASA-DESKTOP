package com.tplink.iot.viewmodel.iotcommon;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.n0;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import df0.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class IoTSettingAvatarViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumDeviceType f58648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPBaseDeviceContext f58649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f58650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f58651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f58652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f58653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f58654g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceType f58655i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f58656k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final SingleLiveEvent<Integer> f58657o;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            IoTSettingAvatarViewModel.this.f58657o.postValue(0);
            IoTSettingAvatarViewModel.this.f58656k.set(false);
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            IoTSettingAvatarViewModel.this.f58656k.set(false);
            if (n0.d(th2)) {
                n0.f();
            } else {
                IoTSettingAvatarViewModel.this.f58657o.postValue(-1);
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f58660a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f58660a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_HUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f58660a[EnumDeviceType.TAPO_PLUG.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public IoTSettingAvatarViewModel(@NonNull Application application, TPBaseDeviceContext tPBaseDeviceContext) {
        super(application);
        this.f58648a = EnumDeviceType.TAPO_PLUG;
        this.f58652e = false;
        this.f58653f = false;
        this.f58654g = false;
        this.f58655i = DeviceType.UNKNOWN;
        this.f58656k = new ObservableBoolean(false);
        this.f58657o = new SingleLiveEvent<>();
        this.f58649b = tPBaseDeviceContext;
        if (tPBaseDeviceContext.getIoTDevice() != null) {
            this.f58648a = EnumDeviceType.fromType(tPBaseDeviceContext.getIoTDevice().getDeviceType());
            this.f58650c = r.h(tPBaseDeviceContext.getIoTDevice().getDeviceModel());
            this.f58651d = tPBaseDeviceContext.getIoTDevice().getSpecs();
            this.f58652e = tPBaseDeviceContext.getIoTDevice().isSubDevice();
            this.f58654g = tPBaseDeviceContext.getIoTDevice().isTapoSensor();
            this.f58653f = tPBaseDeviceContext.getIoTDevice().isSmartButton();
            this.f58655i = DeviceType.getDeviceTypeFrom(tPBaseDeviceContext.getIoTDevice());
        }
    }

    private ze0.a A(TPCameraDeviceContext tPCameraDeviceContext, String str) {
        return tPCameraDeviceContext.getIoTDevice() != null && tPCameraDeviceContext.getIoTDevice().isCameraHub() ? ((CameraHubSettingRepository) d.b(tPCameraDeviceContext, CameraHubSettingRepository.class)).W0(str) : ((CameraSettingRepository) d.e(tPCameraDeviceContext.getDeviceIdMD5(), CameraSettingRepository.class)).G1(str).b0();
    }

    private ze0.a B(ThingContext thingContext, String str) {
        ThingBaseRepository thingBaseRepositoryH = c30.b.h(thingContext);
        return thingBaseRepositoryH instanceof AbstractThingRepository ? ((AbstractThingRepository) thingBaseRepositoryH).setAvatar(str) : thingBaseRepositoryH instanceof AbstractSubThingRepository ? ((AbstractSubThingRepository) thingBaseRepositoryH).setAvatar(str) : ze0.a.p(new Throwable("Null Device Repository"));
    }

    @Nullable
    public String p() {
        TPBaseDeviceContext tPBaseDeviceContext = this.f58649b;
        if (!(tPBaseDeviceContext instanceof ThingContext)) {
            return (!(tPBaseDeviceContext instanceof TPCameraDeviceContext) || tPBaseDeviceContext.getIoTDevice() == null) ? "" : this.f58649b.getIoTDevice().getDeviceIcon();
        }
        ThingBaseRepository thingBaseRepositoryH = c30.b.h((ThingContext) tPBaseDeviceContext);
        LocalIoTBaseDevice value = thingBaseRepositoryH instanceof AbstractThingRepository ? ((AbstractThingRepository) thingBaseRepositoryH).getDeviceInfoLiveData().getValue() : thingBaseRepositoryH instanceof AbstractSubThingRepository ? ((AbstractSubThingRepository) thingBaseRepositoryH).getDeviceInfoLiveData().getValue() : null;
        return value != null ? value.getAvatar() : "";
    }

    public List<String> q() {
        ArrayList arrayList = new ArrayList();
        EnumDeviceType enumDeviceType = this.f58648a;
        if (enumDeviceType != null) {
            int i11 = 0;
            switch (c.f58660a[enumDeviceType.ordinal()]) {
                case 1:
                    if (jr.b.i(this.f58650c)) {
                        EnumLightStripAvatarType[] enumLightStripAvatarTypeArrValues = EnumLightStripAvatarType.values();
                        int length = enumLightStripAvatarTypeArrValues.length;
                        while (i11 < length) {
                            arrayList.add(enumLightStripAvatarTypeArrValues[i11].getValue());
                            i11++;
                        }
                    } else {
                        EnumBulbAvatarType[] enumBulbAvatarTypeArrValues = EnumBulbAvatarType.values();
                        int length2 = enumBulbAvatarTypeArrValues.length;
                        while (i11 < length2) {
                            arrayList.add(enumBulbAvatarTypeArrValues[i11].getName());
                            i11++;
                        }
                    }
                    break;
                case 2:
                    if (this.f58649b.getIoTDevice() != null && this.f58649b.getIoTDevice().isCameraHub()) {
                        i11 = 1;
                    }
                    if (i11 != 0) {
                        arrayList.addAll(EnumHubAvatarType.getCameraHubAvatarNames());
                    } else {
                        arrayList.addAll(EnumHubAvatarType.getIoTHubAvatarNames());
                    }
                    break;
                case 3:
                    arrayList.addAll(EnumKasaHubAvatarType.getKasaIoTHubAvatarNames());
                    break;
                case 4:
                    if (a0.v(this.f58650c)) {
                        arrayList.addAll(EnumSubGCommonAvatarType.getContactSensorAvatarValues());
                    } else if (a0.t(this.f58650c)) {
                        arrayList.addAll(EnumSubGCommonAvatarType.getButtonAvatarValues());
                    } else if (a0.z(this.f58650c)) {
                        if (this.f58650c.startsWith("T310")) {
                            arrayList.addAll(EnumSubGCommonAvatarType.getTempHmdtSensorT310AvatarValues());
                        } else if (this.f58650c.startsWith("T315")) {
                            arrayList.addAll(EnumSubGCommonAvatarType.getTempHmdtSensorT315AvatarValues());
                        }
                    } else if (a0.C(this.f58650c)) {
                        arrayList.addAll(EnumSubGCommonAvatarType.getWaterLeakSensorAvatarValues());
                    } else {
                        arrayList.addAll(EnumSubGCommonAvatarType.getMotionSensorAvatarValues());
                    }
                    break;
                case 5:
                case 6:
                    if (com.tplink.iot.devices.wifiswitch.utils.a.i(this.f58650c)) {
                        arrayList.addAll(com.tplink.iot.devices.wifiswitch.utils.a.f(so.a.h(this.f58649b.getDeviceIdMD5(), EnumIoTComponent.FAN_CONTROL)));
                    } else if (com.tplink.iot.devices.wifiswitch.utils.a.l(this.f58650c)) {
                        arrayList.addAll(com.tplink.iot.devices.wifiswitch.utils.a.d(this.f58650c));
                    } else if ("S210".equals(this.f58650c)) {
                        arrayList.addAll(EnumSwitchAvatarType.getS210AvatarValues());
                    } else {
                        arrayList.addAll(EnumSwitchAvatarType.getS220AvatarValues());
                    }
                    break;
                case 7:
                    if (tr.a.t(this.f58650c)) {
                        arrayList.addAll(EnumSubGCommonAvatarType.getTRVAvatarValues());
                    }
                    break;
                case 8:
                    arrayList.addAll(EnumKasaTRVAvatarType.getKasaTRVAvatarValues());
                    break;
                case 9:
                    if (wq.c.e(this.f58650c)) {
                        arrayList.addAll(wq.c.c(this.f58650c));
                        break;
                    }
                default:
                    for (EnumIoTAvatarType enumIoTAvatarType : EnumIoTAvatarType.getCommonPlugAvatarValues()) {
                        if (!so.a.c(this.f58649b.getDeviceIdMD5()) || n0.e(enumIoTAvatarType)) {
                            arrayList.add(enumIoTAvatarType.getName());
                        }
                    }
                    break;
            }
        }
        return arrayList;
    }

    @Nullable
    public String r() {
        return this.f58650c;
    }

    public EnumDeviceType s() {
        return this.f58648a;
    }

    public DeviceType t() {
        return this.f58655i;
    }

    public SingleLiveEvent<Integer> u() {
        return this.f58657o;
    }

    @Nullable
    public String v() {
        return this.f58651d;
    }

    public boolean w() {
        return this.f58653f;
    }

    public boolean y() {
        return this.f58654g;
    }

    @SuppressLint({"CheckResult"})
    public void z(String str) {
        this.f58656k.set(true);
        TPBaseDeviceContext tPBaseDeviceContext = this.f58649b;
        (tPBaseDeviceContext instanceof ThingContext ? B((ThingContext) tPBaseDeviceContext, str) : tPBaseDeviceContext instanceof TPCameraDeviceContext ? A((TPCameraDeviceContext) tPBaseDeviceContext, str) : ze0.a.p(new Throwable("Unknown device context."))).u(bf0.a.a()).E(new a(), new b());
    }
}
