package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import bq.u;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.result.SmartExecResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.cloud.mqtt.MqttRepository;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartAutomationAvatarNames;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartShortcutAvatarNames;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class SmartRepository extends AbstractIoTCloudRepository implements u {
    public static final String[] F = SmartAutomationAvatarNames.AutomationAvatarNames;
    public static final String[] G = SmartShortcutAvatarNames.ShortcutAvatarNames;
    private MutableLiveData<List<ThingInfo>> A;
    private MediatorLiveData<List<GroupInfo>> B;
    private MediatorLiveData<Boolean> C;
    private MutableLiveData<p20.a<Boolean>> D;
    private String[] E;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.o f70539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private yp.c f70540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private zp.a f70541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ThingCloudRepository f70542m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private GroupRepository f70543n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MqttRepository f70544o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private GeofencingRepository f70545p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map<String, io.reactivex.subjects.c<AsyncResult>> f70546q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MutableLiveData<List<SmartTemplate>> f70547r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<String, SmartInfo> f70548s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MutableLiveData<List<SmartInfo>> f70549t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private SingleLiveEvent<IoTDataWrapper<Integer>> f70550u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SingleLiveEvent<IoTDataWrapper<Integer>> f70551v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SingleLiveEvent<IoTDataWrapper<Integer>> f70552w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MutableLiveData<List<SmartLog>> f70553x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MutableLiveData<List<SmartLog>> f70554y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f70555z;

    class a implements Observer<List<ThingInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ThingInfo> list) {
            SmartRepository.this.A.postValue(list);
            SmartRepository.this.f70549t.postValue(SmartRepository.this.C0());
        }
    }

    class b implements df0.l<String, t<PageListResult<SmartTemplate>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingListPageParams f70557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70558b;

        b(ThingListPageParams thingListPageParams, String str) {
            this.f70557a = thingListPageParams;
            this.f70558b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(String str, String str2, ThingListPageParams thingListPageParams, ThingListPageParams thingListPageParams2) throws Exception {
            return SmartRepository.this.f70539j.Z(str, str2, thingListPageParams.getPage(), thingListPageParams.getPageSize(), true).R0(jf0.a.c());
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t<PageListResult<SmartTemplate>> apply(final String str) throws Exception {
            ze0.q qVarH0 = ze0.q.h0(this.f70557a);
            final String str2 = this.f70558b;
            final ThingListPageParams thingListPageParams = this.f70557a;
            return qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.m
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70644a.c(str, str2, thingListPageParams, (ThingListPageParams) obj);
                }
            });
        }
    }

    class c implements df0.l<String, t<PageListResult<SmartInfo>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingListPageParams f70560a;

        c(ThingListPageParams thingListPageParams) {
            this.f70560a = thingListPageParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(String str, ThingListPageParams thingListPageParams, ThingListPageParams thingListPageParams2) throws Exception {
            return SmartRepository.this.f70539j.I0(str, thingListPageParams.getPage(), thingListPageParams.getPageSize());
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t<PageListResult<SmartInfo>> apply(final String str) throws Exception {
            ze0.q qVarH0 = ze0.q.h0(this.f70560a);
            final ThingListPageParams thingListPageParams = this.f70560a;
            return qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.n
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70648a.c(str, thingListPageParams, (ThingListPageParams) obj);
                }
            }).R0(jf0.a.c());
        }
    }

    class d implements df0.l<String, t<AsyncResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70562a;

        d(String str) {
            this.f70562a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(String str, SmartExecResult smartExecResult) throws Exception {
            return SmartRepository.this.O1(smartExecResult, str);
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t<AsyncResult> apply(String str) throws Exception {
            ze0.q<SmartExecResult> qVarF = SmartRepository.this.f70539j.F(str, this.f70562a);
            final String str2 = this.f70562a;
            return qVarF.P(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.o
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70651a.c(str2, (SmartExecResult) obj);
                }
            }).R0(jf0.a.c());
        }
    }

    class e implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SmartExecResult f70564a;

        e(SmartExecResult smartExecResult) {
            this.f70564a = smartExecResult;
        }

        @Override // df0.a
        public void run() throws Exception {
            SmartRepository.this.f70546q.remove(this.f70564a.getRequestId());
        }
    }

    class f implements df0.l<Throwable, t<AsyncResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SmartExecResult f70566a;

        class a implements df0.l<AsyncResult, t<AsyncResult>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<AsyncResult> apply(AsyncResult asyncResult) throws Exception {
                return asyncResult.getCode() == 0 ? ze0.q.h0(asyncResult) : ze0.q.L(new IoTCloudException(asyncResult.getCode(), asyncResult.getMessage(), asyncResult.getData()));
            }
        }

        f(SmartExecResult smartExecResult) {
            this.f70566a = smartExecResult;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<AsyncResult> apply(Throwable th2) throws Exception {
            return th2 instanceof IoTCloudException ? ze0.q.L(th2) : SmartRepository.this.E1(this.f70566a.getRequestId()).P(new a());
        }
    }

    class g implements df0.l<String, t<AsyncResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70569a;

        class a implements df0.l<String, t<AsyncResult>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f70571a;

            a(String str) {
                this.f70571a = str;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<AsyncResult> apply(String str) throws Exception {
                return SmartRepository.this.f70540k.p1(this.f70571a, str).R0(jf0.a.c());
            }
        }

        g(String str) {
            this.f70569a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<AsyncResult> apply(String str) throws Exception {
            return ze0.q.h0(this.f70569a).P(new a(str));
        }
    }

    class h implements df0.l<String, t<PageListResult<SmartLog>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingListPageParams f70573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f70574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Integer f70575c;

        h(ThingListPageParams thingListPageParams, Integer num, Integer num2) {
            this.f70573a = thingListPageParams;
            this.f70574b = num;
            this.f70575c = num2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ t c(String str, ThingListPageParams thingListPageParams, Integer num, Integer num2, ThingListPageParams thingListPageParams2) throws Exception {
            return SmartRepository.this.f70539j.q0(str, thingListPageParams.getPage(), thingListPageParams.getPageSize(), num, num2).R0(jf0.a.c());
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t<PageListResult<SmartLog>> apply(final String str) throws Exception {
            ze0.q qVarH0 = ze0.q.h0(this.f70573a);
            final ThingListPageParams thingListPageParams = this.f70573a;
            final Integer num = this.f70574b;
            final Integer num2 = this.f70575c;
            return qVarH0.P(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.p
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f70653a.c(str, thingListPageParams, num, num2, (ThingListPageParams) obj);
                }
            });
        }
    }

    public SmartRepository(zp.a aVar) {
        super(aVar);
        this.f70546q = new HashMap();
        this.f70547r = new MutableLiveData<>();
        this.f70548s = new LinkedHashMap();
        this.f70549t = new MutableLiveData<>();
        this.f70550u = new SingleLiveEvent<>();
        this.f70551v = new SingleLiveEvent<>();
        this.f70552w = new SingleLiveEvent<>();
        this.f70553x = new MutableLiveData<>();
        this.f70554y = new MutableLiveData<>();
        this.f70555z = new SingleLiveEvent<>();
        this.A = new MutableLiveData<>();
        this.B = new MediatorLiveData<>();
        this.C = new MediatorLiveData<>();
        this.D = new MutableLiveData<>();
        this.E = new String[]{"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "0", "1", ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};
        this.f70541l = aVar;
        this.f70539j = (yp.o) aVar.p().w1(yp.o.class);
        this.f70540k = (yp.c) aVar.p().w1(yp.c.class);
        this.f70544o = (MqttRepository) s7.b.a(aVar, MqttRepository.class);
        this.f70542m = (ThingCloudRepository) s7.b.a(aVar, ThingCloudRepository.class);
        this.f70543n = (GroupRepository) s7.b.a(aVar, GroupRepository.class);
        this.f70545p = (GeofencingRepository) s7.b.a(aVar, GeofencingRepository.class);
        H1();
        this.C.addSource(this.f70542m.v0(), new a());
        this.B.addSource(this.f70543n.J(), new Observer() { // from class: f80.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75815a.B1((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(Throwable th2) throws Exception {
        this.f70553x.postValue(null);
    }

    private ze0.q<PageListResult<SmartInfo>> B0(ThingListPageParams thingListPageParams) {
        return e().P(new c(thingListPageParams));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(List list) {
        this.B.postValue(list);
        this.f70549t.postValue(C0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e C1(String str, String str2) throws Exception {
        return this.f70539j.x0(str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t D1(SmartExecResult smartExecResult) throws Exception {
        String requestId = smartExecResult.getRequestId();
        io.reactivex.subjects.c<AsyncResult> cVarRemove = this.f70546q.remove(requestId);
        if (cVarRemove != null) {
            return cVarRemove;
        }
        io.reactivex.subjects.a aVarX1 = io.reactivex.subjects.a.x1();
        this.f70546q.put(requestId, aVarX1);
        return aVarX1;
    }

    private ze0.q<PageListResult<SmartLog>> E0(ThingListPageParams thingListPageParams, Integer num, Integer num2) {
        return e().P(new h(thingListPageParams, num, num2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<AsyncResult> E1(String str) {
        return e().P(new g(str));
    }

    private void F1(List<SmartInfo> list) {
        List<String> listJ0 = J0();
        if (listJ0 == null || listJ0.isEmpty() || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<SmartInfo> arrayList2 = new ArrayList(list);
        for (String str : listJ0) {
            for (SmartInfo smartInfo : arrayList2) {
                if (str.equals(smartInfo.getId())) {
                    arrayList.add(smartInfo);
                    list.remove(smartInfo);
                }
            }
        }
        list.addAll(arrayList);
    }

    private void G1() {
        if (this.f70548s != null) {
            this.f70549t.postValue(C0());
        } else {
            this.f70549t.postValue(null);
        }
    }

    private void H1() {
        List<SmartInfo> arrayList;
        if (this.f70541l.e() == null || TextUtils.isEmpty(this.f70541l.e().getCloudUserName())) {
            return;
        }
        try {
            arrayList = w10.d.e(ac0.a.h(this.f70541l.e().getCloudUserName()), "shortcut_list_cache_key", "shortcut_list_cache_key", SmartInfo.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        Map<String, SmartInfo> map = this.f70548s;
        if (map != null) {
            map.clear();
            for (SmartInfo smartInfo : arrayList) {
                if (smartInfo != null && smartInfo.getId() != null) {
                    this.f70548s.put(smartInfo.getId(), smartInfo);
                }
            }
            G1();
        }
    }

    private ze0.q<List<SmartLog>> I0(ThingListPageParams thingListPageParams, Integer num, Integer num2) {
        return E0(thingListPageParams, num, num2).i0(new df0.l() { // from class: f80.w1
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((PageListResult) obj).getData();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I1, reason: merged with bridge method [inline-methods] */
    public void n1() throws Throwable {
        if (this.f70541l.e() == null || TextUtils.isEmpty(this.f70541l.e().getCloudUserName())) {
            return;
        }
        w10.d.m(ac0.a.h(this.f70541l.e().getCloudUserName()), C0(), "shortcut_list_cache_key", "shortcut_list_cache_key");
    }

    private List<String> J0() {
        return w10.d.e(ac0.a.h(this.f70541l.e().getCloudUserName()), "smart_shortcut_list", "smart_shortcut_list", String.class);
    }

    private ze0.q<PageListResult<SmartTemplate>> K0(String str, ThingListPageParams thingListPageParams) {
        return e().P(new b(thingListPageParams, str));
    }

    private void K1(List<SmartInfo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SmartInfo smartInfo : list) {
            if (smartInfo.getTriggerSetting() != null) {
                if (smartInfo.getTriggerSetting().isManual()) {
                    arrayList.add(smartInfo);
                } else {
                    arrayList2.add(smartInfo);
                }
            }
        }
        F1(arrayList);
        list.clear();
        list.addAll(arrayList);
        list.addAll(arrayList2);
    }

    private void L1(List<SmartTemplate> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SmartTemplate smartTemplate : list) {
            if (smartTemplate.getTriggerSetting() != null) {
                if (smartTemplate.getTriggerSetting().isManual()) {
                    arrayList.add(smartTemplate);
                } else {
                    arrayList2.add(smartTemplate);
                }
            }
        }
        list.clear();
        list.addAll(arrayList);
        list.addAll(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] */
    public void h1(SmartInfo smartInfo) {
        if (smartInfo == null || smartInfo.getId() == null || !this.f70548s.containsKey(smartInfo.getId())) {
            return;
        }
        this.f70548s.put(smartInfo.getId(), smartInfo);
        this.f70549t.postValue(C0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t<AsyncResult> O1(SmartExecResult smartExecResult, String str) {
        return ze0.q.h0(smartExecResult).P(new df0.l() { // from class: f80.a2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75753a.D1((SmartExecResult) obj);
            }
        }).c1(15L, TimeUnit.SECONDS).q0(new f(smartExecResult)).A(new e(smartExecResult));
    }

    private boolean P0(SmartThingTrigger smartThingTrigger, ThingInfo thingInfo) {
        if (smartThingTrigger == null || thingInfo == null) {
            return false;
        }
        if (smartThingTrigger.getEvent() == null || !"doubleClick".equals(smartThingTrigger.getEvent().getName())) {
            return true;
        }
        DoubleClickInfoBean doubleClickInfoBeanM = k80.a.f80700i.M(ac0.a.h(thingInfo.getThingName()));
        if (doubleClickInfoBeanM == null) {
            return false;
        }
        qb0.a.q("Smart", "isDoubleClickTriggerAvailable: " + doubleClickInfoBeanM.getEnable());
        return doubleClickInfoBeanM.getEnable();
    }

    private boolean S0(SmartThingTrigger smartThingTrigger, ThingInfo thingInfo) {
        if (smartThingTrigger == null || thingInfo == null) {
            return false;
        }
        if (smartThingTrigger.getEvent() == null) {
            return true;
        }
        String name = smartThingTrigger.getEvent().getName();
        if (g80.o.f(name)) {
            return g80.o.a(name, ac0.a.h(thingInfo.getThingName()));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(SmartInfo smartInfo) throws Exception {
        this.f70548s.put(smartInfo.getId(), smartInfo);
        this.f70549t.postValue(C0());
        this.f70551v.postValue(new IoTDataWrapper<>(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(Throwable th2) throws Exception {
        this.f70551v.postValue(new IoTDataWrapper<>(-1, th2));
    }

    private boolean W(@Nullable String str, @Nullable Object obj) {
        LightingEffectData lightingEffectDataResolveObject;
        if (!TextUtils.isEmpty(str) && obj != null) {
            BaseALIoTDevice baseALIoTDeviceF0 = f0(str);
            if (baseALIoTDeviceF0 instanceof ALIoTDevice) {
                ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDeviceF0;
                if (aLIoTDevice.getLocalIoTDevice() == null || (lightingEffectDataResolveObject = LightingEffectData.resolveObject(obj)) == null) {
                    return false;
                }
                return (Type.PULSE.name().equalsIgnoreCase(lightingEffectDataResolveObject.type) && "Sunrise".equalsIgnoreCase(lightingEffectDataResolveObject.name) && aLIoTDevice.getLocalIoTDevice().getComponentVersion(EnumIoTComponent.LIGHT_STRIP_LIGHTING_EFFECT) < 2) ? false : true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e W0(final SmartInfo smartInfo, String str) throws Exception {
        return this.f70539j.c1(str, smartInfo).G(jf0.a.c()).l(new df0.a() { // from class: f80.b2
            @Override // df0.a
            public final void run() throws Exception {
                this.f75759a.U0(smartInfo);
            }
        }).m(new df0.g() { // from class: f80.d2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75771a.V0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e X0(SmartInfo smartInfo, String str) throws Exception {
        return this.f70539j.c1(str, smartInfo).G(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0() throws Exception {
        this.f70555z.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(Throwable th2) throws Exception {
        this.f70555z.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e a1(String str) throws Exception {
        return this.f70539j.j0(str).G(jf0.a.c()).l(new df0.a() { // from class: f80.e2
            @Override // df0.a
            public final void run() throws Exception {
                this.f75774a.Y0();
            }
        }).m(new df0.g() { // from class: f80.f2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75780a.Z0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(String str) throws Exception {
        this.f70552w.postValue(new IoTDataWrapper<>(0));
        this.f70548s.remove(str);
        this.f70549t.postValue(C0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1(Throwable th2) throws Exception {
        this.f70552w.postValue(new IoTDataWrapper<>(-1, th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e d1(final String str, String str2) throws Exception {
        return this.f70539j.H0(str2, str).G(jf0.a.c()).l(new df0.a() { // from class: f80.h2
            @Override // df0.a
            public final void run() throws Exception {
                this.f75798a.b1(str);
            }
        }).m(new df0.g() { // from class: f80.i2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75806a.c1((Throwable) obj);
            }
        });
    }

    private void e0(List<ThingInfo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ThingInfo thingInfo : list) {
            if (EnumDeviceType.TAPO_SWITCH.getDeviceType().equals(thingInfo.getDeviceType()) || EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType().equals(thingInfo.getDeviceType()) || EnumDeviceType.TAPO_SENSOR.getDeviceType().equals(thingInfo.getDeviceType())) {
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(thingInfo.getThingName()));
                if ((baseALIoTDeviceW0 instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDeviceW0).isSupportIoTComponent(EnumIoTComponent.DOUBLE_CLICK)) {
                    arrayList.add(k80.a.f80700i.Q(ac0.a.h(thingInfo.getThingName())));
                }
            } else if (yc0.c.j(thingInfo.getDeviceType())) {
                String strH = ac0.a.h(thingInfo.getThingName());
                if (g80.c.d(strH) && g80.c.c(strH) == null) {
                    arrayList.add(g80.c.b(strH));
                }
            }
        }
        ze0.q.m0(arrayList, 10).A(new df0.a() { // from class: f80.q1
            @Override // df0.a
            public final void run() throws Exception {
                this.f75852a.j1();
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(SmartInfo smartInfo) throws Exception {
        h1(smartInfo);
        this.f70550u.postValue(new IoTDataWrapper<>(0));
    }

    @Nullable
    private BaseALIoTDevice f0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).s1(ac0.a.h(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(Throwable th2) throws Exception {
        this.f70550u.postValue(new IoTDataWrapper<>(-1, th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e g1(final SmartInfo smartInfo, String str) throws Exception {
        return this.f70539j.c1(str, smartInfo).G(jf0.a.c()).l(new df0.a() { // from class: f80.x1
            @Override // df0.a
            public final void run() throws Exception {
                this.f75889a.e1(smartInfo);
            }
        }).m(new df0.g() { // from class: f80.y1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75894a.f1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e i1(final SmartInfo smartInfo, String str) throws Exception {
        return this.f70539j.c1(str, smartInfo).G(jf0.a.c()).l(new df0.a() { // from class: f80.j2
            @Override // df0.a
            public final void run() throws Exception {
                this.f75811a.h1(smartInfo);
            }
        });
    }

    @Nullable
    private ThingInfo j0(@Nullable String str, @Nullable BaseALIoTDevice baseALIoTDevice) {
        ThingInfo thingInfoI0 = i0(str);
        if (thingInfoI0 != null) {
            return thingInfoI0;
        }
        qb0.a.d("thingInfo is Null from thingName:" + str, "   Use baseALIoTDevice to get ThingInfo.");
        if (baseALIoTDevice == null || baseALIoTDevice.getThingDevice() == null) {
            return null;
        }
        return baseALIoTDevice.getThingDevice().getThingInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1() throws Exception {
        this.D.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1(List list) throws Exception {
        this.B.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(boolean z11, List list) throws Exception {
        if (z11) {
            e0(list);
        }
        this.A.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1(Throwable th2) throws Exception {
        this.A.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List o1(List list, ThingListPageParams thingListPageParams, PageListResult pageListResult) throws Exception {
        list.addAll(pageListResult.getData());
        thingListPageParams.setPage(thingListPageParams.getPage() + 1);
        if (list.size() < pageListResult.getTotal()) {
            throw new CloudException(-2, "DATA_RETRY");
        }
        K1(list);
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean p1(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    private ze0.q<List<SmartInfo>> q0(final ThingListPageParams thingListPageParams) {
        final ArrayList arrayList = new ArrayList();
        return B0(thingListPageParams).i0(new df0.l() { // from class: f80.g1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75787a.o1(arrayList, thingListPageParams, (PageListResult) obj);
            }
        }).B0(new df0.n() { // from class: f80.r1
            @Override // df0.n
            public final boolean test(Object obj) {
                return SmartRepository.p1((Throwable) obj);
            }
        }).G(new df0.g() { // from class: f80.c2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75765a.q1((List) obj);
            }
        }).G(new df0.g() { // from class: f80.k2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75816a.r1((List) obj);
            }
        }).E(new df0.g() { // from class: f80.l2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75821a.s1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: f80.m2
            @Override // df0.a
            public final void run() throws Exception {
                this.f75827a.n1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(List list) throws Exception {
        this.f70548s.clear();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SmartInfo smartInfo = (SmartInfo) it.next();
                this.f70548s.put(smartInfo.getId(), smartInfo);
            }
        }
        this.f70549t.postValue(C0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r1(List list) throws Exception {
        if (!w10.c.e0()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SmartInfo smartInfo = (SmartInfo) it.next();
                if (smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().getTerminals() != null && smartInfo.getTriggerSetting().getTerminals().size() != 0) {
                    w10.c.R0(true);
                    break;
                }
            }
        }
        if (w10.c.e0()) {
            this.f70545p.g0(list);
        }
    }

    private ze0.q<List<SmartTemplate>> s0(String str, final ThingListPageParams thingListPageParams) {
        final ArrayList arrayList = new ArrayList();
        return K0(str, thingListPageParams).i0(new df0.l() { // from class: f80.n2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75830a.t1(arrayList, thingListPageParams, (PageListResult) obj);
            }
        }).B0(new df0.n() { // from class: f80.o2
            @Override // df0.n
            public final boolean test(Object obj) {
                return SmartRepository.u1((Throwable) obj);
            }
        }).G(new df0.g() { // from class: f80.p2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75846a.v1((List) obj);
            }
        }).E(new df0.g() { // from class: f80.q2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75853a.w1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(Throwable th2) throws Exception {
        G1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List t1(List list, ThingListPageParams thingListPageParams, PageListResult pageListResult) throws Exception {
        list.addAll(pageListResult.getData());
        thingListPageParams.setPage(thingListPageParams.getPage() + 1);
        if (list.size() < pageListResult.getTotal()) {
            throw new CloudException(-2, "DATA_RETRY");
        }
        L1(list);
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean u1(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -2 && "DATA_RETRY".equals(cloudException.getMsg())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1(List list) throws Exception {
        this.f70547r.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(Throwable th2) throws Exception {
        this.f70547r.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1(List list) throws Exception {
        this.f70554y.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(Throwable th2) throws Exception {
        this.f70554y.postValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(Integer num, List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SmartLog smartLog = (SmartLog) it.next();
                if (Integer.parseInt(smartLog.getTimestamp()) > num.intValue()) {
                    arrayList.add(smartLog);
                }
            }
        }
        this.f70553x.postValue(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x010c  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartActionAvailability A0(java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository.A0(java.lang.String):com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartActionAvailability");
    }

    public List<SmartInfo> C0() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f70548s.values());
        } catch (Exception unused) {
            arrayList = null;
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public MutableLiveData<List<SmartLog>> D0() {
        return this.f70554y;
    }

    public ze0.q<List<SmartLog>> F0(Integer num, Integer num2) {
        return I0(new ThingListPageParams(0, 100), num, num2).G(new df0.g() { // from class: f80.o1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75837a.x1((List) obj);
            }
        }).E(new df0.g() { // from class: f80.p1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75845a.y1((Throwable) obj);
            }
        });
    }

    public ze0.q<List<SmartLog>> G0(final Integer num, Integer num2) {
        return I0(new ThingListPageParams(0, 100), num, num2).G(new df0.g() { // from class: f80.h1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75796a.z1(num, (List) obj);
            }
        }).E(new df0.g() { // from class: f80.i1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75805a.A1((Throwable) obj);
            }
        });
    }

    public MutableLiveData<List<SmartLog>> H0() {
        return this.f70553x;
    }

    public void J1(List<SmartInfo> list) throws Throwable {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<SmartInfo> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
        }
        w10.d.m(ac0.a.h(this.f70541l.e().getCloudUserName()), arrayList, "smart_shortcut_list", "smart_shortcut_list");
    }

    public MutableLiveData<List<SmartTemplate>> L0() {
        return this.f70547r;
    }

    public MutableLiveData<Boolean> M0() {
        return this.C;
    }

    public ze0.a M1(final String str) {
        return e().T(new df0.l() { // from class: f80.z1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75898a.C1(str, (String) obj);
            }
        }).G(jf0.a.c());
    }

    public ThingModel N0(@Nullable String str) {
        return this.f70542m.x0(str);
    }

    public ze0.q<ThingSetting> O0(String str) {
        return this.f70542m.B0(TPIoTClientManager.M1(ac0.a.h(str)).getThingUrl(), str).R0(jf0.a.c());
    }

    public boolean Q0() {
        Map<String, SmartInfo> map = this.f70548s;
        if (map == null) {
            return true;
        }
        return map.isEmpty();
    }

    public boolean R0(String str) {
        return A0(str).isAvailable();
    }

    public boolean T0(@Nullable String str, @Nullable SmartThingAction smartThingAction, @Nullable String str2) {
        ThingModel thingModelN0;
        boolean z11 = false;
        if (TextUtils.isEmpty(str) || smartThingAction == null || TextUtils.isEmpty(str2) || (thingModelN0 = N0(str)) == null) {
            return false;
        }
        if (smartThingAction.getStateDesired() == null) {
            return (smartThingAction.getService() == null || thingModelN0.getThingService(smartThingAction.getService().getServiceId()) == null) ? false : true;
        }
        Map<String, Object> stateDesired = smartThingAction.getStateDesired();
        Iterator<String> it = stateDesired.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = true;
                break;
            }
            if (thingModelN0.getThingProperty(it.next()) == null) {
                break;
            }
        }
        return (z11 && stateDesired.containsKey("lighting_effect")) ? W(str2, stateDesired.get("lighting_effect")) : z11;
    }

    public ze0.a X(final SmartInfo smartInfo) {
        return e().T(new df0.l() { // from class: f80.v1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75883a.W0(smartInfo, (String) obj);
            }
        });
    }

    public ze0.a Y(final SmartInfo smartInfo) {
        return e().T(new df0.l() { // from class: f80.j1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75809a.X0(smartInfo, (String) obj);
            }
        });
    }

    public ze0.a Z() {
        return e().T(new df0.l() { // from class: f80.s1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75863a.a1((String) obj);
            }
        });
    }

    public ze0.a a0(final String str) {
        return e().T(new df0.l() { // from class: f80.u1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75878a.d1(str, (String) obj);
            }
        });
    }

    public ze0.a b0(final SmartInfo smartInfo) {
        return e().T(new df0.l() { // from class: f80.t1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75871a.g1(smartInfo, (String) obj);
            }
        });
    }

    @Override // bq.u
    public void c(AsyncResult asyncResult) {
        io.reactivex.subjects.c<AsyncResult> cVarRemove = this.f70546q.remove(asyncResult.getRequestId());
        if (cVarRemove == null) {
            cVarRemove = io.reactivex.subjects.a.x1();
            this.f70546q.put(asyncResult.getRequestId(), cVarRemove);
        }
        if (asyncResult.getCode() != 0) {
            cVarRemove.onError(new IoTCloudException(asyncResult.getCode(), asyncResult.getMessage(), asyncResult.getData()));
        } else {
            cVarRemove.onNext(asyncResult);
            cVarRemove.onComplete();
        }
    }

    public ze0.a c0(final SmartInfo smartInfo) {
        return e().T(new df0.l() { // from class: f80.g2
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75790a.i1(smartInfo, (String) obj);
            }
        });
    }

    @Override // p7.a
    protected void d() {
        super.d();
        this.f70546q.clear();
    }

    public ze0.q<AsyncResult> d0(String str) {
        this.f70544o.J(this).G(jf0.a.c()).C();
        return e().P(new d(str));
    }

    @Nullable
    public GroupInfo g0(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f70543n.H(str);
    }

    public SmartInfo h0(String str) {
        if (this.f70548s == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f70548s.get(str);
    }

    @Nullable
    public ThingInfo i0(String str) {
        List<ThingInfo> value = this.A.getValue();
        if (value != null && str != null) {
            for (ThingInfo thingInfo : value) {
                if (str.equals(thingInfo.getThingName())) {
                    return thingInfo;
                }
            }
        }
        ThingDevice thingDeviceQ0 = this.f70542m.q0(str);
        if (thingDeviceQ0 != null) {
            return thingDeviceQ0.getThingInfo();
        }
        return null;
    }

    public String k0() {
        StringBuilder sb2 = new StringBuilder();
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = i11 * 4;
            sb2.append(this.E[Integer.parseInt(strReplace.substring(i12, i12 + 4), 16) % 62]);
        }
        return sb2.toString();
    }

    public MutableLiveData<List<SmartInfo>> l0() {
        return this.f70549t;
    }

    public ze0.q<List<GroupInfo>> m0() {
        return this.f70543n.F().G(new df0.g() { // from class: f80.l1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75820a.k1((List) obj);
            }
        });
    }

    public ze0.q<List<ThingInfo>> n0() {
        return o0(false);
    }

    public ze0.q<List<ThingInfo>> o0(final boolean z11) {
        return this.f70542m.S().G(new df0.g() { // from class: f80.m1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75825a.l1(z11, (List) obj);
            }
        }).E(new df0.g() { // from class: f80.n1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75829a.m1((Throwable) obj);
            }
        });
    }

    public ze0.q<List<SmartInfo>> p0() {
        return q0(new ThingListPageParams(0, 20));
    }

    public ze0.q<List<SmartTemplate>> r0(String str) {
        return s0(str, new ThingListPageParams(0, 20));
    }

    public MediatorLiveData<List<GroupInfo>> t0() {
        return this.B;
    }

    public MutableLiveData<List<ThingInfo>> u0() {
        return this.A;
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> v0() {
        return this.f70551v;
    }

    public SingleLiveEvent<Boolean> w0() {
        return this.f70555z;
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> x0() {
        return this.f70552w;
    }

    public MutableLiveData<p20.a<Boolean>> y0() {
        return this.D;
    }

    public SingleLiveEvent<IoTDataWrapper<Integer>> z0() {
        return this.f70550u;
    }
}
