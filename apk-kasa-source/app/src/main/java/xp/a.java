package xp;

import androidx.annotation.NonNull;
import com.tplink.iot.cloud.bean.account.params.AccountCommonConfigParams;
import com.tplink.iot.cloud.bean.account.result.AccountCommonConfigResult;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthResult;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import com.tplink.iot.cloud.bean.aclauth.result.OtherAppThingsResult;
import com.tplink.iot.cloud.bean.auth.params.AuthParams;
import com.tplink.iot.cloud.bean.auth.result.AuthResult;
import com.tplink.iot.cloud.bean.auth.result.ServerInfoResult;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.common.IoTRequestBody;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.family.common.RoomOrderInfo;
import com.tplink.iot.cloud.bean.family.common.RoomThingsOrder;
import com.tplink.iot.cloud.bean.family.params.FamilyCategoryOrderParams;
import com.tplink.iot.cloud.bean.family.params.FamilyRoomThingOrderParams;
import com.tplink.iot.cloud.bean.family.params.ThingFamilyParams;
import com.tplink.iot.cloud.bean.family.result.FamilyCategoryOrderResult;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.params.GroupThingGroupListParams;
import com.tplink.iot.cloud.bean.group.params.GroupThingListParams;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationResult;
import com.tplink.iot.cloud.bean.push.params.IoTSubscribeMsgParams;
import com.tplink.iot.cloud.bean.regioncode.params.RegionCodeParams;
import com.tplink.iot.cloud.bean.regioncode.result.ModifyRegionResult;
import com.tplink.iot.cloud.bean.share.device.DeviceOwnerInfoResult;
import com.tplink.iot.cloud.bean.share.device.DeviceUserListResult;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUserRoleListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceUsersParams;
import com.tplink.iot.cloud.bean.share.result.DeviceShareActionHandleListResult;
import com.tplink.iot.cloud.bean.share.result.DeviceShareLaunchResult;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceListResult;
import com.tplink.iot.cloud.bean.smart.common.GeofencingStatus;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.common.TerminalEvent;
import com.tplink.iot.cloud.bean.smart.result.SmartExecResult;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingMsgPushSettings;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleAwayMode;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleLightEffect;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleSchedule;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleTimer;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.params.SubThingAddListParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingCategoryScanParams;
import com.tplink.iot.cloud.bean.thing.params.SubThingQuickSetupInfoListParams;
import com.tplink.iot.cloud.bean.thing.params.ThingBatchUnbindParams;
import com.tplink.iot.cloud.bean.thing.params.ThingCommonDeviceParams;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.params.ThingLightingEffectParams;
import com.tplink.iot.cloud.bean.thing.params.ThingRuleDeleteParams;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.params.ThingShadowUpdateParams;
import com.tplink.iot.cloud.bean.thing.result.ControlledDeviceResult;
import com.tplink.iot.cloud.bean.thing.result.DetailReportsResult;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.OverallReportsResult;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.cloud.bean.thing.result.SubThingSettingResultListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingBatchUnbindResult;
import com.tplink.iot.cloud.bean.thing.result.ThingCommonDeviceResult;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.iot.cloud.bean.thing.result.ThingEventLogResult;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataResult;
import com.tplink.iot.cloud.bean.thing.result.ThingPanoramaViewResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceResult;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceSyncResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowListResult;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowUpdateResult;
import com.tplink.iot.cloud.bean.thing.result.ThingSupportInfoResult;
import java.util.List;
import o7.b;
import okhttp3.MultipartBody;
import yp.c;
import yp.d;
import yp.e;
import yp.f;
import yp.g;
import yp.h;
import yp.i;
import yp.j;
import yp.k;
import yp.l;
import yp.n;
import yp.o;
import yp.p;
import ze0.q;

