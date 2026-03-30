package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.annotation.SuppressLint;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlSchedule;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncCalibrationResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EffectiveTime;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public class SingleGroupRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.i f70452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f70453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MutableLiveData<p20.a<List<String>>> f70454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MutableLiveData<p20.a<GroupSyncResult>> f70455m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MutableLiveData<p20.a<Boolean>> f70456n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<ChildProtectionBean> f70457o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MutableLiveData<FrostProtectionBean> f70458p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MutableLiveData<NightModeInfo> f70459q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MutableLiveData<NightModeInfo> f70460r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MutableLiveData<ScreenSettingBean> f70461s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MutableLiveData<ShutdownInfoBean> f70462t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private MutableLiveData<Boolean> f70463u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MutableLiveData<p20.a<List<String>>> f70464v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private io.reactivex.disposables.b f70465w;

    class a implements df0.g<List<String>> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70454l.postValue(new p20.a(list));
        }
    }

    class a0 implements df0.g<List<GroupSyncCalibrationResult>> {
        a0() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<GroupSyncCalibrationResult> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            for (GroupSyncCalibrationResult groupSyncCalibrationResult : list) {
                if (groupSyncCalibrationResult.getResult().getStatus() == -1) {
                    arrayList.add(groupSyncCalibrationResult.getDeviceId());
                }
            }
            SingleGroupRepository.this.f70464v.postValue(new p20.a(arrayList));
        }
    }

    class b implements df0.l<String, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SmartControlSchedule f70468a;

        class a implements df0.g<Throwable> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                SingleGroupRepository.this.f70456n.postValue(new p20.a(Boolean.FALSE));
            }
        }

        /* JADX INFO: renamed from: com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository$b$b, reason: collision with other inner class name */
        class C0423b implements df0.g<String> {
            C0423b() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(String str) throws Exception {
                SingleGroupRepository.this.f70456n.postValue(new p20.a(Boolean.TRUE));
            }
        }

        b(SmartControlSchedule smartControlSchedule) {
            this.f70468a = smartControlSchedule;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c(String str, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final String str) throws Exception {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
            return (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isOnline()) ? ze0.q.h0(str) : k80.a.f80693b.d0(baseALIoTDeviceW0, this.f70468a).d(ze0.q.h0("")).G(new C0423b()).E(new a()).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.b
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.b.c(str, (Throwable) obj);
                }
            });
        }
    }

    class b0 implements df0.l<BaseALIoTDevice, ze0.t<GroupSyncCalibrationResult>> {
        b0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<GroupSyncCalibrationResult> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return SingleGroupRepository.this.j0(baseALIoTDevice);
        }
    }

    class c implements df0.l<String, ze0.t<BaseALIoTDevice>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<BaseALIoTDevice> apply(String str) throws Exception {
            return ze0.q.a0(g80.e.p(g80.e.j(str)));
        }
    }

    class c0 implements ze0.s<GroupSyncCalibrationResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f70474a;

        c0(BaseALIoTDevice baseALIoTDevice) {
            this.f70474a = baseALIoTDevice;
        }

        @Override // ze0.s
        public void subscribe(ze0.r<GroupSyncCalibrationResult> rVar) throws Exception {
            SingleGroupRepository.this.k0(this.f70474a, rVar);
        }
    }

    class d implements df0.g<List<IoTDataWrapper<ChildProtectionBean>>> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<IoTDataWrapper<ChildProtectionBean>> list) throws Exception {
            boolean z11 = false;
            ChildProtectionBean data = null;
            for (IoTDataWrapper<ChildProtectionBean> ioTDataWrapper : list) {
                if (ioTDataWrapper != null && ioTDataWrapper.getData() != null) {
                    if (!z11) {
                        data = ioTDataWrapper.getData();
                        z11 = true;
                    } else if (data.getEnable() != ioTDataWrapper.getData().getEnable()) {
                        SingleGroupRepository.this.f70457o.postValue(null);
                        return;
                    }
                }
            }
            SingleGroupRepository.this.f70457o.postValue(data);
        }
    }

    class d0 implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f70477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GroupSyncCalibrationResult f70478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ze0.r f70479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ IoTDataWrapper f70480d;

        class a implements df0.e {
            a() {
            }

            @Override // df0.e
            public boolean a() throws Exception {
                if (((Boolean) d0.this.f70480d.getData()).booleanValue()) {
                    d0.this.f70479c.onComplete();
                }
                return ((Boolean) d0.this.f70480d.getData()).booleanValue();
            }
        }

        class b implements df0.g<GroupSyncCalibrationResult> {
            b() {
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void accept(com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncCalibrationResult r4) throws java.lang.Exception {
                /*
                    r3 = this;
                    com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult r0 = r4.getResult()
                    if (r0 == 0) goto L12
                    com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult r0 = r4.getResult()
                    int r0 = r0.getStatus()
                    r1 = 1
                    if (r0 == r1) goto L12
                    goto L13
                L12:
                    r1 = 0
                L13:
                    com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository$d0 r0 = com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository.d0.this
                    com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncCalibrationResult r0 = r0.f70478b
                    com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult r2 = r4.getResult()
                    r0.setResult(r2)
                    if (r1 == 0) goto L27
                    com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository$d0 r0 = com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository.d0.this
                    ze0.r r0 = r0.f70479c
                    r0.onNext(r4)
                L27:
                    com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository$d0 r4 = com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository.d0.this
                    com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper r4 = r4.f70480d
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    r4.setData(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.IoTNetwork.repository.SingleGroupRepository.d0.b.accept(com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncCalibrationResult):void");
            }
        }

        class c implements df0.l<ProgressCalibrationInfoResult, GroupSyncCalibrationResult> {
            c() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public GroupSyncCalibrationResult apply(ProgressCalibrationInfoResult progressCalibrationInfoResult) throws Exception {
                return new GroupSyncCalibrationResult(d0.this.f70477a.getDeviceId(), progressCalibrationInfoResult);
            }
        }

        d0(BaseALIoTDevice baseALIoTDevice, GroupSyncCalibrationResult groupSyncCalibrationResult, ze0.r rVar, IoTDataWrapper ioTDataWrapper) {
            this.f70477a = baseALIoTDevice;
            this.f70478b = groupSyncCalibrationResult;
            this.f70479c = rVar;
            this.f70480d = ioTDataWrapper;
        }

        @Override // df0.a
        public void run() throws Exception {
            k80.a.f80693b.G(this.f70477a).i0(new c()).G(new b()).q(3L, TimeUnit.SECONDS).w0(new a()).R0(jf0.a.c()).L0();
        }
    }

    class e implements df0.l<BaseALIoTDevice, ze0.t<IoTDataWrapper<ChildProtectionBean>>> {

        class a implements df0.l<ChildProtectionBean, IoTDataWrapper<ChildProtectionBean>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IoTDataWrapper<ChildProtectionBean> apply(ChildProtectionBean childProtectionBean) throws Exception {
                return new IoTDataWrapper<>(childProtectionBean);
            }
        }

        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTDataWrapper<ChildProtectionBean>> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(new IoTDataWrapper((Throwable) null)) : k80.a.f80693b.c(baseALIoTDevice).i0(new a()).t0(new IoTDataWrapper(new ChildProtectionBean(false)));
        }
    }

    class e0 implements df0.g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f70487a;

        e0(int i11) {
            this.f70487a = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70455m.postValue(new p20.a(new GroupSyncResult(list, this.f70487a)));
        }
    }

    class f implements df0.l<List<String>, ze0.t<BaseALIoTDevice>> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<BaseALIoTDevice> apply(List<String> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDeviceS1 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).s1(ac0.a.h(it.next()));
                if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isEnergy()) {
                    arrayList.add(baseALIoTDeviceS1);
                }
            }
            return ze0.q.a0(arrayList);
        }
    }

    class f0 implements df0.l<String, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f70490a;

        f0(int i11) {
            this.f70490a = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void d(String str) throws Exception {
            r10.d.H0().q(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String e(String str, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final String str) throws Exception {
            final String strH = ac0.a.h(str);
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
            return (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isOnline()) ? ze0.q.h0(str) : k80.a.f80693b.y(baseALIoTDeviceW0, this.f70490a).d(ze0.q.h0("")).B(new df0.a() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.k
                @Override // df0.a
                public final void run() throws Exception {
                    SingleGroupRepository.f0.d(strH);
                }
            }).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.l
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.f0.e(str, (Throwable) obj);
                }
            });
        }
    }

    class g implements df0.g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f70492a;

        g(boolean z11) {
            this.f70492a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70464v.postValue(new p20.a(list));
            if (list.size() == 0) {
                SingleGroupRepository.this.f70457o.postValue(new ChildProtectionBean(this.f70492a));
            }
        }
    }

    class g0 implements df0.l<SmartControlSchedule, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70494a;

        g0(List list) {
            this.f70494a = list;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(SmartControlSchedule smartControlSchedule) throws Exception {
            return SingleGroupRepository.this.l0(this.f70494a, smartControlSchedule).b0();
        }
    }

    class h implements df0.l<BaseALIoTDevice, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f70496a;

        h(boolean z11) {
            this.f70496a = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c(BaseALIoTDevice baseALIoTDevice, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : baseALIoTDevice.getDeviceId();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(baseALIoTDevice.getDeviceId()) : k80.a.f80693b.d(baseALIoTDevice, new ChildProtectionBean(this.f70496a)).d(ze0.q.h0("")).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.c
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.h.c(baseALIoTDevice, (Throwable) obj);
                }
            });
        }
    }

    class h0 implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70498a;

        h0(List list) {
            this.f70498a = list;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            SingleGroupRepository.this.f70454l.postValue(new p20.a(this.f70498a));
        }
    }

    class i implements df0.g<List<IoTDataWrapper<FrostProtectionBean>>> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<IoTDataWrapper<FrostProtectionBean>> list) throws Exception {
            boolean z11 = false;
            FrostProtectionBean data = null;
            for (IoTDataWrapper<FrostProtectionBean> ioTDataWrapper : list) {
                if (ioTDataWrapper != null && ioTDataWrapper.getData() != null) {
                    if (!z11) {
                        data = ioTDataWrapper.getData();
                        z11 = true;
                    } else if (data.getMinTemp() != ioTDataWrapper.getData().getMinTemp() || !Objects.equals(data.getTempUnit(), ioTDataWrapper.getData().getTempUnit())) {
                        SingleGroupRepository.this.f70458p.postValue(null);
                        return;
                    }
                }
            }
            SingleGroupRepository.this.f70458p.postValue(data);
        }
    }

    class i0 implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70501a;

        i0(List list) {
            this.f70501a = list;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            SingleGroupRepository.this.f70454l.postValue(new p20.a(this.f70501a));
        }
    }

    class j implements df0.l<BaseALIoTDevice, ze0.t<IoTDataWrapper<FrostProtectionBean>>> {

        class a implements df0.l<FrostProtectionBean, IoTDataWrapper<FrostProtectionBean>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IoTDataWrapper<FrostProtectionBean> apply(FrostProtectionBean frostProtectionBean) throws Exception {
                return new IoTDataWrapper<>(frostProtectionBean);
            }
        }

        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTDataWrapper<FrostProtectionBean>> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(new IoTDataWrapper((Throwable) null)) : k80.a.f80693b.z(baseALIoTDevice).i0(new a()).t0(new IoTDataWrapper((Throwable) null));
        }
    }

    class j0 implements df0.l<SmartControlSchedule, ze0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70505a;

        j0(List list) {
            this.f70505a = list;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(SmartControlSchedule smartControlSchedule) throws Exception {
            return SingleGroupRepository.this.l0(this.f70505a, smartControlSchedule).b0();
        }
    }

    class k implements df0.g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f70507a;

        k(int i11) {
            this.f70507a = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70455m.postValue(new p20.a(new GroupSyncResult(list, this.f70507a)));
        }
    }

    class k0 implements df0.l<String, ze0.t<SmartControlSchedule>> {
        k0() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<SmartControlSchedule> apply(String str) throws Exception {
            SingleGroupRepository.this.f70456n.postValue(new p20.a(Boolean.FALSE));
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
            if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isOnline()) {
                throw new Exception("device is offline");
            }
            return k80.a.f80693b.Z(baseALIoTDeviceW0);
        }
    }

    class l implements df0.g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f70510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70511b;

        l(int i11, String str) {
            this.f70510a = i11;
            this.f70511b = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70464v.postValue(new p20.a(list));
            if (list.size() == 0) {
                SingleGroupRepository.this.f70458p.postValue(new FrostProtectionBean(this.f70510a, this.f70511b));
            }
        }
    }

    class m implements df0.l<BaseALIoTDevice, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f70513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70514b;

        m(int i11, String str) {
            this.f70513a = i11;
            this.f70514b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c(BaseALIoTDevice baseALIoTDevice, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : baseALIoTDevice.getDeviceId();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(baseALIoTDevice.getDeviceId()) : k80.a.f80693b.U(baseALIoTDevice, new FrostProtectionBean(this.f70513a, this.f70514b)).d(ze0.q.h0("")).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.f
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.m.c(baseALIoTDevice, (Throwable) obj);
                }
            });
        }
    }

    class n implements df0.g<List<IoTDataWrapper<NightModeInfo>>> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<IoTDataWrapper<NightModeInfo>> list) throws Exception {
            boolean z11 = false;
            NightModeInfo data = null;
            for (IoTDataWrapper<NightModeInfo> ioTDataWrapper : list) {
                if (ioTDataWrapper != null && ioTDataWrapper.getData() != null) {
                    if (!z11) {
                        data = ioTDataWrapper.getData();
                        z11 = true;
                    } else if (!SingleGroupRepository.this.U(data, ioTDataWrapper.getData()).booleanValue()) {
                        SingleGroupRepository.this.f70459q.postValue(null);
                        SingleGroupRepository.this.f70460r.postValue(null);
                        return;
                    }
                }
            }
            SingleGroupRepository.this.f70460r.postValue(data);
            SingleGroupRepository.this.f70459q.postValue(data);
        }
    }

    class o implements df0.l<BaseALIoTDevice, ze0.t<IoTDataWrapper<NightModeInfo>>> {

        class a implements df0.l<NightModeInfo, IoTDataWrapper<NightModeInfo>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IoTDataWrapper<NightModeInfo> apply(NightModeInfo nightModeInfo) throws Exception {
                return new IoTDataWrapper<>(nightModeInfo);
            }
        }

        o() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTDataWrapper<NightModeInfo>> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(new IoTDataWrapper((Throwable) null)) : k80.a.f80693b.e(baseALIoTDevice).i0(new a()).t0(new IoTDataWrapper((Throwable) null));
        }
    }

    class p implements df0.g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NightModeInfo f70519a;

        p(NightModeInfo nightModeInfo) {
            this.f70519a = nightModeInfo;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70464v.postValue(new p20.a(list));
            if (list.size() == 0) {
                SingleGroupRepository.this.f70459q.postValue(this.f70519a);
                SingleGroupRepository.this.f70460r.postValue(this.f70519a);
            }
        }
    }

    class q implements df0.l<BaseALIoTDevice, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NightModeInfo f70521a;

        q(NightModeInfo nightModeInfo) {
            this.f70521a = nightModeInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c(BaseALIoTDevice baseALIoTDevice, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : baseALIoTDevice.getDeviceId();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(baseALIoTDevice.getDeviceId()) : k80.a.f80693b.j(baseALIoTDevice, this.f70521a).d(ze0.q.h0("")).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.g
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.q.c(baseALIoTDevice, (Throwable) obj);
                }
            });
        }
    }

    class r implements df0.g<List<IoTDataWrapper<ScreenSettingBean>>> {
        r() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<IoTDataWrapper<ScreenSettingBean>> list) throws Exception {
            boolean z11 = false;
            ScreenSettingBean data = null;
            for (IoTDataWrapper<ScreenSettingBean> ioTDataWrapper : list) {
                if (ioTDataWrapper != null && ioTDataWrapper.getData() != null) {
                    if (!z11) {
                        data = ioTDataWrapper.getData();
                        z11 = true;
                    } else if (data.getLedRotation() != ioTDataWrapper.getData().getLedRotation()) {
                        SingleGroupRepository.this.f70461s.postValue(null);
                        return;
                    }
                }
            }
            SingleGroupRepository.this.f70461s.postValue(data);
        }
    }

    class s implements df0.l<BaseALIoTDevice, ze0.t<IoTDataWrapper<ScreenSettingBean>>> {

        class a implements df0.l<ScreenSettingBean, IoTDataWrapper<ScreenSettingBean>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IoTDataWrapper<ScreenSettingBean> apply(ScreenSettingBean screenSettingBean) throws Exception {
                return new IoTDataWrapper<>(screenSettingBean);
            }
        }

        s() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTDataWrapper<ScreenSettingBean>> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(new IoTDataWrapper((Throwable) null)) : k80.a.f80693b.N(baseALIoTDevice).i0(new a()).t0(new IoTDataWrapper((Throwable) null));
        }
    }

    class t implements df0.g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScreenSettingBean f70526a;

        t(ScreenSettingBean screenSettingBean) {
            this.f70526a = screenSettingBean;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70464v.postValue(new p20.a(list));
            if (list.size() == 0) {
                SingleGroupRepository.this.f70461s.postValue(this.f70526a);
            }
        }
    }

    class u implements df0.l<BaseALIoTDevice, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScreenSettingBean f70528a;

        u(ScreenSettingBean screenSettingBean) {
            this.f70528a = screenSettingBean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c(BaseALIoTDevice baseALIoTDevice, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : baseALIoTDevice.getDeviceId();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(baseALIoTDevice.getDeviceId()) : k80.a.f80693b.C(baseALIoTDevice, this.f70528a).d(ze0.q.h0("")).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.h
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.u.c(baseALIoTDevice, (Throwable) obj);
                }
            });
        }
    }

    class v implements df0.l<String, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f70530a;

        v(int i11) {
            this.f70530a = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void d(String str) throws Exception {
            r10.d.H0().q(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String e(String str, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final String str) throws Exception {
            final String strH = ac0.a.h(str);
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
            return (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isOnline()) ? ze0.q.h0(str) : k80.a.f80693b.y(baseALIoTDeviceW0, this.f70530a).d(ze0.q.h0("")).B(new df0.a() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.d
                @Override // df0.a
                public final void run() throws Exception {
                    SingleGroupRepository.v.d(strH);
                }
            }).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.e
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.v.e(str, (Throwable) obj);
                }
            });
        }
    }

    class w implements df0.g<List<IoTDataWrapper<ShutdownInfoBean>>> {
        w() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<IoTDataWrapper<ShutdownInfoBean>> list) throws Exception {
            String str;
            ShutdownInfoBean data = null;
            boolean z11 = false;
            ShutdownInfoBean data2 = null;
            boolean z12 = false;
            for (IoTDataWrapper<ShutdownInfoBean> ioTDataWrapper : list) {
                if (ioTDataWrapper != null && ioTDataWrapper.getData() != null) {
                    if (!z12) {
                        data2 = ioTDataWrapper.getData();
                        z12 = true;
                    } else if (data2.getEnable() != ioTDataWrapper.getData().getEnable()) {
                        SingleGroupRepository.this.f70462t.postValue(null);
                        return;
                    }
                }
            }
            if (SingleGroupRepository.this.S(list)) {
                for (IoTDataWrapper<ShutdownInfoBean> ioTDataWrapper2 : list) {
                    if (ioTDataWrapper2 != null && ioTDataWrapper2.getData() != null) {
                        if (!z11) {
                            data = ioTDataWrapper2.getData();
                            z11 = true;
                        } else if (data.getEnumMode() != ioTDataWrapper2.getData().getEnumMode()) {
                            SingleGroupRepository.this.f70462t.postValue(new ShutdownInfoBean(data.getEnable(), null, null, null, null));
                            return;
                        }
                    }
                }
                SingleGroupRepository.this.f70462t.postValue(data);
                return;
            }
            Iterator<IoTDataWrapper<ShutdownInfoBean>> it = list.iterator();
            ShutdownInfoBean data3 = null;
            String mode = null;
            boolean z13 = false;
            while (true) {
                if (!it.hasNext()) {
                    str = mode;
                    break;
                }
                IoTDataWrapper<ShutdownInfoBean> next = it.next();
                if (next != null && next.getData() != null) {
                    if (z13) {
                        if (data3.getEnumMode() != next.getData().getEnumMode()) {
                            str = null;
                            break;
                        }
                    } else {
                        data3 = next.getData();
                        mode = data3.getMode();
                        z13 = true;
                    }
                }
            }
            for (IoTDataWrapper ioTDataWrapper3 : SingleGroupRepository.this.x(list)) {
                if (ioTDataWrapper3 != null && ioTDataWrapper3.getData() != null) {
                    if (!z11) {
                        data = (ShutdownInfoBean) ioTDataWrapper3.getData();
                        z11 = true;
                    } else if (data.getAnti_clogging_enable() != ((ShutdownInfoBean) ioTDataWrapper3.getData()).getAnti_clogging_enable() || !Objects.equals(data.getAnti_clogging_day(), ((ShutdownInfoBean) ioTDataWrapper3.getData()).getAnti_clogging_day()) || !Objects.equals(data.getAnti_clogging_min(), ((ShutdownInfoBean) ioTDataWrapper3.getData()).getAnti_clogging_min())) {
                        SingleGroupRepository.this.f70462t.postValue(new ShutdownInfoBean(data.getEnable(), str, null, null, null));
                        return;
                    }
                }
            }
            if (data != null) {
                SingleGroupRepository.this.f70462t.postValue(new ShutdownInfoBean(data.getEnable(), str, data.getAnti_clogging_enable(), data.getAnti_clogging_day(), data.getAnti_clogging_min()));
            }
        }
    }

    class x implements df0.l<BaseALIoTDevice, ze0.t<IoTDataWrapper<ShutdownInfoBean>>> {

        class a implements df0.l<ShutdownInfoBean, IoTDataWrapper<ShutdownInfoBean>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IoTDataWrapper<ShutdownInfoBean> apply(ShutdownInfoBean shutdownInfoBean) throws Exception {
                return new IoTDataWrapper<>(shutdownInfoBean);
            }
        }

        x() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<IoTDataWrapper<ShutdownInfoBean>> apply(BaseALIoTDevice baseALIoTDevice) throws Exception {
            return (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) ? ze0.q.h0(new IoTDataWrapper((Throwable) null)) : k80.a.f80693b.E(baseALIoTDevice).i0(new a()).t0(new IoTDataWrapper((Throwable) null));
        }
    }

    class y implements df0.g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShutdownInfoBean f70535a;

        y(ShutdownInfoBean shutdownInfoBean) {
            this.f70535a = shutdownInfoBean;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> list) throws Exception {
            list.removeAll(Collections.singleton(""));
            SingleGroupRepository.this.f70464v.postValue(new p20.a(list));
            if (list.size() == 0) {
                SingleGroupRepository.this.f70462t.postValue(this.f70535a);
            }
        }
    }

    class z implements df0.l<BaseALIoTDevice, ze0.t<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShutdownInfoBean f70537a;

        z(ShutdownInfoBean shutdownInfoBean) {
            this.f70537a = shutdownInfoBean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String d(BaseALIoTDevice baseALIoTDevice, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : baseALIoTDevice.getDeviceId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String e(BaseALIoTDevice baseALIoTDevice, Throwable th2) throws Exception {
            return th2 instanceof TimeoutException ? "" : baseALIoTDevice.getDeviceId();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(final BaseALIoTDevice baseALIoTDevice) throws Exception {
            if (baseALIoTDevice == null || !baseALIoTDevice.isOnline()) {
                return ze0.q.h0(baseALIoTDevice.getDeviceId());
            }
            if (SingleGroupRepository.A(baseALIoTDevice.getDeviceIdMD5(), EnumIoTComponent.SHUTDOWN_MODE) >= 2) {
                return k80.a.f80693b.b0(baseALIoTDevice, this.f70537a).d(ze0.q.h0("")).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.i
                    @Override // df0.l
                    public final Object apply(Object obj) {
                        return SingleGroupRepository.z.d(baseALIoTDevice, (Throwable) obj);
                    }
                });
            }
            return k80.a.f80693b.b0(baseALIoTDevice, new ShutdownInfoBean(this.f70537a.getEnable(), this.f70537a.getMode(), null, null, null)).d(ze0.q.h0("")).s0(new df0.l() { // from class: com.tplink.libtpnetwork.IoTNetwork.repository.j
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SingleGroupRepository.z.e(baseALIoTDevice, (Throwable) obj);
                }
            });
        }
    }

    public SingleGroupRepository(zp.a aVar, String str) {
        super(aVar);
        this.f70453k = "";
        this.f70454l = new MutableLiveData<>();
        this.f70455m = new MutableLiveData<>();
        this.f70456n = new MutableLiveData<>();
        this.f70457o = new MutableLiveData<>();
        this.f70458p = new MutableLiveData<>();
        this.f70459q = new MutableLiveData<>();
        this.f70460r = new MutableLiveData<>();
        this.f70461s = new MutableLiveData<>();
        this.f70462t = new MutableLiveData<>();
        this.f70463u = new MutableLiveData<>();
        this.f70464v = new MutableLiveData<>();
        this.f70465w = null;
        this.f70453k = str;
        this.f70452j = (yp.i) aVar.p().w1(yp.i.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int A(String str, EnumIoTComponent enumIoTComponent) {
        ALIoTDevice ioTDevice = TPIoTClientManager.M1(str).getIoTDevice();
        if (ioTDevice == null || ioTDevice.getLocalIoTDevice() == null) {
            return 0;
        }
        return ioTDevice.getLocalIoTDevice().getComponentVersion(enumIoTComponent);
    }

    private ze0.q<SmartControlSchedule> I(String str) {
        return ze0.q.h0(str).P(new k0());
    }

    private ze0.q<BaseALIoTDevice> N(String str) {
        return ze0.q.h0(str).P(new c());
    }

    private ze0.q<BaseALIoTDevice> O(List<String> list) {
        return ze0.q.h0(list).P(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S(List<IoTDataWrapper<ShutdownInfoBean>> list) {
        Iterator<IoTDataWrapper<ShutdownInfoBean>> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getData().getAnti_clogging_enable() != null) {
                return false;
            }
        }
        return true;
    }

    private boolean T(EffectiveTime effectiveTime, EffectiveTime effectiveTime2) {
        if (effectiveTime == effectiveTime2) {
            return true;
        }
        if (effectiveTime == null || effectiveTime2 == null || !Objects.equals(effectiveTime.getType(), effectiveTime2.getType())) {
            return false;
        }
        if ("sunrise_sunset".equals(effectiveTime.getType())) {
            return Objects.equals(effectiveTime.getSunriseOffset(), effectiveTime2.getSunriseOffset()) && Objects.equals(effectiveTime2.getSunsetOffset(), effectiveTime2.getSunsetOffset());
        }
        if ("custom".equals(effectiveTime.getType())) {
            return Objects.equals(effectiveTime.getStartMin(), effectiveTime2.getStartMin()) && Objects.equals(effectiveTime2.getEndMin(), effectiveTime2.getEndMin());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean U(NightModeInfo nightModeInfo, NightModeInfo nightModeInfo2) {
        return nightModeInfo == nightModeInfo2 ? Boolean.TRUE : (nightModeInfo == null || nightModeInfo2 == null) ? Boolean.FALSE : !Objects.equals(nightModeInfo.getEnable(), nightModeInfo2.getEnable()) ? Boolean.FALSE : Objects.equals(nightModeInfo.getEnable(), Boolean.FALSE) ? Boolean.TRUE : Boolean.valueOf(T(nightModeInfo.getEffectiveTime(), nightModeInfo2.getEffectiveTime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<GroupSyncCalibrationResult> j0(BaseALIoTDevice baseALIoTDevice) {
        return ze0.q.o(new c0(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(BaseALIoTDevice baseALIoTDevice, ze0.r<GroupSyncCalibrationResult> rVar) {
        IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.FALSE);
        k80.a.f80693b.e0(baseALIoTDevice).l(new d0(baseALIoTDevice, new GroupSyncCalibrationResult(baseALIoTDevice.getDeviceId(), new ProgressCalibrationInfoResult(0)), rVar, ioTDataWrapper)).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public ze0.q<List<String>> l0(List<String> list, SmartControlSchedule smartControlSchedule) {
        return ze0.q.a0(list).P(new b(smartControlSchedule)).i1().q().G(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<IoTDataWrapper<ShutdownInfoBean>> x(List<IoTDataWrapper<ShutdownInfoBean>> list) {
        ArrayList arrayList = new ArrayList();
        for (IoTDataWrapper<ShutdownInfoBean> ioTDataWrapper : list) {
            if (ioTDataWrapper.getData().getAnti_clogging_enable() != null) {
                arrayList.add(ioTDataWrapper);
            }
        }
        return arrayList;
    }

    public MutableLiveData<NightModeInfo> B() {
        return this.f70460r;
    }

    public MutableLiveData<FrostProtectionBean> C() {
        return this.f70458p;
    }

    public MutableLiveData<NightModeInfo> D() {
        return this.f70459q;
    }

    public MutableLiveData<ScreenSettingBean> E() {
        return this.f70461s;
    }

    public ze0.a F(String str) {
        return N(str).P(new x()).i1().q().G(new w()).b0();
    }

    public MutableLiveData<ShutdownInfoBean> G() {
        return this.f70462t;
    }

    public MutableLiveData<p20.a<Boolean>> H() {
        return this.f70456n;
    }

    public MutableLiveData<p20.a<List<String>>> J() {
        return this.f70464v;
    }

    public MutableLiveData<p20.a<List<String>>> K() {
        return this.f70454l;
    }

    public MutableLiveData<p20.a<GroupSyncResult>> L() {
        return this.f70455m;
    }

    public ze0.a M(String str) {
        return N(str).P(new e()).i1().q().G(new d()).b0();
    }

    public ze0.a P(String str) {
        return N(str).P(new j()).i1().q().G(new i()).b0();
    }

    public ze0.a Q(String str) {
        return N(str).P(new o()).i1().q().G(new n()).b0();
    }

    public ze0.a R(String str) {
        return N(str).P(new s()).i1().q().G(new r()).b0();
    }

    public void V(String str, int i11, int i12) {
        w();
        this.f70465w = ze0.q.a0(g80.e.o(g80.e.j(str))).P(new v(i11)).i1().q().G(new k(i12)).R0(jf0.a.c()).o0(bf0.a.a()).L0();
    }

    public void W(List<String> list, int i11, int i12) {
        w();
        this.f70465w = ze0.q.a0(list).P(new f0(i11)).i1().q().G(new e0(i12)).R0(jf0.a.c()).o0(bf0.a.a()).L0();
    }

    public ze0.a X(String str, ShutdownInfoBean shutdownInfoBean) {
        return Y(g80.e.o(g80.e.j(str)), shutdownInfoBean);
    }

    public ze0.a Y(List<String> list, ShutdownInfoBean shutdownInfoBean) {
        return O(list).P(new z(shutdownInfoBean)).i1().q().G(new y(shutdownInfoBean)).b0();
    }

    public ze0.a Z(String str, boolean z11) {
        return a0(g80.e.o(g80.e.j(str)), z11);
    }

    public ze0.a a0(List<String> list, boolean z11) {
        return O(list).P(new h(z11)).i1().q().G(new g(z11)).b0();
    }

    public ze0.a b0(String str, int i11, String str2) {
        return c0(g80.e.o(g80.e.j(str)), i11, str2);
    }

    public ze0.a c0(List<String> list, int i11, String str) {
        return O(list).P(new m(i11, str)).i1().q().G(new l(i11, str)).b0();
    }

    public ze0.a d0(String str, NightModeInfo nightModeInfo) {
        return e0(g80.e.o(g80.e.j(str)), nightModeInfo);
    }

    public ze0.a e0(List<String> list, NightModeInfo nightModeInfo) {
        return O(list).P(new q(nightModeInfo)).i1().q().G(new p(nightModeInfo)).b0();
    }

    public ze0.a f0(String str, ScreenSettingBean screenSettingBean) {
        return g0(g80.e.o(g80.e.j(str)), screenSettingBean);
    }

    public ze0.a g0(List<String> list, ScreenSettingBean screenSettingBean) {
        return O(list).P(new u(screenSettingBean)).i1().q().G(new t(screenSettingBean)).b0();
    }

    public ze0.a h0(String str) {
        return i0(g80.e.o(g80.e.j(str)));
    }

    public ze0.a i0(List<String> list) {
        return O(list).P(new b0()).i1().q().G(new a0()).b0();
    }

    public void m0(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        GroupInfo groupInfoJ = g80.e.j(str);
        if (groupInfoJ != null && groupInfoJ.getThingNames() != null) {
            TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
            for (String str3 : groupInfoJ.getThingNames()) {
                BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(str3));
                if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isEnergy() && !str2.equals(str3)) {
                    arrayList.add(str3);
                }
            }
        }
        I(str2).E(new h0(arrayList)).T(new g0(arrayList)).G(jf0.a.c()).u(bf0.a.a()).C();
    }

    public void n0(List<String> list, String str) {
        I(str).T(new j0(list)).m(new i0(list)).G(jf0.a.c()).u(bf0.a.a()).C();
    }

    public void w() {
        io.reactivex.disposables.b bVar = this.f70465w;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f70465w.dispose();
    }

    public MutableLiveData<Boolean> y() {
        return this.f70463u;
    }

    public MutableLiveData<ChildProtectionBean> z() {
        return this.f70457o;
    }
}
