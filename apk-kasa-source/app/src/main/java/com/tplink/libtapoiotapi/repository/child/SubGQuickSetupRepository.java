package com.tplink.libtapoiotapi.repository.child;

import com.tplink.iot.cloud.bean.thing.params.SubThingAddListParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingCategoryScanParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingQuickSetupInfoListParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingQuickSetupInfoParams;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.cloud.bean.thing.result.SubThingSettingResultListResult;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubRequest;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public class SubGQuickSetupRepository extends AbstractThingRepository {
    public SubGQuickSetupRepository(ThingContext thingContext) {
        super(thingContext, LocalIoTBaseDevice.class, DeviceRunningInfoResult.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e H1(SubThingAddListParams subThingAddListParams, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.J(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), subThingAddListParams) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e I1(SubThingCategoryScanParams subThingCategoryScanParams, Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.I(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), subThingCategoryScanParams) : ze0.a.p(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InheritInfoResult J1(SubThingSettingResultListResult subThingSettingResultListResult) throws Exception {
        return (InheritInfoResult) q30.b.a(subThingSettingResultListResult, 0, InheritInfoResult.class).getResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t K1(String str, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.q.L(th2);
        }
        return this.mThingCloudRepository.i1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), new SubThingQuickSetupInfoListParams(Collections.singletonList(new SubThingQuickSetupInfoParams(str, xc0.b.j(new IoTSubRequest("get_inherit_info", null)))))).i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.d5
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQuickSetupRepository.J1((SubThingSettingResultListResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t L1(Throwable th2) throws Exception {
        return tryRemote(th2) ? this.mThingCloudRepository.j0(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName()) : ze0.q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e M1(InheritInfoParams inheritInfoParams, String str, Throwable th2) throws Exception {
        if (!tryRemote(th2)) {
            return ze0.a.p(th2);
        }
        return this.mThingCloudRepository.i1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), new SubThingQuickSetupInfoListParams(Collections.singletonList(new SubThingQuickSetupInfoParams(str, xc0.b.j(new IoTSubRequest("set_inherit_info", inheritInfoParams)))))).b0();
    }

    public ze0.a C1(final SubThingAddListParams subThingAddListParams) {
        return postRequest("add_child_device_list", subThingAddListParams, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.z4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67449a.H1(subThingAddListParams, (Throwable) obj);
            }
        });
    }

    public ze0.a D1(final SubThingCategoryScanParams subThingCategoryScanParams) {
        return postRequest("begin_scanning_child_device", subThingCategoryScanParams, Boolean.class).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.a5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67111a.I1(subThingCategoryScanParams, (Throwable) obj);
            }
        });
    }

    public SubThingQuickSetupInfoParams E1(String str, String str2, String str3) {
        return new SubThingQuickSetupInfoParams(str, xc0.b.j(new IoTSubRequest("set_device_info", new DeviceInfoParams(str2, str3))));
    }

    public ze0.q<InheritInfoResult> F1(final String str) {
        return postRequestChild("get_inherit_info", (Object) null, InheritInfoResult.class, str).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.y4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67436a.K1(str, (Throwable) obj);
            }
        });
    }

    public ze0.q<SubThingScanListResult> G1(SubThingCategoryScanParams subThingCategoryScanParams) {
        return postRequest("get_scan_child_device_list", subThingCategoryScanParams, SubThingScanListResult.class).q0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.b5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67127a.L1((Throwable) obj);
            }
        });
    }

    public ze0.a N1(SubThingQuickSetupInfoListParams subThingQuickSetupInfoListParams) {
        return this.mThingCloudRepository.i1(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), subThingQuickSetupInfoListParams).b0();
    }

    public ze0.a O1(DeviceInfoParams deviceInfoParams, String str) {
        return postRequestChild("set_device_info", deviceInfoParams, Boolean.class, str).b0();
    }

    public ze0.a P1(final String str, boolean z11) {
        final InheritInfoParams inheritInfoParams = new InheritInfoParams(z11);
        return postRequestChild("set_inherit_info", inheritInfoParams, Boolean.class, str).b0().x(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.c5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67144a.M1(inheritInfoParams, str, (Throwable) obj);
            }
        });
    }

    public ze0.a Q1() {
        return postRequest("end_scan_child_device", Boolean.class).b0();
    }
}
