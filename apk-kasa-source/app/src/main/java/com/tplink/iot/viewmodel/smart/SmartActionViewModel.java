package com.tplink.iot.viewmodel.smart;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.model.smart.b;
import com.tplink.iot.model.smart.c;
import com.tplink.iot.model.smart.d;
import com.tplink.iot.model.smart.f;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.view.smart.utils.d;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartActionAvailability;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplink.libtpnetwork.enumerate.EnumSmartAvailability;
import df0.g;
import g80.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import zp.a;

/* JADX INFO: loaded from: classes5.dex */
public class SmartActionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SmartRepository f62250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPIoTClientManager f62251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LightingEffectRepository f62252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CloudVideoRepository f62253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<b> f62254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<SmartInfo> f62255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<SmartInfo> f62256g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62257i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62258k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f62259o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MediatorLiveData<List<b>> f62260p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SingleLiveEvent<List<SmartInfo>> f62261q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MediatorLiveData<List<SmartInfo>> f62262r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SingleLiveEvent<List<SmartInfo>> f62263s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SingleLiveEvent<RunShortCutResultBean> f62264v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MutableLiveData<Boolean> f62265w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MutableLiveData<Boolean> f62266x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MutableLiveData<Boolean> f62267y;

    public SmartActionViewModel(@NonNull Application application) {
        super(application);
        this.f62254e = new ArrayList();
        this.f62255f = new ArrayList();
        this.f62256g = new ArrayList();
        this.f62257i = false;
        this.f62258k = false;
        this.f62259o = false;
        this.f62260p = new MediatorLiveData<>();
        this.f62261q = new SingleLiveEvent<>();
        this.f62262r = new MediatorLiveData<>();
        this.f62263s = new SingleLiveEvent<>();
        this.f62264v = new SingleLiveEvent<>();
        this.f62265w = new MutableLiveData<>();
        this.f62266x = new MutableLiveData<>();
        this.f62267y = new MutableLiveData<>();
        a aVarG = u10.a.g();
        this.f62250a = (SmartRepository) s7.b.a(aVarG, SmartRepository.class);
        this.f62251b = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f62252c = (LightingEffectRepository) s7.b.a(aVarG, LightingEffectRepository.class);
        this.f62253d = (CloudVideoRepository) s7.b.a(aVarG, CloudVideoRepository.class);
        this.f62260p.addSource(this.f62250a.l0(), new Observer() { // from class: cz.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74096a.B0((List) obj);
            }
        });
        this.f62262r.addSource(this.f62250a.l0(), new Observer() { // from class: cz.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74097a.C0((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void B0(List<SmartInfo> list) {
        this.f62254e.clear();
        this.f62255f.clear();
        this.f62256g.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            for (SmartInfo smartInfo : list) {
                if (smartInfo.getTriggerSetting() != null) {
                    if (smartInfo.getTriggerSetting().isManual()) {
                        this.f62255f.add(smartInfo);
                        arrayList.add(new c(smartInfo));
                    } else {
                        this.f62256g.add(smartInfo);
                        arrayList2.add(new c(smartInfo));
                    }
                }
            }
        }
        boolean z11 = false;
        if (!arrayList.isEmpty()) {
            arrayList.add(0, new f(getApplication().getString(R.string.smart_shortcut).toUpperCase()));
        }
        if (!arrayList2.isEmpty()) {
            arrayList2.add(0, new f(getApplication().getString(R.string.smart_automation).toUpperCase()));
        }
        this.f62254e.addAll(arrayList);
        this.f62254e.addAll(arrayList2);
        if (this.f62257i) {
            this.f62254e.add(new d());
        }
        this.f62265w.setValue(Boolean.valueOf(this.f62256g.isEmpty()));
        this.f62266x.setValue(Boolean.valueOf(this.f62255f.isEmpty()));
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            z11 = true;
        }
        this.f62258k = z11;
        this.f62261q.setValue(this.f62256g);
        this.f62263s.setValue(this.f62255f);
        this.f62260p.setValue(this.f62254e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0(List<SmartInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (SmartInfo smartInfo : list) {
            if (smartInfo.getTriggerSetting().getTerminals() != null && smartInfo.getTriggerSetting().getTerminals().size() != 0) {
                arrayList.add(smartInfo);
            }
        }
        this.f62262r.postValue(arrayList);
    }

    private ThingInfo E(String str) {
        return this.f62250a.i0(str);
    }

    private String F(@Nullable SmartInfo smartInfo, @NonNull String str) {
        if (smartInfo == null) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        List<SmartThingAction> things = smartInfo.getActionSetting().getThings();
        if (things != null && !things.isEmpty()) {
            d.a aVarF = new d.a().f(true);
            Iterator<SmartThingAction> it = things.iterator();
            while (it.hasNext()) {
                arrayList.add(q0(it.next(), aVarF));
            }
        }
        List<SmartGroupAction> groups = smartInfo.getActionSetting().getGroups();
        if (groups != null && !groups.isEmpty()) {
            Iterator<SmartGroupAction> it2 = groups.iterator();
            while (it2.hasNext()) {
                arrayList.add(b0(it2.next()));
            }
        }
        List<SmartReferAction> smarts = smartInfo.getActionSetting().getSmarts();
        if (smarts != null && !smarts.isEmpty()) {
            Iterator<SmartReferAction> it3 = smarts.iterator();
            while (it3.hasNext()) {
                arrayList.add(e0(it3.next()));
            }
        }
        return !arrayList.isEmpty() ? v(arrayList) : str;
    }

    private String I(@NonNull SmartReferAction smartReferAction) {
        String name = smartReferAction.getName();
        SmartInfo smartInfoD = D(smartReferAction.getId());
        if (smartInfoD != null) {
            name = smartInfoD.getName();
        }
        return ac0.b.d(name) ? getApplication().getString(R.string.common_unknown_action) : name;
    }

    private String c0(@NonNull SmartGroupAction smartGroupAction) {
        String name = smartGroupAction.getName();
        GroupInfo groupInfoC = C(smartGroupAction.getId());
        if (groupInfoC != null) {
            name = groupInfoC.getName();
        }
        return groupInfoC != null ? t.d(getApplication(), name) : ac0.b.d(name) ? getApplication().getString(R.string.common_unknown_group) : name;
    }

    private String r0(@NonNull SmartThingAction smartThingAction) {
        String nickname = smartThingAction.getNickname();
        ThingInfo thingInfoE = E(smartThingAction.getThingName());
        if (thingInfoE != null) {
            nickname = thingInfoE.getNickname();
        }
        return thingInfoE != null ? q.g(getApplication(), thingInfoE.getDeviceType(), nickname) : ac0.b.d(nickname) ? getApplication().getString(R.string.common_unknown_device) : nickname;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public void x0(AsyncResult asyncResult, String str) {
        RunShortCutResultBean runShortCutResultBeanA = h.A(asyncResult, str);
        SmartInfo smartInfoD = D(str);
        if (smartInfoD != null) {
            runShortCutResultBeanA.setSmartName(smartInfoD.getName());
        }
        this.f62264v.postValue(runShortCutResultBeanA);
    }

    private boolean t(@Nullable LightingEffectData lightingEffectData) {
        if (lightingEffectData == null) {
            return false;
        }
        Integer num = lightingEffectData.custom;
        if (!(num != null && num.intValue() == 1) || this.f62252c.q0().getValue() == null) {
            return false;
        }
        if (this.f62252c.n0(lightingEffectData.f67957id) != null) {
            return !cr.d.F(r0).equals(lightingEffectData);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void y0(Throwable th2, String str) {
        if (th2 instanceof IoTCloudException) {
            this.f62264v.postValue(new RunShortCutResultBean(str, ((IoTCloudException) th2).getCode()));
        } else {
            this.f62264v.postValue(new RunShortCutResultBean(str, -1));
        }
    }

    private String u(String str, String... strArr) {
        return y0.g(str) + ": " + TextUtils.join(", ", strArr);
    }

    private boolean u0(@Nullable Map<String, Object> map) {
        Object obj;
        if (map == null || map.get("lighting_effect") == null || (obj = map.get("lighting_effect")) == null) {
            return false;
        }
        return t(LightingEffectData.resolveObject(obj));
    }

    private String v(@NonNull List<String> list) {
        if (list.size() == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(list.get(0));
        for (int i11 = 1; i11 < list.size(); i11++) {
            sb2.append(" | ");
            sb2.append(list.get(i11));
        }
        return sb2.toString();
    }

    @SuppressLint({"CheckResult"})
    public void A(final String str) {
        this.f62250a.d0(str).O0(new g() { // from class: cz.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74098a.x0(str, (AsyncResult) obj);
            }
        }, new g() { // from class: cz.r
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f74100a.y0(str, (Throwable) obj);
            }
        }, new df0.a() { // from class: cz.s
            @Override // df0.a
            public final void run() throws Exception {
                SmartActionViewModel.z0();
            }
        });
    }

    public void A0(boolean z11) {
        this.f62259o = z11;
    }

    @Nullable
    public BaseALIoTDevice B(String str) {
        List<BaseALIoTDevice> listM;
        if (TextUtils.isEmpty(str) || (listM = M()) == null) {
            return null;
        }
        for (BaseALIoTDevice baseALIoTDevice : listM) {
            if (str.equals(baseALIoTDevice.getDeviceId())) {
                return baseALIoTDevice;
            }
        }
        return null;
    }

    @Nullable
    public GroupInfo C(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f62250a.g0(str);
    }

    @Nullable
    public SmartInfo D(String str) {
        return this.f62250a.h0(str);
    }

    public void D0(boolean z11) {
        this.f62257i = z11;
        int size = this.f62254e.size();
        if (size > 0) {
            int i11 = size - 1;
            if (this.f62254e.get(i11) instanceof com.tplink.iot.model.smart.d) {
                this.f62254e.remove(i11);
            }
        }
        if (this.f62257i) {
            this.f62254e.add(new com.tplink.iot.model.smart.d());
        }
        this.f62267y.postValue(Boolean.valueOf(this.f62257i && !this.f62259o));
        this.f62260p.postValue(this.f62254e);
    }

    public String G(SmartInfo smartInfo) {
        return H(smartInfo, this.f62250a.A0(smartInfo.getId()));
    }

    public String H(SmartInfo smartInfo, SmartActionAvailability smartActionAvailability) {
        String string = getApplication().getString(R.string.smart_action_invalid_actions);
        if (smartInfo == null) {
            return string;
        }
        if (LocalSmartUtils.b(smartInfo)) {
            return F(smartInfo, string);
        }
        if (smartActionAvailability.isAvailable()) {
            return smartActionAvailability.getActionAvailability() == EnumSmartAvailability.PART_AVAILABLE ? getApplication().getString(R.string.smart_action_some_actions_invalid) : F(smartInfo, string);
        }
        return string;
    }

    public void J() {
        this.f62250a.m0().L0();
    }

    public void K() {
        this.f62250a.o0(true).L0();
    }

    public void L() {
        if (yz.b.g()) {
            this.f62253d.g0().L0();
            this.f62253d.B0().L0();
        }
    }

    public List<BaseALIoTDevice> M() {
        return this.f62251b.Q0().getValue();
    }

    public void N() {
        this.f62250a.p0().L0();
    }

    public List<SmartInfo> O() {
        return this.f62256g;
    }

    public MutableLiveData<Boolean> P() {
        return this.f62265w;
    }

    public MutableLiveData<List<SmartInfo>> Q() {
        return this.f62261q;
    }

    public MutableLiveData<List<GroupInfo>> R() {
        return this.f62250a.t0();
    }

    public MutableLiveData<List<ThingInfo>> S() {
        return this.f62250a.u0();
    }

    public LiveData<List<CustomizedEffect>> T() {
        return this.f62252c.q0();
    }

    public void U() {
        this.f62252c.o0().L0();
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> V() {
        return this.f62250a.x0();
    }

    public LiveData<List<DeviceCloudProductV2>> W() {
        return this.f62253d.t0();
    }

    public LiveData<p20.a<Boolean>> X() {
        return this.f62250a.y0();
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> Y() {
        return this.f62250a.z0();
    }

    public SingleLiveEvent<RunShortCutResultBean> Z() {
        return this.f62264v;
    }

    public MutableLiveData<List<SmartInfo>> a0() {
        return this.f62262r;
    }

    @NonNull
    public String b0(@NonNull SmartGroupAction smartGroupAction) {
        String strD = com.tplink.iot.view.smart.utils.d.d(smartGroupAction);
        return TextUtils.isEmpty(strD) ? "" : u(c0(smartGroupAction), strD);
    }

    public boolean d0() {
        return this.f62257i;
    }

    public String e0(@NonNull SmartReferAction smartReferAction) {
        SmartInfo smartInfoD = D(smartReferAction.getId());
        String strG = y0.g(I(smartReferAction));
        boolean z11 = (smartInfoD == null || smartInfoD.getTriggerSetting() == null || smartInfoD.getTriggerSetting().isManual()) ? false : true;
        return getApplication().getString((z11 && smartReferAction.getAction() == 0) ? R.string.smart_action_disable_automation : (!z11 || smartReferAction.getAction() == 0) ? R.string.smart_action_run_automation : R.string.smart_action_enable_automation2, strG);
    }

    public List<SmartInfo> f0() {
        return this.f62255f;
    }

    public MutableLiveData<Boolean> g0() {
        return this.f62266x;
    }

    public MutableLiveData<List<SmartInfo>> h0() {
        return this.f62263s;
    }

    public MutableLiveData<Boolean> i0() {
        return this.f62267y;
    }

    public SmartActionAvailability j0(String str) {
        return this.f62250a.A0(str);
    }

    public String k0(String str, String str2) {
        return str != null ? str : "";
    }

    public MediatorLiveData<List<b>> l0() {
        return this.f62260p;
    }

    public String m0(@Nullable SmartGroupAction smartGroupAction, @Nullable GroupInfo groupInfo) {
        if (smartGroupAction == null || groupInfo == null) {
            return getApplication().getString(R.string.smart_action_group_not_exist);
        }
        return o.e(groupInfo) ? getApplication().getString(R.string.smart_action_group_no_devices) : com.tplink.iot.view.smart.utils.d.d(smartGroupAction);
    }

    public String n0(@NonNull SmartReferAction smartReferAction) {
        SmartInfo smartInfoD = D(smartReferAction.getId());
        return (smartInfoD == null || smartInfoD.getTriggerSetting() == null) ? getApplication().getString(R.string.smart_action_has_been_deleted) : smartInfoD.getTriggerSetting().isManual() ? getApplication().getString(R.string.smart_action_run) : smartReferAction.getAction() == 0 ? getApplication().getString(R.string.smart_action_disable) : getApplication().getString(R.string.smart_action_enable);
    }

    public String o0(@Nullable SmartThingAction smartThingAction, BaseALIoTDevice baseALIoTDevice) {
        String strE = com.tplink.iot.view.smart.utils.d.e(smartThingAction, baseALIoTDevice, new d.a().f(true).g(true));
        return (smartThingAction == null || !u0(smartThingAction.getStateDesired())) ? strE : getApplication().getString(R.string.smart_action_lighting_effect_update_hint);
    }

    public String p0(SmartThingAction smartThingAction, boolean z11) {
        return com.tplink.iot.view.smart.utils.d.e(smartThingAction, null, new d.a().g(false).f(z11).e(true));
    }

    public String q0(@NonNull SmartThingAction smartThingAction, d.a aVar) {
        String strE = com.tplink.iot.view.smart.utils.d.e(smartThingAction, null, aVar);
        if (TextUtils.isEmpty(strE)) {
            return "";
        }
        String strU = u(r0(smartThingAction), strE);
        return (aVar.getInHistoryLog() || !u0(smartThingAction.getStateDesired())) ? strU : getApplication().getString(R.string.smart_action_lighting_effect_update_hint);
    }

    public boolean v0(String str) {
        return this.f62250a.R0(str);
    }

    public void w(String str) {
        this.f62250a.a0(str).C();
    }

    public boolean w0(String str) {
        return str != null && str.equals(r10.d.H0().f("new_smart_info", ""));
    }

    public ze0.a y(SmartInfo smartInfo) {
        return this.f62250a.b0(smartInfo);
    }

    public ze0.a z(SmartInfo smartInfo) {
        return this.f62250a.c0(smartInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z0() throws Exception {
    }
}
