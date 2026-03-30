package com.tplink.libcommonapi.repository;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libcommonapi.repository.QuickSetupCloudRepository;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.l;
import j80.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class QuickSetupCloudRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TPIoTClientManager f65590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TCDeviceRepository f65591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ThingCloudRepository f65592l;

    class a implements l<List<TCDeviceBean>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65593a;

        a(String str) {
            this.f65593a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(List<TCDeviceBean> list) throws Exception {
            for (TCDeviceBean tCDeviceBean : list) {
                if (this.f65593a.equals(ac0.a.h(tCDeviceBean.getDeviceId()))) {
                    QuickSetupCloudRepository.this.f65590j.u3((ALIoTDevice) QuickSetupCloudRepository.this.f65590j.N1(new ALIoTDevice(tCDeviceBean), true));
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    class b implements l<List<TCDeviceBean>, t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65595a;

        b(String str) {
            this.f65595a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Boolean> apply(List<TCDeviceBean> list) throws Exception {
            TCDeviceBean tCDeviceBean = null;
            for (TCDeviceBean tCDeviceBean2 : list) {
                if (this.f65595a.equals(ac0.a.h(tCDeviceBean2.getDeviceId()))) {
                    tCDeviceBean = tCDeviceBean2;
                }
            }
            return tCDeviceBean != null ? QuickSetupCloudRepository.this.k(this.f65595a, tCDeviceBean) : q.h0(Boolean.FALSE);
        }
    }

    class c implements l<List<ThingDevice>, t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TCDeviceBean f65597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65598b;

        c(TCDeviceBean tCDeviceBean, String str) {
            this.f65597a = tCDeviceBean;
            this.f65598b = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<Boolean> apply(List<ThingDevice> list) throws Exception {
            boolean zW = yc0.c.w(this.f65597a.getDeviceModel());
            boolean z11 = yc0.c.z(this.f65597a.getDeviceModel());
            ArrayList arrayList = new ArrayList();
            ThingDevice thingDeviceB = null;
            ThingDevice thingDevice = null;
            for (ThingDevice thingDevice2 : list) {
                if (this.f65598b.equals(((zW || z11) && !ac0.b.d(thingDevice2.getOriginalThingName())) ? ac0.a.h(thingDevice2.getOriginalThingName()) : ac0.a.h(thingDevice2.getThingName()))) {
                    arrayList.add(thingDevice2);
                    thingDevice = thingDevice2;
                }
            }
            if (thingDevice == null) {
                return q.h0(Boolean.FALSE);
            }
            BaseALIoTDevice baseALIoTDeviceS2 = QuickSetupCloudRepository.this.f65590j.s2(this.f65597a);
            baseALIoTDeviceS2.setThingDevice(thingDevice);
            if (zW || z11) {
                if (zW) {
                    thingDeviceB = g.d(thingDevice);
                } else if (z11) {
                    thingDeviceB = g.b(thingDevice);
                }
                if (thingDeviceB != null) {
                    ALIoTDevice aLIoTDevice = new ALIoTDevice(this.f65597a);
                    aLIoTDevice.setThingDevice(thingDeviceB);
                    QuickSetupCloudRepository.this.f65590j.u3((ALIoTDevice) QuickSetupCloudRepository.this.f65590j.N1(aLIoTDevice, true));
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    QuickSetupCloudRepository.this.f65590j.u3((ALIoTDevice) QuickSetupCloudRepository.this.f65590j.N1(new ALIoTDevice((ThingDevice) it.next()), true));
                }
            }
            return QuickSetupCloudRepository.this.n(baseALIoTDeviceS2);
        }
    }

    public QuickSetupCloudRepository(zp.a aVar) {
        super(aVar);
        p7.b bVarC = s7.b.c(aVar);
        this.f65590j = (TPIoTClientManager) bVarC.a(TPIoTClientManager.class);
        this.f65591k = (TCDeviceRepository) bVarC.a(TCDeviceRepository.class);
        this.f65592l = (ThingCloudRepository) bVarC.a(ThingCloudRepository.class);
    }

    private q<List<TCDeviceBean>> l() {
        return this.f65591k.v().R0(jf0.a.c());
    }

    private q<List<ThingDevice>> m() {
        return this.f65592l.U().R0(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t<Boolean> n(BaseALIoTDevice baseALIoTDevice) {
        TPIoTClientManager tPIoTClientManager = this.f65590j;
        TPBaseDeviceContext tPBaseDeviceContextO3 = tPIoTClientManager.o3(tPIoTClientManager.N1(baseALIoTDevice, true));
        return (TextUtils.isEmpty(tPBaseDeviceContextO3.getThingUrl()) || TextUtils.isEmpty(tPBaseDeviceContextO3.getThingName())) ? q.h0(Boolean.FALSE) : this.f65592l.A0(tPBaseDeviceContextO3.getThingUrl(), tPBaseDeviceContextO3.getThingName()).z0(1L).i0(new l() { // from class: s10.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return QuickSetupCloudRepository.o((ThingRealTimeInfo) obj);
            }
        }).G(new e()).E(new d()).t0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean o(ThingRealTimeInfo thingRealTimeInfo) throws Exception {
        return Boolean.TRUE;
    }

    public q<Boolean> i(String str) {
        return l().P(new b(str));
    }

    public q<Boolean> j(String str) {
        return l().i0(new a(str));
    }

    public q<Boolean> k(String str, TCDeviceBean tCDeviceBean) {
        return m().P(new c(tCDeviceBean, str));
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
        }
    }

    class e implements df0.g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
        }
    }
}
