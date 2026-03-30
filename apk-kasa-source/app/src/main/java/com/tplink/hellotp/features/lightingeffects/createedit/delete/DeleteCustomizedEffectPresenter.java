package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import com.tplink.hellotp.features.lightingeffects.createedit.delete.c;
import com.tplink.hellotp.util.b0;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: DeleteCustomizedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001/B'\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b,\u0010-J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\bJ%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016J\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteCustomizedEffectPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/a;", "", "deletedEffectId", "Lyh/a;", "L8", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "replacementEffectId", "N8", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "predefinedEffect", "O8", "M8", "effectId", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", "P8", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "deletedEffect", "replacementEffect", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "K8", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lpf0/j;", "e3", "c0", "R0", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "d", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "e", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "syncDeviceEffectsInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "f", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "getLightingEffectUsageInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;)V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeleteCustomizedEffectPresenter extends com.tplink.hellotp.ui.mvp.e<b> implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f18108i;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a getLightingEffectUsageInteractor;

    static {
        String simpleName = DeleteCustomizedEffectPresenter.class.getSimpleName();
        j.g(simpleName, "DeleteCustomizedEffectPr…er::class.java.simpleName");
        f18108i = simpleName;
    }

    public DeleteCustomizedEffectPresenter(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a getLightingEffectUsageInteractor) {
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        j.h(getLightingEffectUsageInteractor, "getLightingEffectUsageInteractor");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.syncDeviceEffectsInteractor = syncDeviceEffectsInteractor;
        this.getLightingEffectUsageInteractor = getLightingEffectUsageInteractor;
        lightingEffectsRepository.c(this);
        syncDeviceEffectsInteractor.c(this);
        getLightingEffectUsageInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K8(com.tplinkra.lightingeffects.model.CustomizedEffect r18, com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect r19, kotlin.coroutines.c<? super com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteEffectResult> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter.K8(com.tplinkra.lightingeffects.model.CustomizedEffect, com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object L8(java.lang.String r11, kotlin.coroutines.c<? super yh.LightingEffectItemViewModel> r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$createDeletedEffectViewModel$1
            if (r0 == 0) goto L13
            r0 = r12
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$createDeletedEffectViewModel$1 r0 = (com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$createDeletedEffectViewModel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$createDeletedEffectViewModel$1 r0 = new com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$createDeletedEffectViewModel$1
            r0.<init>(r10, r12)
        L18:
            r4 = r0
            java.lang.Object r12 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r11 = r4.L$0
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter r11 = (com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter) r11
            pf0.g.b(r12)
            goto L4b
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            pf0.g.b(r12)
            com.tplink.hellotp.data.lightingeffects.b r1 = r10.lightingEffectsRepository
            r3 = 0
            r5 = 2
            r6 = 0
            r4.L$0 = r10
            r4.label = r2
            r2 = r11
            java.lang.Object r12 = com.tplink.hellotp.data.lightingeffects.b.a.a(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L4a
            return r0
        L4a:
            r11 = r10
        L4b:
            r7 = r12
            com.tplinkra.lightingeffects.model.CustomizedEffect r7 = (com.tplinkra.lightingeffects.model.CustomizedEffect) r7
            if (r7 == 0) goto L6f
            com.tplinkra.lightingeffects.model.LightingEffectMeta r11 = r7.getMeta()
            java.lang.String r1 = r11.getAlias()
            java.lang.String r3 = r7.getId()
            yh.a r11 = new yh.a
            r2 = 0
            java.lang.String r12 = "id"
            kotlin.jvm.internal.j.g(r3, r12)
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 40
            r9 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L73
        L6f:
            yh.a r11 = r11.M8()
        L73:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter.L8(java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    private final LightingEffectItemViewModel M8() {
        return new LightingEffectItemViewModel("", null, "", false, false, 0, new CustomizedEffect(), 56, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N8(java.lang.String r25, kotlin.coroutines.c<? super yh.LightingEffectItemViewModel> r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter.N8(java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    private final LightingEffectItemViewModel O8(PredefinedEffect predefinedEffect) {
        String imageUrl = predefinedEffect.getMeta().getImageUrl();
        String strA = imageUrl != null ? b0.INSTANCE.a(imageUrl, this.appConfig.Y()) : null;
        String alias = predefinedEffect.getMeta().getAlias();
        String id2 = predefinedEffect.getId();
        j.g(id2, "id");
        return new LightingEffectItemViewModel(alias, strA, id2, true, false, 0, predefinedEffect, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P8(java.lang.String r11, kotlin.coroutines.c<? super com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect> r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$findEffect$1
            if (r0 == 0) goto L13
            r0 = r12
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$findEffect$1 r0 = (com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$findEffect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$findEffect$1 r0 = new com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$findEffect$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r0.label
            r7 = 2
            r2 = 1
            r9 = 0
            if (r1 == 0) goto L41
            if (r1 == r2) goto L35
            if (r1 != r7) goto L2d
            pf0.g.b(r12)
            goto L7c
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            java.lang.Object r11 = r0.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r1 = r0.L$0
            com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter r1 = (com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter) r1
            pf0.g.b(r12)
            goto L59
        L41:
            pf0.g.b(r12)
            com.tplink.hellotp.data.lightingeffects.b r1 = r10.lightingEffectsRepository
            r3 = 0
            r5 = 2
            r6 = 0
            r0.L$0 = r10
            r0.L$1 = r11
            r0.label = r2
            r2 = r11
            r4 = r0
            java.lang.Object r12 = com.tplink.hellotp.data.lightingeffects.b.a.a(r1, r2, r3, r4, r5, r6)
            if (r12 != r8) goto L58
            return r8
        L58:
            r1 = r10
        L59:
            r2 = r11
            com.tplinkra.lightingeffects.model.CustomizedEffect r12 = (com.tplinkra.lightingeffects.model.CustomizedEffect) r12
            if (r12 == 0) goto L67
            com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect r11 = com.tplink.hellotp.domain.lightingeffects.c.s(r12)
            if (r11 != 0) goto L65
            goto L67
        L65:
            r9 = r11
            goto L84
        L67:
            com.tplink.hellotp.data.lightingeffects.b r1 = r1.lightingEffectsRepository
            r3 = 0
            r4 = 0
            r6 = 4
            r11 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.label = r7
            r5 = r0
            r7 = r11
            java.lang.Object r12 = com.tplink.hellotp.data.lightingeffects.b.a.b(r1, r2, r3, r4, r5, r6, r7)
            if (r12 != r8) goto L7c
            return r8
        L7c:
            com.tplinkra.lightingeffects.model.PredefinedEffect r12 = (com.tplinkra.lightingeffects.model.PredefinedEffect) r12
            if (r12 == 0) goto L84
            com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect r9 = com.tplink.hellotp.domain.lightingeffects.c.t(r12)
        L84:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter.P8(java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.delete.a
    public void R0(String deletedEffectId) {
        j.h(deletedEffectId, "deletedEffectId");
        b bVar = (b) B8();
        if (bVar != null) {
            bVar.O8(new c.ShowProgressState(true));
        }
        l.d(this, null, null, new DeleteCustomizedEffectPresenter$findIfEffectUsedByNoColorPaintingDevice$1(this, deletedEffectId, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.delete.a
    public void c0(String deletedEffectId, String replacementEffectId) {
        j.h(deletedEffectId, "deletedEffectId");
        j.h(replacementEffectId, "replacementEffectId");
        b bVar = (b) B8();
        if (bVar != null) {
            bVar.O8(new c.LoadingState(true));
        }
        l.d(this, null, null, new DeleteCustomizedEffectPresenter$delete$1(this, deletedEffectId, replacementEffectId, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.delete.a
    public void e3(String deletedEffectId, String str) {
        j.h(deletedEffectId, "deletedEffectId");
        l.d(this, null, null, new DeleteCustomizedEffectPresenter$loadEffect$1(this, deletedEffectId, str, null), 3, null);
    }
}
