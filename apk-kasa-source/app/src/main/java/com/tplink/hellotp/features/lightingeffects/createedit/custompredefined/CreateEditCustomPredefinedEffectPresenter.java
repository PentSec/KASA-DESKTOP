package com.tplink.hellotp.features.lightingeffects.createedit.custompredefined;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.domain.lightingeffects.createedit.c;
import com.tplink.hellotp.features.device.e;
import com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter;
import com.tplink.hellotp.features.lightingeffects.createedit.base.b;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CreateEditCustomPredefinedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019BG\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010)\u001a\u00020&\u0012\u0006\u0010-\u001a\u00020*\u0012\u0006\u00101\u001a\u00020.\u0012\u0006\u00105\u001a\u000202¢\u0006\u0004\b6\u00107J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J#\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003H\u0002J\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J\"\u0010\u0012\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016J*\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006:"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/custompredefined/CreateEditCustomPredefinedEffectPresenter;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/CreateEditCustomEffectCommonPresenter;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", "", LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "Lpf0/j;", "P8", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "effect", "", "editMode", "R8", "(Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "effectId", "Q8", "a5", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "q0", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "S6", "Lzd0/a;", "k", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "o", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/b;", "p", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/b;", "saveCustomPredefinedEffectInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "q", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "sanitizeEffectNameInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/a;", "r", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/a;", "previewCustomPredefinedEffectInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "s", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "syncDeviceEffectsInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "v", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "lightingEffectUsageInteractor", "Lcom/tplink/hellotp/features/device/e;", "w", "Lcom/tplink/hellotp/features/device/e;", "rateLimiter", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;Lcom/tplink/hellotp/domain/lightingeffects/createedit/custompredefined/a;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;Lcom/tplink/hellotp/features/device/e;)V", "x", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditCustomPredefinedEffectPresenter extends CreateEditCustomEffectCommonPresenter<b> {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f18084y;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b saveCustomPredefinedEffectInteractor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final c sanitizeEffectNameInteractor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a previewCustomPredefinedEffectInteractor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final e rateLimiter;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CreateEditCustomPredefinedEffectPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/custompredefined/CreateEditCustomPredefinedEffectPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return CreateEditCustomPredefinedEffectPresenter.f18084y;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CreateEditCustomPredefinedEffectPresenter.class.getSimpleName();
        j.g(simpleName, "CreateEditCustomPredefin…er::class.java.simpleName");
        f18084y = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateEditCustomPredefinedEffectPresenter(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b saveCustomPredefinedEffectInteractor, c sanitizeEffectNameInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a previewCustomPredefinedEffectInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor, e rateLimiter) {
        super(appConfig, lightingEffectsRepository, lightingEffectUsageInteractor, syncDeviceEffectsInteractor);
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(saveCustomPredefinedEffectInteractor, "saveCustomPredefinedEffectInteractor");
        j.h(sanitizeEffectNameInteractor, "sanitizeEffectNameInteractor");
        j.h(previewCustomPredefinedEffectInteractor, "previewCustomPredefinedEffectInteractor");
        j.h(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        j.h(lightingEffectUsageInteractor, "lightingEffectUsageInteractor");
        j.h(rateLimiter, "rateLimiter");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.saveCustomPredefinedEffectInteractor = saveCustomPredefinedEffectInteractor;
        this.sanitizeEffectNameInteractor = sanitizeEffectNameInteractor;
        this.previewCustomPredefinedEffectInteractor = previewCustomPredefinedEffectInteractor;
        this.syncDeviceEffectsInteractor = syncDeviceEffectsInteractor;
        this.lightingEffectUsageInteractor = lightingEffectUsageInteractor;
        this.rateLimiter = rateLimiter;
        lightingEffectsRepository.c(this);
        saveCustomPredefinedEffectInteractor.c(this);
        sanitizeEffectNameInteractor.c(this);
        previewCustomPredefinedEffectInteractor.c(this);
        syncDeviceEffectsInteractor.c(this);
        lightingEffectUsageInteractor.c(this);
    }

    private final void P8(String str) {
        l.d(this, null, null, new CreateEditCustomPredefinedEffectPresenter$loadEffectForCreation$1(this, str, null), 3, null);
    }

    private final void Q8(String str) {
        l.d(this, null, null, new CreateEditCustomPredefinedEffectPresenter$loadEffectForEdit$1(this, str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object R8(AbstractLightingEffect abstractLightingEffect, boolean z11, kotlin.coroutines.c<? super String> cVar) {
        if (z11) {
            String alias = abstractLightingEffect.getMeta().getAlias();
            j.g(alias, "effect.meta.alias");
            return alias;
        }
        c cVar2 = this.sanitizeEffectNameInteractor;
        String alias2 = abstractLightingEffect.getMeta().getAlias();
        j.g(alias2, "effect.meta.alias");
        return c.a.a(cVar2, null, alias2, cVar, 1, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter, com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void S6(DeviceContext deviceContext, String str, CustomEffectViewModelData viewModelData, boolean z11) {
        j.h(deviceContext, "deviceContext");
        j.h(viewModelData, "viewModelData");
        l.d(this, null, null, new CreateEditCustomPredefinedEffectPresenter$previewEffect$1(this, deviceContext, str, viewModelData, z11, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter, com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void a5(String str, boolean z11) {
        if (str == null) {
            str = "";
        }
        if (z11) {
            Q8(str);
        } else {
            P8(str);
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter, com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void q0(String str, CustomEffectViewModelData viewModelData, boolean z11) {
        j.h(viewModelData, "viewModelData");
        if (str == null) {
            str = "";
        }
        String str2 = str;
        b bVar = (b) B8();
        if (bVar != null) {
            bVar.X3(new e.LoadingState(true));
        }
        l.d(this, null, null, new CreateEditCustomPredefinedEffectPresenter$saveEffect$1(this, str2, viewModelData, z11, null), 3, null);
    }
}
