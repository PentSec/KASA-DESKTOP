package com.tplink.iot.viewmodel.smart;

import ae.f;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingService;
import com.tplink.iot.viewmodel.iothub.c;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libkasaapi.repository.KasaDeviceRepository;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.BulbPresetDefine;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import df0.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import qb0.a;
import xc0.b;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceTaskViewModel extends AndroidViewModel {
    private boolean A;
    private boolean B;
    private boolean H;
    private boolean I;
    private boolean L;
    private boolean M;
    private final TPBaseDeviceContext<?> P;
    private final boolean Q;

    @Nullable
    private ThingModel W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediatorLiveData<List<Integer>> f62228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediatorLiveData<List<LightStateBean>> f62229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediatorLiveData<List<LightStateBean>> f62230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MutableLiveData<List<LightState>> f62231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private BulbRepository f62232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KasaDeviceRepository f62233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private KasaProviderRepository f62234g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private LightStripRepository f62235i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private WiFiSwitchRepository f62236k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private DimmerPlugRepository f62237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ThingCloudRepository f62238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f62239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f62240r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f62241s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f62242v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f62243w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f62244x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f62245y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f62246z;

    public DeviceTaskViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f62228a = new MediatorLiveData<>();
        this.f62229b = new MediatorLiveData<>();
        this.f62230c = new MediatorLiveData<>();
        this.f62231d = new MutableLiveData<>();
        this.f62239q = false;
        this.f62240r = false;
        this.f62241s = false;
        this.f62242v = false;
        this.f62243w = false;
        this.f62244x = false;
        this.f62245y = false;
        this.f62246z = false;
        this.A = false;
        this.B = false;
        this.H = false;
        this.I = false;
        this.L = false;
        this.M = false;
        this.P = thingContext;
        this.Q = false;
        D();
        F(thingContext);
    }

    private void C(GetPreferredStateResponse getPreferredStateResponse) {
        boolean zI;
        boolean zG;
        a.q("Smart", "handleKasaPreferredStateResponse: " + b.k(getPreferredStateResponse));
        if (this.P.getIoTDevice() instanceof ALKasaDevice) {
            DeviceContextImpl localIoTDevice = ((ALKasaDevice) this.P.getIoTDevice()).getLocalIoTDevice();
            zI = I(this.P.getIoTDevice());
            zG = x10.a.g(localIoTDevice.getModel());
        } else {
            zI = false;
            zG = false;
        }
        if (getPreferredStateResponse.getPreferredStates() != null) {
            if (zG) {
                a0(getPreferredStateResponse);
            } else if (zI) {
                Z(getPreferredStateResponse);
            } else {
                Y(getPreferredStateResponse);
            }
        }
    }

    private void D() {
        this.f62238p = (ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class);
        ThingModel thingModel = getThingModel();
        this.W = thingModel;
        if (thingModel != null && thingModel.getProperties() != null) {
            this.f62240r = thingModel.getThingProperty("on") != null;
            this.f62241s = thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS) != null;
            this.f62244x = thingModel.getThingProperty("lighting_effect") != null;
            this.f62242v = thingModel.getThingProperty("speed_level") != null;
            this.f62243w = thingModel.getThingProperty("sleep_mode") != null;
        }
        HashMap map = new HashMap();
        if (thingModel != null && thingModel.getServices() != null) {
            Iterator<ThingService> it = thingModel.getServices().iterator();
            while (it.hasNext()) {
                map.put(it.next().getId(), Boolean.TRUE);
            }
            this.f62245y = map.containsKey("reverseStatus");
            this.f62246z = map.containsKey("increaseBrightness");
            this.A = map.containsKey("decreaseBrightness");
            this.B = map.containsKey("increaseCCT");
            this.H = map.containsKey("decreaseCCT");
            this.I = map.containsKey("randomColor");
            this.L = map.containsKey("increaseLevel");
            this.M = map.containsKey("decreaseLevel");
        }
        a.q("Smart", "ThingModel of " + this.P.getDeviceId() + SSLClient.WHITE_SPACE + b.k(thingModel));
    }

    private void E(KasaDeviceContext kasaDeviceContext) {
        if ((kasaDeviceContext.getIoTDevice() != null && H(kasaDeviceContext.getIoTDevice())) || this.f62241s) {
            this.f62233f = (KasaDeviceRepository) d.a(kasaDeviceContext, KasaDeviceRepository.class);
            this.f62234g = (KasaProviderRepository) d.a(kasaDeviceContext, KasaProviderRepository.class);
            this.f62239q = td0.b.s(kasaDeviceContext.getIoTDevice().getDeviceContext());
        }
    }

    private void F(ThingContext thingContext) {
        if (thingContext.getIoTDevice() != null) {
            if (thingContext.getIoTDevice().isTapoBulb()) {
                if (thingContext.getIoTDevice().isTapoLightStrip()) {
                    LightStripRepository lightStripRepository = (LightStripRepository) d.c(thingContext, LightStripRepository.class);
                    this.f62235i = lightStripRepository;
                    MediatorLiveData<List<LightStateBean>> mediatorLiveData = this.f62230c;
                    LiveData<List<LightStateBean>> liveDataF2 = lightStripRepository.F2();
                    MediatorLiveData<List<LightStateBean>> mediatorLiveData2 = this.f62230c;
                    Objects.requireNonNull(mediatorLiveData2);
                    mediatorLiveData.addSource(liveDataF2, new c(mediatorLiveData2));
                } else {
                    BulbRepository bulbRepository = (BulbRepository) d.c(thingContext, BulbRepository.class);
                    this.f62232e = bulbRepository;
                    MediatorLiveData<List<Integer>> mediatorLiveData3 = this.f62228a;
                    LiveData<List<Integer>> liveDataX1 = bulbRepository.X1();
                    MediatorLiveData<List<Integer>> mediatorLiveData4 = this.f62228a;
                    Objects.requireNonNull(mediatorLiveData4);
                    mediatorLiveData3.addSource(liveDataX1, new c(mediatorLiveData4));
                    MediatorLiveData<List<LightStateBean>> mediatorLiveData5 = this.f62229b;
                    LiveData liveDataZ1 = this.f62232e.Z1();
                    MediatorLiveData<List<LightStateBean>> mediatorLiveData6 = this.f62229b;
                    Objects.requireNonNull(mediatorLiveData6);
                    mediatorLiveData5.addSource(liveDataZ1, new c(mediatorLiveData6));
                }
            } else if (thingContext.getIoTDevice().isWiFiSwitchDevice()) {
                WiFiSwitchRepository wiFiSwitchRepository = (WiFiSwitchRepository) d.c(thingContext, WiFiSwitchRepository.class);
                this.f62236k = wiFiSwitchRepository;
                MediatorLiveData<List<Integer>> mediatorLiveData7 = this.f62228a;
                LiveData<List<Integer>> liveDataQ2 = wiFiSwitchRepository.Q2();
                MediatorLiveData<List<Integer>> mediatorLiveData8 = this.f62228a;
                Objects.requireNonNull(mediatorLiveData8);
                mediatorLiveData7.addSource(liveDataQ2, new c(mediatorLiveData8));
            } else if (thingContext.getIoTDevice().isTapoDimmerPlug()) {
                DimmerPlugRepository dimmerPlugRepository = (DimmerPlugRepository) d.c(thingContext, DimmerPlugRepository.class);
                this.f62237o = dimmerPlugRepository;
                MediatorLiveData<List<Integer>> mediatorLiveData9 = this.f62228a;
                LiveData<List<Integer>> liveDataC2 = dimmerPlugRepository.c2();
                MediatorLiveData<List<Integer>> mediatorLiveData10 = this.f62228a;
                Objects.requireNonNull(mediatorLiveData10);
                mediatorLiveData9.addSource(liveDataC2, new c(mediatorLiveData10));
            }
            if (thingContext.getIoTDevice().getLocalIoTDevice() != null) {
                this.f62239q = thingContext.getIoTDevice().getLocalIoTDevice().isSupportComponent(EnumIoTComponent.AUTO_LIGHT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(List list) throws Exception {
        GetPreferredStateResponse getPreferredStateResponse = new GetPreferredStateResponse();
        getPreferredStateResponse.setPreferredStates(list);
        C(getPreferredStateResponse);
    }

    private void Y(@NonNull GetPreferredStateResponse getPreferredStateResponse) {
        ArrayList arrayList = new ArrayList();
        for (LightState lightState : getPreferredStateResponse.getPreferredStates()) {
            if (lightState.getBrightness() != null) {
                arrayList.add(Integer.valueOf(lightState.getBrightness().intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(Arrays.asList(BulbPresetDefine.DEFAULT_BRIGHTNESS_PRESETS));
        }
        this.f62228a.postValue(arrayList);
    }

    private void Z(@NonNull GetPreferredStateResponse getPreferredStateResponse) {
        ArrayList arrayList = new ArrayList();
        Iterator<LightState> it = getPreferredStateResponse.getPreferredStates().iterator();
        while (it.hasNext()) {
            arrayList.add(r(it.next()));
        }
        this.f62229b.postValue(arrayList);
    }

    private void a0(@NonNull GetPreferredStateResponse getPreferredStateResponse) {
        ArrayList arrayList = new ArrayList();
        for (LightState lightState : getPreferredStateResponse.getPreferredStates()) {
            if (lightState.getMode() == LightMode.NORMAL) {
                arrayList.add(r(lightState));
            } else if (lightState.getMode() == LightMode.LIGHTING_EFFECT) {
                arrayList.add(tc.a.b(lightState));
            }
        }
        this.f62230c.postValue(arrayList);
        this.f62231d.postValue(getPreferredStateResponse.getPreferredStates());
    }

    private ThingModel getThingModel() {
        TPBaseDeviceContext<?> tPBaseDeviceContext = this.P;
        if (tPBaseDeviceContext == null) {
            return null;
        }
        if (tPBaseDeviceContext.getThingModel() != null) {
            return this.P.getThingModel();
        }
        String thingModelId = this.P.getThingModelId();
        ThingCloudRepository thingCloudRepository = this.f62238p;
        if (thingCloudRepository != null) {
            return thingCloudRepository.x0(thingModelId);
        }
        return null;
    }

    private LightStateBean r(LightState lightState) {
        LightStateBean lightStateBean = new LightStateBean(true);
        if (lightState.getHue() != null) {
            lightStateBean.setHue(lightState.getHue().intValue());
        }
        if (lightState.getSaturation() != null) {
            lightStateBean.setSaturation(lightState.getSaturation().intValue());
        }
        if (lightState.getBrightness() != null) {
            lightStateBean.setBrightness(lightState.getBrightness().intValue());
        }
        if (lightState.getColorTemperature() != null) {
            lightStateBean.setColorTemp(lightState.getColorTemperature().intValue());
        }
        return lightStateBean;
    }

    public void A() {
        List<LightState> listR;
        LightStripRepository lightStripRepository = this.f62235i;
        if (lightStripRepository != null) {
            lightStripRepository.I2().L0();
        }
        BulbRepository bulbRepository = this.f62232e;
        if (bulbRepository != null) {
            bulbRepository.Y1().L0();
        }
        WiFiSwitchRepository wiFiSwitchRepository = this.f62236k;
        if (wiFiSwitchRepository != null) {
            wiFiSwitchRepository.R2().L0();
        }
        DimmerPlugRepository dimmerPlugRepository = this.f62237o;
        if (dimmerPlugRepository != null) {
            dimmerPlugRepository.d2().L0();
        }
        KasaDeviceRepository kasaDeviceRepository = this.f62233f;
        if (kasaDeviceRepository != null) {
            if (kasaDeviceRepository.getIoTDeviceContext() != null && (listR = f.r(this.f62233f.getIoTDeviceContext().getIoTDevice().getDeviceContext())) != null && !listR.isEmpty()) {
                a.q("Smart", "Get Kasa Light Presets from device: " + b.k(listR));
                GetPreferredStateResponse getPreferredStateResponse = new GetPreferredStateResponse();
                getPreferredStateResponse.setPreferredStates(listR);
                C(getPreferredStateResponse);
            }
            this.f62234g.b0(this.f62233f.r(), false).G(new g() { // from class: cz.n
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f74095a.X((List) obj);
                }
            }).L0();
        }
    }

    @Nullable
    public List<String> B() {
        ThingProperty thingProperty;
        ThingModel thingModel = this.W;
        if (thingModel == null || (thingProperty = thingModel.getThingProperty("auto_mode")) == null || thingProperty.getSpecs() == null) {
            return null;
        }
        return thingProperty.getSpecs().getValues();
    }

    public boolean G() {
        return this.P.getIoTDevice() != null && this.P.getIoTDevice().isOnline();
    }

    public boolean H(@NonNull ALKasaDevice aLKasaDevice) {
        return aLKasaDevice.isKasaBulb() || com.tplink.libkasanetwork.bean.a.b(aLKasaDevice);
    }

    public boolean I(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALKasaDevice) {
            return td0.b.l(((ALKasaDevice) baseALIoTDevice).getDeviceContext(), Arrays.asList("traits.devices.ColorSpectrum"));
        }
        return false;
    }

    public boolean J() {
        return this.Q;
    }

    public boolean K() {
        if (this.Q && (this.P.getIoTDevice() instanceof ALKasaDevice)) {
            return x10.a.g(((ALKasaDevice) this.P.getIoTDevice()).getDeviceContext().getModel());
        }
        return false;
    }

    public boolean L() {
        return this.f62239q;
    }

    public boolean M() {
        return this.f62241s;
    }

    public boolean N() {
        return this.f62240r;
    }

    public boolean O() {
        return this.f62242v;
    }

    public boolean P() {
        return this.A;
    }

    public boolean Q() {
        if (td0.b.P(w())) {
            return false;
        }
        return this.H;
    }

    public boolean R() {
        return this.M;
    }

    public boolean S() {
        return this.f62246z;
    }

    public boolean T() {
        if (td0.b.P(w())) {
            return false;
        }
        return this.B;
    }

    public boolean U() {
        return this.L;
    }

    public boolean V() {
        return this.I;
    }

    public boolean W() {
        return this.f62245y;
    }

    public boolean p() {
        return !this.Q;
    }

    public boolean q() {
        return !this.Q;
    }

    public String s() {
        LightStripRepository lightStripRepository = this.f62235i;
        if (lightStripRepository != null) {
            return lightStripRepository.z2();
        }
        BulbRepository bulbRepository = this.f62232e;
        if (bulbRepository != null) {
            return bulbRepository.W1();
        }
        return null;
    }

    public MediatorLiveData<List<Integer>> t() {
        return this.f62228a;
    }

    public MediatorLiveData<List<LightStateBean>> u() {
        return this.f62229b;
    }

    @Nullable
    public int[] v() {
        ThingProperty thingProperty;
        ThingModel thingModel = this.W;
        if (thingModel == null || (thingProperty = thingModel.getThingProperty("color_temp")) == null || thingProperty.getSpecs() == null) {
            return null;
        }
        int min = (int) thingProperty.getSpecs().getMin();
        int max = (int) thingProperty.getSpecs().getMax();
        return min <= max ? new int[]{min, max} : new int[]{max, min};
    }

    @Nullable
    public DeviceContext w() {
        BaseALIoTDevice ioTDevice = this.P.getIoTDevice();
        if (ioTDevice instanceof ALKasaDevice) {
            return ((ALKasaDevice) ioTDevice).getDeviceContext();
        }
        return null;
    }

    public MutableLiveData<List<LightState>> y() {
        return this.f62231d;
    }

    public MediatorLiveData<List<LightStateBean>> z() {
        return this.f62230c;
    }

    public DeviceTaskViewModel(@NonNull Application application, KasaDeviceContext kasaDeviceContext) {
        super(application);
        this.f62228a = new MediatorLiveData<>();
        this.f62229b = new MediatorLiveData<>();
        this.f62230c = new MediatorLiveData<>();
        this.f62231d = new MutableLiveData<>();
        this.f62239q = false;
        this.f62240r = false;
        this.f62241s = false;
        this.f62242v = false;
        this.f62243w = false;
        this.f62244x = false;
        this.f62245y = false;
        this.f62246z = false;
        this.A = false;
        this.B = false;
        this.H = false;
        this.I = false;
        this.L = false;
        this.M = false;
        this.P = kasaDeviceContext;
        this.Q = true;
        D();
        E(kasaDeviceContext);
    }
}
