package com.tplink.hellotp.features.lightingeffects.overview.predefined;

import com.tplink.hellotp.data.lightingeffects.versionconfig.LightingEffectsVersionUpdateEnum;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: PredefinedEffectsSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001,B'\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b)\u0010*J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J0\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\"\u0010\u0014\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\rH\u0016R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/PredefinedEffectsSectionPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "predefinedEffect", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/LightingEffectsVersionUpdateEnum;", "I8", "", "Lyh/a;", "existingViewModels", "", "pickerMode", "Lw8/e;", "filter", "Lpf0/j;", "e4", "needResponse", "l3", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "d", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "e", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "applyLightingEffectInteractor", "Lk8/b;", "f", "Lk8/b;", "lightingEffectsVersionConfigRepository", "Lcom/tplink/hellotp/features/device/e;", "g", "Lcom/tplink/hellotp/features/device/e;", "deviceRateLimiter", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/lightingeffects/a;Lk8/b;)V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PredefinedEffectsSectionPresenter extends com.tplink.hellotp.ui.mvp.e<b> implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f18283k;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final k8.b lightingEffectsVersionConfigRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.device.e deviceRateLimiter;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.predefined.PredefinedEffectsSectionPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PredefinedEffectsSectionPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/PredefinedEffectsSectionPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return PredefinedEffectsSectionPresenter.f18283k;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = PredefinedEffectsSectionPresenter.class.getSimpleName();
        j.g(simpleName, "PredefinedEffectsSection…er::class.java.simpleName");
        f18283k = simpleName;
    }

    public PredefinedEffectsSectionPresenter(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor, k8.b lightingEffectsVersionConfigRepository) {
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(applyLightingEffectInteractor, "applyLightingEffectInteractor");
        j.h(lightingEffectsVersionConfigRepository, "lightingEffectsVersionConfigRepository");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.applyLightingEffectInteractor = applyLightingEffectInteractor;
        this.lightingEffectsVersionConfigRepository = lightingEffectsVersionConfigRepository;
        this.deviceRateLimiter = new com.tplink.hellotp.features.device.e(0.0d, 0.0d, 0.0d, 0.0d, 15, null);
        lightingEffectsRepository.c(this);
        applyLightingEffectInteractor.c(this);
    }

    private final LightingEffectsVersionUpdateEnum I8(DeviceContext deviceContext, PredefinedEffect predefinedEffect) {
        return y8.a.INSTANCE.d(deviceContext, this.lightingEffectsVersionConfigRepository.a(), 2, predefinedEffect.getVersion());
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.predefined.a
    public void e4(List<LightingEffectItemViewModel> existingViewModels, DeviceContext deviceContext, boolean z11, w8.e filter) {
        j.h(existingViewModels, "existingViewModels");
        j.h(filter, "filter");
        l.d(this, null, null, new PredefinedEffectsSectionPresenter$loadPredefinedEffects$1(this, z11, filter, existingViewModels, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.predefined.a
    public void l3(DeviceContext deviceContext, PredefinedEffect predefinedEffect, boolean z11) {
        j.h(predefinedEffect, "predefinedEffect");
        if (deviceContext != null) {
            this.deviceRateLimiter.e(deviceContext);
            if (this.deviceRateLimiter.d()) {
                r.a(f18283k, "applyPredefinedEffects - is rate limited");
                b bVar = (b) B8();
                if (bVar != null) {
                    bVar.eb(new d.ErrorState(new GeneralException("rate limited Error")));
                    return;
                }
                return;
            }
            LightingEffectsVersionUpdateEnum lightingEffectsVersionUpdateEnumI8 = I8(deviceContext, predefinedEffect);
            if (lightingEffectsVersionUpdateEnumI8 == LightingEffectsVersionUpdateEnum.UP_TO_DATE) {
                DeviceContext deviceContextM129clone = deviceContext.m129clone();
                j.f(deviceContextM129clone, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
                l.d(this, null, null, new PredefinedEffectsSectionPresenter$applyPredefinedEffects$1$1(this, (DeviceContextImpl) deviceContextM129clone, predefinedEffect, null), 3, null);
            } else {
                b bVar2 = (b) B8();
                if (bVar2 != null) {
                    bVar2.eb(new d.LightingEffectsVersioningErrorState(lightingEffectsVersionUpdateEnumI8));
                }
            }
        }
    }
}
