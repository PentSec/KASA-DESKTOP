package com.tplink.libtapoiotapi.repository.parent;

import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleLightEffect;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.params.BulbDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.bulb.result.BulbDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightEffectEnableBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.OnOffGraduallyBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.params.RulePageParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.LightEffectRuleResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BulbRepository extends AbstractThingRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<BrightnessPresetsBean> f67487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData<List<LightStateBean>> f67488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<OnOffGraduallyBean> f67489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f67490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<List<ThingRuleLightEffect>> f67491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, ThingRuleLightEffect> f67492f;

    class a implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ OnOffGraduallyBean f67493a;

        a(OnOffGraduallyBean onOffGraduallyBean) {
            this.f67493a = onOffGraduallyBean;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BulbRepository.this.f67489c.postValue(new OnOffGraduallyBean(!this.f67493a.isEnable()));
        }
    }

    class b implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ OnOffGraduallyBean f67495a;

        b(OnOffGraduallyBean onOffGraduallyBean) {
            this.f67495a = onOffGraduallyBean;
        }

        @Override // df0.a
        public void run() throws Exception {
            BulbRepository.this.f67489c.postValue(this.f67495a);
        }
    }

    class c implements Function<LocalIoTBaseDevice, IoTBulbDevice> {
        c() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTBulbDevice apply(LocalIoTBaseDevice localIoTBaseDevice) {
            if (localIoTBaseDevice instanceof IoTBulbDevice) {
                return (IoTBulbDevice) localIoTBaseDevice;
            }
            return null;
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            LocalIoTBaseDevice localIoTBaseDevice = (LocalIoTBaseDevice) ((ThingBaseRepository) BulbRepository.this).mDeviceInfoLiveData.getValue();
            if (localIoTBaseDevice instanceof IoTBulbDevice) {
                ((IoTBulbDevice) localIoTBaseDevice).setAutoMode(BulbRepository.this.f67490d);
            }
        }
    }

    class e implements df0.l<Throwable, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AutoLightBean f67499a;

        e(AutoLightBean autoLightBean) {
            this.f67499a = autoLightBean;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(Throwable th2) throws Exception {
            return BulbRepository.this.tryRemote(th2) ? BulbRepository.this.setDeviceShadow(new BulbDeviceInfoParams(this.f67499a)) : ze0.a.p(th2);
        }
    }

    class f implements df0.g<AutoLightBean> {
        f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(AutoLightBean autoLightBean) throws Exception {
            LocalIoTBaseDevice localIoTBaseDevice = (LocalIoTBaseDevice) ((ThingBaseRepository) BulbRepository.this).mDeviceInfoLiveData.getValue();
            if (localIoTBaseDevice instanceof IoTBulbDevice) {
                ((IoTBulbDevice) localIoTBaseDevice).setAutoMode(autoLightBean.getMode());
            }
        }
    }

    class g implements df0.g<BrightnessPresetsBean> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BrightnessPresetsBean brightnessPresetsBean) throws Exception {
            BulbRepository.this.f67487a.postValue(brightnessPresetsBean);
        }
    }

    class h implements df0.l<com.google.gson.h, BrightnessPresetsBean> {
        h() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BrightnessPresetsBean apply(com.google.gson.h hVar) throws Exception {
            return (BrightnessPresetsBean) xc0.b.a(hVar, BrightnessPresetsBean.class);
        }
    }

    class i implements df0.l<Throwable, ze0.t<? extends Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EditPresetRule f67504a;

        i(EditPresetRule editPresetRule) {
            this.f67504a = editPresetRule;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<? extends Boolean> apply(Throwable th2) throws Exception {
            if (!BulbRepository.this.tryRemote(th2)) {
                return ze0.q.L(th2);
            }
            BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f67504a.getState());
            presetBean.setStates(arrayList);
            BulbRepository.this.updatePresets(Integer.valueOf(this.f67504a.getIndex()), presetBean).C();
            return ze0.q.h0(Boolean.TRUE);
        }
    }

    class j implements df0.a {
        j() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // df0.a
        public void run() throws Exception {
            if (BulbRepository.this.f67487a.getValue() != 0) {
                BrightnessPresetsBean brightnessPresetsBean = (BrightnessPresetsBean) BulbRepository.this.f67487a.getValue();
                brightnessPresetsBean.setSet(true);
                BulbRepository.this.f67487a.postValue(brightnessPresetsBean);
            }
        }
    }

    class k implements df0.g<OnOffGraduallyBean> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(OnOffGraduallyBean onOffGraduallyBean) throws Exception {
            BulbRepository.this.f67489c.postValue(onOffGraduallyBean);
        }
    }

    public BulbRepository(ThingContext thingContext) {
        super(thingContext, IoTBulbDevice.class, BulbDeviceRunningInfoResult.class);
        this.f67487a = new MutableLiveData<>();
        this.f67488b = new MutableLiveData<>();
        this.f67489c = new MutableLiveData<>();
        this.f67491e = new MutableLiveData<>();
        this.f67492f = new LinkedHashMap();
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof IoTBulbDevice)) {
            this.mDeviceInfoLiveData.postValue(new IoTBulbDevice());
        } else {
            this.mDeviceInfoLiveData.postValue((IoTBulbDevice) ioTDevice.getLocalIoTDevice());
        }
    }

    private void E2() {
        ThingShadow thingShadow;
        Map<String, Object> desired;
        ThingModel thingModel = ((ThingContext) this.mThingContext).getThingModel();
        if (thingModel == null || thingModel.getThingProperty("on") == null || (thingShadow = ((ThingContext) this.mThingContext).getThingShadow()) == null || thingShadow.getState() == null || thingShadow.getState().getDesired() == null || (desired = thingShadow.getState().getDesired()) == null) {
            return;
        }
        desired.put("on", Boolean.TRUE);
    }

    private void Q1() {
        ThingShadow thingShadow;
        Map<String, Object> desired;
        ThingModel thingModel = ((ThingContext) this.mThingContext).getThingModel();
        if (thingModel == null || thingModel.getThingProperty("dynamic_light_effect_enable") == null || (thingShadow = ((ThingContext) this.mThingContext).getThingShadow()) == null || thingShadow.getState() == null || thingShadow.getState().getDesired() == null || (desired = thingShadow.getState().getDesired()) == null) {
            return;
        }
        desired.put("dynamic_light_effect_enable", Boolean.FALSE);
    }

    private ze0.q<List<ThingRuleLightEffect>> T1(final RulePageParams rulePageParams) {
        final ArrayList arrayList = new ArrayList();
        return e2(rulePageParams).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.t2
            @Override // df0.l
            public final Object apply(Object obj) {
                return BulbRepository.l2(arrayList, rulePageParams, (ThingRuleListResult) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.u2
            @Override // df0.n
            public final boolean test(Object obj) {
                return BulbRepository.m2((Throwable) obj);
            }
        });
    }

    private ze0.q<LightEffectRuleResult> d2(RulePageParams rulePageParams) {
        return postRequest("get_dynamic_light_effect_rules", rulePageParams, LightEffectRuleResult.class);
    }

    private ze0.q<ThingRuleListResult<ThingRuleLightEffect>> e2(final RulePageParams rulePageParams) {
        return ze0.q.h0(rulePageParams).P(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.o2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67804a.s2(rulePageParams, (RulePageParams) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j2(ThingRuleLightEffect thingRuleLightEffect, ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        this.f67492f.put(thingRuleLightEffect.getId(), thingRuleLightEffect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t k2(ThingRuleLightEffect thingRuleLightEffect, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.n1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), thingRuleLightEffect.getId(), thingRuleLightEffect) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List l2(List list, RulePageParams rulePageParams, ThingRuleListResult thingRuleListResult) throws Exception {
        if (thingRuleListResult == null) {
            throw new IoTException(-1, "");
        }
        int sum = thingRuleListResult.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List ruleList = thingRuleListResult.getRuleList();
        if (ruleList != null && !ruleList.isEmpty()) {
            list.addAll(ruleList);
        }
        if (list.size() >= sum) {
            return list;
        }
        rulePageParams.setStartIndex(list.size());
        throw new CloudException(-2, "retry_get_data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean m2(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (-2 == cloudException.getErrCode() && "retry_get_data".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List n2(List list, RulePageParams rulePageParams, LightEffectRuleResult lightEffectRuleResult) throws Exception {
        if (lightEffectRuleResult == null) {
            throw new IoTException(-1, "");
        }
        int sum = lightEffectRuleResult.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        if (list.size() >= sum) {
            return list;
        }
        List<ThingRuleLightEffect> ruleList = lightEffectRuleResult.getRuleList();
        if (ruleList != null && !ruleList.isEmpty()) {
            list.addAll(ruleList);
        }
        if (list.size() >= sum) {
            return list;
        }
        rulePageParams.setStartIndex(list.size());
        throw new CloudException(-2, "retry_get_data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean o2(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (-2 == cloudException.getErrCode() && "retry_get_data".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List p2(BrightnessPresetsBean brightnessPresetsBean) {
        List<LightStateBean> listB = g80.b.b(brightnessPresetsBean);
        this.f67488b.postValue(listB);
        return listB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t q2(Throwable th2) throws Exception {
        return tryRemote(th2) ? T1(new RulePageParams(0)) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(List list) throws Exception {
        this.f67492f.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThingRuleLightEffect thingRuleLightEffect = (ThingRuleLightEffect) it.next();
            if (!TextUtils.isEmpty(thingRuleLightEffect.getId())) {
                this.f67492f.put(thingRuleLightEffect.getId(), thingRuleLightEffect);
            }
        }
        this.f67491e.postValue(new ArrayList(this.f67492f.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t s2(RulePageParams rulePageParams, RulePageParams rulePageParams2) throws Exception {
        return this.mThingCloudRepository.b0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), rulePageParams.getStartIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(BulbDeviceInfoParams bulbDeviceInfoParams, io.reactivex.disposables.b bVar) throws Exception {
        if (this.mDeviceInfoLiveData.getValue() instanceof IoTBulbDevice) {
            IoTBulbDevice ioTBulbDevice = (IoTBulbDevice) this.mDeviceInfoLiveData.getValue();
            this.mCacheDeviceInfoParams = ioTBulbDevice.getDeviceInfoParams();
            ioTBulbDevice.updateDeviceInfoParam(bulbDeviceInfoParams);
            ioTBulbDevice.setDynamicLightEffectEnable(false);
            Q1();
            this.mDeviceInfoLiveData.postValue(ioTBulbDevice);
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e u2(LightEffectEnableBean lightEffectEnableBean, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        if (lightEffectEnableBean.isEnable()) {
            E2();
        }
        return setDeviceShadow(new BulbDeviceInfoParams(lightEffectEnableBean), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v2(Throwable th2) throws Exception {
        rollbackDeviceInfoData(th2);
    }

    public ze0.a A2(boolean z11) {
        T t11;
        LightStateBean lightState;
        final BulbDeviceInfoParams bulbDeviceInfoParams = new BulbDeviceInfoParams(Boolean.valueOf(z11));
        if (z11 && (t11 = this.mThingContext) != 0 && ((ThingContext) t11).getIoTDevice() != null && (((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice() instanceof IoTBulbDevice)) {
            IoTBulbDevice ioTBulbDevice = (IoTBulbDevice) ((ThingContext) this.mThingContext).getIoTDevice().getLocalIoTDevice();
            if (ioTBulbDevice.getDefaultStates() != null && ioTBulbDevice.getDefaultStates().getBrightness() != null && TextUtils.equals(ioTBulbDevice.getDefaultStates().getBrightness().getType(), "custom")) {
                bulbDeviceInfoParams.setBrightness(Integer.valueOf(ioTBulbDevice.getDefaultStates().getBrightness().getValue()));
            } else if (ioTBulbDevice.getDefaultStates() != null && TextUtils.equals(ioTBulbDevice.getDefaultStates().getType(), "custom") && (lightState = ioTBulbDevice.getDefaultStates().getLightState()) != null) {
                bulbDeviceInfoParams.setBrightness(Integer.valueOf(lightState.getBrightness()));
                bulbDeviceInfoParams.setColorTemp(Integer.valueOf(lightState.getColorTemp()));
                bulbDeviceInfoParams.setHue(Integer.valueOf(lightState.getHue()));
                bulbDeviceInfoParams.setSaturation(Integer.valueOf(lightState.getSaturation()));
            }
        }
        return setDeviceShadow(bulbDeviceInfoParams, false).o(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.p2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67816a.t2(bulbDeviceInfoParams, (io.reactivex.disposables.b) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.q2
            @Override // df0.g
            public final void accept(Object obj) {
                this.f67832a.rollbackDeviceInfoData((Throwable) obj);
            }
        });
    }

    public ze0.a B2(final LightEffectEnableBean lightEffectEnableBean) {
        if (this.mDeviceInfoLiveData.getValue() instanceof IoTBulbDevice) {
            IoTBulbDevice ioTBulbDevice = (IoTBulbDevice) this.mDeviceInfoLiveData.getValue();
            this.mCacheDeviceInfoParams = ioTBulbDevice.getDeviceInfoParams();
            if (lightEffectEnableBean.isEnable()) {
                ioTBulbDevice.setDeviceOn(true);
            }
            ioTBulbDevice.setDynamicLightEffectEnable(lightEffectEnableBean.isEnable());
            ioTBulbDevice.setDynamicLightEffectId(lightEffectEnableBean.getId());
            this.mDeviceInfoLiveData.postValue(ioTBulbDevice);
            this.mClientManager.b3();
        }
        return postRequest("set_dynamic_light_effect_rule_enable", lightEffectEnableBean, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.m2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67774a.u2(lightEffectEnableBean, (Throwable) obj);
            }
        }).m(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.n2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67791a.v2((Throwable) obj);
            }
        });
    }

    public ze0.a C2(LightStateBean lightStateBean) {
        return setDeviceShadow(new BulbDeviceInfoParams(lightStateBean));
    }

    public ze0.q<Boolean> D2(OnOffGraduallyBean onOffGraduallyBean) {
        return setOnOffGradually(onOffGraduallyBean).B(new b(onOffGraduallyBean)).E(new a(onOffGraduallyBean));
    }

    public ze0.q<ThingRuleUpdateResult> R1(final ThingRuleLightEffect thingRuleLightEffect) {
        return postRequest("edit_dynamic_light_effect_rule", thingRuleLightEffect, ThingRuleUpdateResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.k2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67741a.k2(thingRuleLightEffect, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.l2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67756a.j2(thingRuleLightEffect, (ThingRuleUpdateResult) obj);
            }
        });
    }

    public ze0.a S1(EditPresetRule editPresetRule) {
        BrightnessPresetsBean value = this.f67487a.getValue();
        boolean z11 = value != null && value.isSet();
        List<LightStateBean> value2 = this.f67488b.getValue();
        if (value2 != null && editPresetRule.getIndex() < value2.size()) {
            value2.set(editPresetRule.getIndex(), editPresetRule.getState());
        }
        if (value == null) {
            value = new BrightnessPresetsBean();
        }
        BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
        presetBean.setStates(value2);
        value.setPresets(presetBean);
        this.f67487a.postValue(value);
        if (!z11 || value2 == null || editPresetRule.getIndex() >= value2.size()) {
            BrightnessPresetsBean.PresetBean presetBean2 = new BrightnessPresetsBean.PresetBean();
            presetBean2.setStates(value2);
            updatePresets(presetBean2).l(new j()).C();
        } else {
            postRequest("edit_preset_rules", editPresetRule, Boolean.class).q0(new i(editPresetRule)).L0();
        }
        return ze0.a.e();
    }

    public ze0.q<List<ThingRuleLightEffect>> U1(final RulePageParams rulePageParams) {
        final ArrayList arrayList = new ArrayList();
        return d2(rulePageParams).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.w2
            @Override // df0.l
            public final Object apply(Object obj) {
                return BulbRepository.n2(arrayList, rulePageParams, (LightEffectRuleResult) obj);
            }
        }).B0(new df0.n() { // from class: com.tplink.libtapoiotapi.repository.parent.x2
            @Override // df0.n
            public final boolean test(Object obj) {
                return BulbRepository.o2((Throwable) obj);
            }
        });
    }

    public ze0.q<AutoLightBean> V1() {
        return postRequest("get_auto_light_info", null, AutoLightBean.class).G(new f());
    }

    public String W1() {
        if (this.mDeviceInfoLiveData.getValue() instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) this.mDeviceInfoLiveData.getValue()).getAutoMode();
        }
        return null;
    }

    public LiveData<List<Integer>> X1() {
        return Transformations.map(i2(), new j2());
    }

    public ze0.q<BrightnessPresetsBean> Y1() {
        return getPresets().i0(new h()).G(new g());
    }

    public LiveData<List<LightStateBean>> Z1() {
        return Transformations.map(i2(), new Function() { // from class: com.tplink.libtapoiotapi.repository.parent.v2
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f67891a.p2((BrightnessPresetsBean) obj);
            }
        });
    }

    public LiveData<IoTBulbDevice> a2() {
        return Transformations.map(super.getDeviceInfoLiveData(), new c());
    }

    public ThingRuleLightEffect b2(String str) {
        return this.f67492f.get(str);
    }

    public ze0.q<List<ThingRuleLightEffect>> c2() {
        return U1(new RulePageParams(0)).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.parent.r2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67841a.q2((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.parent.s2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67853a.r2((List) obj);
            }
        });
    }

    public LiveData<List<ThingRuleLightEffect>> f2() {
        return this.f67491e;
    }

    public ze0.q<OnOffGraduallyBean> g2() {
        return getOnOffGradually().G(new k());
    }

    public LiveData<OnOffGraduallyBean> h2() {
        return this.f67489c;
    }

    public LiveData<BrightnessPresetsBean> i2() {
        return this.f67487a;
    }

    @Override // com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository, com.tplink.libtapoiotapi.repository.base.ThingBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        getIoTClient().l();
        super.onCleared();
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public ze0.q<Boolean> reset() {
        resetRemote().R0(jf0.a.c()).t0(Boolean.FALSE).L0();
        return super.reset();
    }

    public ze0.a w2(AutoLightBean autoLightBean) {
        LocalIoTBaseDevice value = this.mDeviceInfoLiveData.getValue();
        if (value instanceof IoTBulbDevice) {
            IoTBulbDevice ioTBulbDevice = (IoTBulbDevice) value;
            this.f67490d = ioTBulbDevice.getAutoMode();
            ioTBulbDevice.setAutoMode(autoLightBean.getMode());
        }
        return postRequest("set_auto_light_info", autoLightBean, Boolean.class).b0().x(new e(autoLightBean)).m(new d());
    }

    public ze0.a x2(int i11) {
        BulbDeviceInfoParams bulbDeviceInfoParams = new BulbDeviceInfoParams(Integer.valueOf(i11));
        bulbDeviceInfoParams.setDeviceOn(Boolean.TRUE);
        return setDeviceShadow(bulbDeviceInfoParams);
    }

    public ze0.a y2(List<Integer> list) {
        BrightnessPresetsBean.PresetBean presetBean = new BrightnessPresetsBean.PresetBean();
        presetBean.setBrightness(list);
        return updatePresets(presetBean);
    }

    public ze0.a z2(DefaultStatesBean defaultStatesBean) {
        return setDeviceInfo(new BulbDeviceInfoParams(defaultStatesBean));
    }
}