/* JADX INFO: compiled from: IoTCloudClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends b implements d, yp.b, g, o, p, f, c, e, i, n, j, k, l, h, yp.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f92870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private yp.b f92871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f92872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o f92873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p f92874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f92875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f92876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f92877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i f92878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f92879m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f92880n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k f92881o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private l f92882p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h f92883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private yp.a f92884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private zp.b f92885s;

    public a(@NonNull String str, @NonNull zp.b bVar) {
        super(str + bVar.d(), bVar.d());
        this.f92885s = bVar;
        this.f92870d = (d) w1(d.class);
        this.f92871e = (yp.b) w1(yp.b.class);
        this.f92872f = (g) w1(g.class);
        this.f92873g = (o) w1(o.class);
        this.f92874h = (p) w1(p.class);
        this.f92875i = (f) w1(f.class);
        this.f92876j = (c) w1(c.class);
        this.f92877k = (e) w1(e.class);
        this.f92878l = (i) w1(i.class);
        this.f92879m = (n) w1(n.class);
        this.f92880n = (j) w1(j.class);
        this.f92882p = (l) w1(l.class);
        this.f92881o = (k) w1(k.class);
        this.f92883q = (h) w1(h.class);
        this.f92884r = (yp.a) w1(yp.a.class);
    }

    @Override // yp.g
    public ze0.a A(String str, String str2, String str3, FamilyRoomThingOrderParams familyRoomThingOrderParams) {
        return this.f92872f.A(str, str2, str3, familyRoomThingOrderParams);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> A0(String str, String str2, ThingRuleSchedule thingRuleSchedule) {
        return this.f92874h.A0(str, str2, thingRuleSchedule);
    }

    @Override // yp.i
    public ze0.a B(String str, GroupThingGroupListParams groupThingGroupListParams) {
        return this.f92878l.B(str, groupThingGroupListParams);
    }

    @Override // yp.h
    public q<PageListResult<Place>> B0(String str, int i11, int i12, List<String> list) {
        return this.f92883q.B0(str, i11, i12, list);
    }

    @Override // yp.p
    public ze0.a C(String str, String str2, Integer num, com.google.gson.h hVar) {
        return this.f92874h.C(str, str2, num, hVar);
    }

    @Override // yp.g
    public q<RoomInfo> C0(String str, String str2, RoomInfo roomInfo) {
        return this.f92872f.C0(str, str2, roomInfo);
    }

    @Override // yp.g
    public ze0.a D(String str, String str2) {
        return this.f92872f.D(str, str2);
    }

    @Override // yp.b
    public q<OtherAppThingsResult> D0(String str) {
        return this.f92871e.D0(str);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> E(String str, String str2, String str3, ThingRuleLightEffect thingRuleLightEffect) {
        return this.f92874h.E(str, str2, str3, thingRuleLightEffect);
    }

    @Override // yp.p
    public q<SubThingSettingResultListResult> E0(String str, String str2, SubThingQuickSetupInfoListParams subThingQuickSetupInfoListParams) {
        return this.f92874h.E0(str, str2, subThingQuickSetupInfoListParams);
    }

    @Override // yp.o
    public q<SmartExecResult> F(String str, String str2) {
        return this.f92873g.F(str, str2);
    }

    @Override // yp.h
    public ze0.a F0(String str, TerminalEvent terminalEvent) {
        return this.f92883q.F0(str, terminalEvent);
    }

    @Override // yp.p
    public q<ThingSupportInfoResult> G(String str, String str2, String str3) {
        return this.f92874h.G(str, str2, str3);
    }

    @Override // yp.b
    public q<AclAuthResult> G0(String str) {
        return this.f92871e.G0(str);
    }

    @Override // yp.n
    public q<ShareDeviceListResult> H(String str, int i11, int i12, String str2, String str3, String str4) {
        return this.f92879m.H(str, i11, i12, str2, str3, str4);
    }

    @Override // yp.o
    public ze0.a H0(String str, String str2) {
        return this.f92873g.H0(str, str2);
    }

    @Override // yp.n
    public ze0.a I(String str, DeviceUserRoleListParams deviceUserRoleListParams) {
        return this.f92879m.I(str, deviceUserRoleListParams);
    }

    @Override // yp.o
    public q<PageListResult<SmartInfo>> I0(String str, int i11, int i12) {
        return this.f92873g.I0(str, i11, i12);
    }

    @Override // yp.p
    public q<PageListResult<com.google.gson.h>> J(String str, int i11, int i12, String str2, String str3) {
        return this.f92874h.J(str, i11, i12, str2, str3);
    }

    @Override // yp.p
    public ze0.a J0(String str, String str2) {
        return this.f92874h.J0(str, str2);
    }

    @Override // yp.p
    public q<ThingHistoryDataResult> K(String str, String str2, String str3, String str4, Long l11, Integer num) {
        return this.f92874h.K(str, str2, str3, str4, l11, num);
    }

    @Override // yp.b
    public q<AclAuthResult> K0(String str) {
        return this.f92871e.K0(str);
    }

    @Override // yp.p
    public q<com.google.gson.h> L(String str, String str2, String str3, com.google.gson.h hVar) {
        return this.f92874h.L(str, str2, str3, hVar);
    }

    @Override // yp.g
    public q<FamilyInfo> L0(String str, FamilyInfo familyInfo) {
        return this.f92872f.L0(str, familyInfo);
    }

    @Override // yp.g
    public q<PageListResult<FamilyInfo>> M(String str, int i11, int i12) {
        return this.f92872f.M(str, i11, i12);
    }

    @Override // yp.j
    public ze0.a M0(String str, IoTSubscribeMsgParams ioTSubscribeMsgParams) {
        return this.f92880n.M0(str, ioTSubscribeMsgParams);
    }

    @Override // yp.h
    public q<GeofencingStatus> N(String str, String str2) {
        return this.f92883q.N(str, str2);
    }

    @Override // yp.g
    public q<FamilyCategoryOrderResult> N0(String str, String str2) {
        return this.f92872f.N0(str, str2);
    }

    @Override // yp.p
    public q<ThingPanoramaViewResult> O(String str, String str2) {
        return this.f92874h.O(str, str2);
    }

    @Override // yp.h
    public ze0.a O0(String str, String str2) {
        return this.f92883q.O0(str, str2);
    }

    @Override // yp.p
    public ze0.a P(String str, String str2) {
        return this.f92874h.P(str, str2);
    }

    @Override // yp.l
    public q<ModifyRegionResult> P0(String str, RegionCodeParams regionCodeParams) {
        return this.f92882p.P0(str, regionCodeParams);
    }

    @Override // yp.p
    public q<com.google.gson.h> Q(String str, String str2, IoTRequestBody<com.google.gson.h> ioTRequestBody) {
        return this.f92874h.Q(str, str2, ioTRequestBody);
    }

    @Override // yp.g
    public ze0.a Q0(String str, String str2, RoomOrderInfo roomOrderInfo) {
        return this.f92872f.Q0(str, str2, roomOrderInfo);
    }

    @Override // yp.p
    public ze0.a R(String str, String str2, ThingSetting thingSetting) {
        return this.f92874h.R(str, str2, thingSetting);
    }

    @Override // yp.p
    public q<ThingComponentResult> R0(String str, String str2) {
        return this.f92874h.R0(str, str2);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> S(String str, String str2, ThingRuleTimer thingRuleTimer) {
        return this.f92874h.S(str, str2, thingRuleTimer);
    }

    @Override // yp.p
    public q<ThingUsage> S0(String str, String str2) {
        return this.f92874h.S0(str, str2);
    }

    @Override // yp.i
    public ze0.a T(String str, String... strArr) {
        return this.f92878l.T(str, strArr);
    }

    @Override // yp.p
    public ze0.a T0(String str, String str2, SubThingCategoryScanParams subThingCategoryScanParams) {
        return this.f92874h.T0(str, str2, subThingCategoryScanParams);
    }

    @Override // yp.p
    public q<OverallReportsResult> U(String str, String str2, int i11, long j11) {
        return this.f92874h.U(str, str2, i11, j11);
    }

    @Override // yp.p
    public q<ThingEventLogResult> U0(String str, String str2, Long l11, Long l12, int i11, String str3, String str4, String str5) {
        return this.f92874h.U0(str, str2, l11, l12, i11, str3, str4, str5);
    }

    @Override // yp.g
    public ze0.a V(String str, ThingFamilyParams thingFamilyParams) {
        return this.f92872f.V(str, thingFamilyParams);
    }

    @Override // yp.p
    public q<ThingMsgPushSettings> V0(String str, String str2, String str3) {
        return this.f92874h.V0(str, str2, str3);
    }

    @Override // yp.p
    public q<ThingShadowListResult> W0(String str, String... strArr) {
        return this.f92874h.W0(str, strArr);
    }

    @Override // yp.p
    public q<FirmwareDownloadState> X(String str, String str2) {
        return this.f92874h.X(str, str2);
    }

    @Override // yp.d
    public q<ServerInfoResult> X0(String str) {
        return this.f92870d.X0(str);
    }

    @Override // yp.n
    public q<DeviceOwnerInfoResult> Y(String str, String str2, boolean z11) {
        return this.f92879m.Y(str, str2, z11);
    }

    @Override // yp.p
    public q<ThingNextEvent> Y0(String str, String str2) {
        return this.f92874h.Y0(str, str2);
    }

    @Override // yp.o
    public q<PageListResult<SmartTemplate>> Z(String str, String str2, int i11, int i12, boolean z11) {
        return this.f92873g.Z(str, str2, i11, i12, z11);
    }

    @Override // yp.p
    public ze0.a Z0(String str, String str2, com.google.gson.h hVar) {
        return this.f92874h.Z0(str, str2, hVar);
    }

    @Override // yp.p
    public q<ThingSetting> a0(String str, String str2) {
        return this.f92874h.a0(str, str2);
    }

    @Override // yp.p
    public q<List<ThingNextEvent>> a1(String str, String str2) {
        return this.f92874h.a1(str, str2);
    }

    @Override // yp.p
    public q<ThingFirmware> b0(String str, String str2) {
        return this.f92874h.b0(str, str2);
    }

    @Override // yp.d
    public q<AuthResult> b1(String str, AuthParams authParams) {
        return this.f92870d.b1(str, authParams);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> c0(String str, String str2, ThingRuleAwayMode thingRuleAwayMode) {
        return this.f92874h.c0(str, str2, thingRuleAwayMode);
    }

    @Override // yp.o
    public ze0.a c1(String str, SmartInfo smartInfo) {
        return this.f92873g.c1(str, smartInfo);
    }

    @Override // yp.p
    public q<ThingRuleListResult<ThingRuleSchedule>> d(String str, String str2, int i11) {
        return this.f92874h.d(str, str2, i11);
    }

    @Override // yp.i
    public ze0.a d0(String str, List<String> list, GroupInfo groupInfo) {
        return this.f92878l.d0(str, list, groupInfo);
    }

    @Override // yp.p
    public q<com.google.gson.h> d1(String str, ThingLightingEffectParams thingLightingEffectParams) {
        return this.f92874h.d1(str, thingLightingEffectParams);
    }

    @Override // yp.p
    public q<ControlledDeviceResult> e0(String str, String str2) {
        return this.f92874h.e0(str, str2);
    }

    @Override // yp.p
    public q<PageListResult<com.google.gson.h>> e1(String str, int i11, int i12, String str2, String str3) {
        return this.f92874h.e1(str, i11, i12, str2, str3);
    }

    @Override // yp.p
    public q<com.google.gson.h> f0(String str, String str2) {
        return this.f92874h.f0(str, str2);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> f1(String str, String str2, String str3, ThingRuleTimer thingRuleTimer) {
        return this.f92874h.f1(str, str2, str3, thingRuleTimer);
    }

    @Override // yp.k
    public q<MigrationResult> g(String str, MigrationParams migrationParams) {
        return this.f92881o.g(str, migrationParams);
    }

    @Override // yp.k
    public q<MigrationResult> g0(String str) {
        return this.f92881o.g0(str);
    }

    @Override // yp.p
    public q<ThingHistoryDataResult> g1(String str, String str2, String str3, String str4, Long l11) {
        return this.f92874h.g1(str, str2, str3, str4, l11);
    }

    @Override // yp.g
    public q<PageListResult<RoomThingsOrder>> h(String str, String str2, int i11, int i12, String str3) {
        return this.f92872f.h(str, str2, i11, i12, str3);
    }

    @Override // yp.i
    public ze0.a h0(String str, GroupInfo groupInfo) {
        return this.f92878l.h0(str, groupInfo);
    }

    @Override // yp.p
    public q<ThingModel> h1(String str, String str2) {
        return this.f92874h.h1(str, str2);
    }

    @Override // yp.g
    public ze0.a i(String str, String str2, FamilyCategoryOrderParams familyCategoryOrderParams) {
        return this.f92872f.i(str, str2, familyCategoryOrderParams);
    }

    @Override // yp.p
    public q<NextEvent> i0(String str, String str2) {
        return this.f92874h.i0(str, str2);
    }

    @Override // yp.g
    public ze0.a i1(String str, String str2, String str3) {
        return this.f92872f.i1(str, str2, str3);
    }

    @Override // yp.p
    public ze0.a j(String str, String str2, SubThingAddListParams subThingAddListParams) {
        return this.f92874h.j(str, str2, subThingAddListParams);
    }

    @Override // yp.o
    public ze0.a j0(String str) {
        return this.f92873g.j0(str);
    }

    @Override // yp.a
    public ze0.a j1(String str, AccountCommonConfigParams accountCommonConfigParams) {
        return this.f92884r.j1(str, accountCommonConfigParams);
    }

    @Override // yp.n
    public q<DeviceShareLaunchResult> k(String str, DeviceShareListParams deviceShareListParams) {
        return this.f92879m.k(str, deviceShareListParams);
    }

    @Override // yp.h
    public ze0.a k0(String str, String str2) {
        return this.f92883q.k0(str, str2);
    }

    @Override // yp.n
    public q<DeviceUserListResult> k1(String str, String str2, boolean z11) {
        return this.f92879m.k1(str, str2, z11);
    }

    @Override // yp.p
    public q<ThingServiceSyncResult> l(String str, String str2, ThingServiceParams thingServiceParams) {
        return this.f92874h.l(str, str2, thingServiceParams);
    }

    @Override // yp.p
    public q<List<ThingBatchUnbindResult>> l0(String str, ThingBatchUnbindParams thingBatchUnbindParams) {
        return this.f92874h.l0(str, thingBatchUnbindParams);
    }

    @Override // yp.p
    public q<ThingCommonDeviceResult> l1(String str, ThingCommonDeviceParams thingCommonDeviceParams) {
        return this.f92874h.l1(str, thingCommonDeviceParams);
    }

    @Override // yp.p
    public q<com.google.gson.h> m0(String str, ThingLightingEffectParams thingLightingEffectParams) {
        return this.f92874h.m0(str, thingLightingEffectParams);
    }

    @Override // yp.a
    public q<AccountCommonConfigResult> m1(String str, List<String> list) {
        return this.f92884r.m1(str, list);
    }

    @Override // yp.h
    public ze0.a n(String str, String str2) {
        return this.f92883q.n(str, str2);
    }

    @Override // yp.b
    public q<AclAuthStatusResult> n0(String str) {
        return this.f92871e.n0(str);
    }

    @Override // yp.p
    public q<PageListResult<com.google.gson.h>> n1(String str, int i11, int i12, String str2, String str3) {
        return this.f92874h.n1(str, i11, i12, str2, str3);
    }

    @Override // yp.p
    public q<ThingRuleListResult<ThingRuleAwayMode>> o(String str, String str2, int i11) {
        return this.f92874h.o(str, str2, i11);
    }

    @Override // yp.p
    public q<ThingRuleListResult<SmartControlScheduleRules>> o0(String str, String str2, int i11, String str3) {
        return this.f92874h.o0(str, str2, i11, str3);
    }

    @Override // yp.p
    public ze0.a o1(String str, String str2) {
        return this.f92874h.o1(str, str2);
    }

    @Override // yp.p
    public q<ThingRealTimeInfo> p(String str, String str2) {
        return this.f92874h.p(str, str2);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> p0(String str, String str2, String str3, ThingRuleSchedule thingRuleSchedule) {
        return this.f92874h.p0(str, str2, str3, thingRuleSchedule);
    }

    @Override // yp.c
    public q<AsyncResult> p1(String str, String str2) {
        return this.f92876j.p1(str, str2);
    }

    @Override // yp.n
    public ze0.a q(String str, String str2, DeviceUsersParams deviceUsersParams) {
        return this.f92879m.q(str, str2, deviceUsersParams);
    }

    @Override // yp.o
    public q<PageListResult<SmartLog>> q0(String str, int i11, int i12, Integer num, Integer num2) {
        return this.f92873g.q0(str, i11, i12, num, num2);
    }

    @Override // yp.p
    public ze0.a q1(String str, String str2, ThingRuleDeleteParams thingRuleDeleteParams) {
        return this.f92874h.q1(str, str2, thingRuleDeleteParams);
    }

    @Override // yp.p
    public ze0.a r(String str, String str2, ThingMsgPushSettings thingMsgPushSettings) {
        return this.f92874h.r(str, str2, thingMsgPushSettings);
    }

    @Override // yp.p
    public q<ThingHistoryDataReportResult> r0(String str, String str2, String str3, ThingHistoryDataReportParams thingHistoryDataReportParams) {
        return this.f92874h.r0(str, str2, str3, thingHistoryDataReportParams);
    }

    @Override // yp.p
    public ze0.a r1(String str, String str2, int i11, MultipartBody.Part part) {
        return this.f92874h.r1(str, str2, i11, part);
    }

    @Override // yp.p
    public ze0.a s(String str, String str2) {
        return this.f92874h.s(str, str2);
    }

    @Override // yp.p
    public q<PageListResult<ThingInfo>> s0(String str, int i11, int i12, String str2) {
        return this.f92874h.s0(str, i11, i12, str2);
    }

    @Override // yp.i
    public q<PageListResult<GroupInfo>> s1(String str, int i11, int i12, String... strArr) {
        return this.f92878l.s1(str, i11, i12, strArr);
    }

    @Override // yp.n
    public q<DeviceShareActionHandleListResult> t0(String str, DeviceShareActionListParams deviceShareActionListParams) {
        return this.f92879m.t0(str, deviceShareActionListParams);
    }

    @Override // yp.p
    public q<ThingDetail> t1(String str, String str2) {
        return this.f92874h.t1(str, str2);
    }

    @Override // yp.b
    public q<PageListResult<ThingInfo>> u(String str, int i11, int i12) {
        return this.f92871e.u(str, i11, i12);
    }

    @Override // yp.p
    public q<ThingServiceResult> u0(String str, String str2, ThingServiceParams thingServiceParams) {
        return this.f92874h.u0(str, str2, thingServiceParams);
    }

    @Override // yp.p
    public q<ThingShadowUpdateResult> u1(String str, String str2, ThingShadowUpdateParams thingShadowUpdateParams) {
        return this.f92874h.u1(str, str2, thingShadowUpdateParams);
    }

    @Override // yp.p
    public q<ThingRuleListResult<ThingRuleTimer>> v(String str, String str2, int i11) {
        return this.f92874h.v(str, str2, i11);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> v0(String str, String str2, String str3, EditSchedule editSchedule) {
        return this.f92874h.v0(str, str2, str3, editSchedule);
    }

    @Override // yp.p
    public q<com.google.gson.h> w(String str, String str2, String str3) {
        return this.f92874h.w(str, str2, str3);
    }

    @Override // yp.p
    public q<ThingRuleUpdateResult> w0(String str, String str2, String str3, ThingRuleAwayMode thingRuleAwayMode) {
        return this.f92874h.w0(str, str2, str3, thingRuleAwayMode);
    }

    @Override // yp.p
    public q<DetailReportsResult> x(String str, String str2, int i11, long j11) {
        return this.f92874h.x(str, str2, i11, j11);
    }

    @Override // yp.o
    public ze0.a x0(String str, String str2) {
        return this.f92873g.x0(str, str2);
    }

    public zp.b x1() {
        return this.f92885s;
    }

    @Override // yp.i
    public ze0.a y(String str, String str2, GroupThingListParams groupThingListParams) {
        return this.f92878l.y(str, str2, groupThingListParams);
    }

    @Override // yp.g
    public ze0.a y0(String str, ThingFamilyParams thingFamilyParams) {
        return this.f92872f.y0(str, thingFamilyParams);
    }

    public void y1(String str) {
        this.f92885s.n(str);
    }

    @Override // yp.p
    public q<ThingRuleListResult<ThingRuleLightEffect>> z(String str, String str2, int i11) {
        return this.f92874h.z(str, str2, i11);
    }

    @Override // yp.p
    public q<SubThingScanListResult> z0(String str, String str2) {
        return this.f92874h.z0(str, str2);
    }
}
