package com.tplink.iot.view.ipcamera.preview.mode;

import com.tplink.libtapocameraapi.repo.HomeAwayModeRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: HomeAwayModeManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "cameraComponent", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtapocameranetwork/model/CameraComponent;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class HomeAwayModeManager$sendCommand$4$detectDisposable$2 extends Lambda implements yf0.l<CameraComponent, ze0.t<? extends Boolean>> {
    final /* synthetic */ ALCameraDevice $cameraDevice;
    final /* synthetic */ String $deviceIdMD5;
    final /* synthetic */ HomeAwayModeRepository $homeAwayRepository;
    final /* synthetic */ com.tplink.libtpmediaother.database.model.e $info;
    final /* synthetic */ h80.a<Boolean> $isSubscribed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeAwayModeManager$sendCommand$4$detectDisposable$2(h80.a<Boolean> aVar, String str, com.tplink.libtpmediaother.database.model.e eVar, HomeAwayModeRepository homeAwayModeRepository, ALCameraDevice aLCameraDevice) {
        super(1);
        this.$isSubscribed = aVar;
        this.$deviceIdMD5 = str;
        this.$info = eVar;
        this.$homeAwayRepository = homeAwayModeRepository;
        this.$cameraDevice = aLCameraDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean c(Boolean configs, Boolean plans, Boolean regions) {
        kotlin.jvm.internal.j.h(configs, "configs");
        kotlin.jvm.internal.j.h(plans, "plans");
        kotlin.jvm.internal.j.h(regions, "regions");
        return Boolean.valueOf(configs.booleanValue() && plans.booleanValue() && regions.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Boolean d(com.tplink.libtapocameranetwork.bean.ALCameraDevice r1, java.lang.Boolean r2, java.lang.Boolean r3, java.lang.Boolean r4, java.lang.Boolean r5) {
        /*
            java.lang.String r0 = "notificationSubscribe"
            kotlin.jvm.internal.j.h(r2, r0)
            java.lang.String r0 = "configs"
            kotlin.jvm.internal.j.h(r3, r0)
            java.lang.String r0 = "plans"
            kotlin.jvm.internal.j.h(r4, r0)
            java.lang.String r0 = "regions"
            kotlin.jvm.internal.j.h(r5, r0)
            boolean r3 = r3.booleanValue()
            r0 = 0
            if (r3 == 0) goto L3c
            boolean r3 = r4.booleanValue()
            if (r3 == 0) goto L3c
            boolean r3 = r5.booleanValue()
            if (r3 == 0) goto L3c
            boolean r2 = r2.booleanValue()
            r3 = 1
            if (r2 != 0) goto L3b
            if (r1 == 0) goto L38
            boolean r1 = r1.isRemote()
            if (r1 != r3) goto L38
            r1 = r3
            goto L39
        L38:
            r1 = r0
        L39:
            if (r1 != 0) goto L3c
        L3b:
            r0 = r3
        L3c:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager$sendCommand$4$detectDisposable$2.d(com.tplink.libtapocameranetwork.bean.ALCameraDevice, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean):java.lang.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0094  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.tplink.libtapocameraapi.repo.HomeAwayModeRepository] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [com.tplink.libtapocameranetwork.model.AlarmPlanInfo] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [com.tplink.libtapocameranetwork.model.BatCamAlarmPlan] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [com.tplink.libtapocameranetwork.model.MsgPushPlanInfo] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2, types: [com.tplink.libtapocameranetwork.model.ArmScheduleInfo] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.tplink.libtapocameraapi.repo.HomeAwayModeRepository] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [com.tplink.libtapocameranetwork.model.ArmScheduleInfo] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tplink.libtapocameraapi.repo.HomeAwayModeRepository] */
    /* JADX WARN: Type inference failed for: r45v0 */
    /* JADX WARN: Type inference failed for: r45v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r45v2 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // yf0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ze0.t<? extends java.lang.Boolean> invoke(com.tplink.libtapocameranetwork.model.CameraComponent r49) {
        /*
            Method dump skipped, instruction units count: 1361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager$sendCommand$4$detectDisposable$2.invoke(com.tplink.libtapocameranetwork.model.CameraComponent):ze0.t");
    }
}
