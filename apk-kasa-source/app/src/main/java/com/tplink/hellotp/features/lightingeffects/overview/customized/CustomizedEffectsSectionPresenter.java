package com.tplink.hellotp.features.lightingeffects.overview.customized;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.data.lightingeffects.versionconfig.LightingEffectsVersionUpdateEnum;
import com.tplink.hellotp.features.lightingeffects.overview.customized.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: CustomizedEffectsSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001-B\u001f\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b*\u0010+J?\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J0\u0010\u0017\u001a\u00020\u00162\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\"\u0010\u0019\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\tH\u0016R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/a;", "", "Lyh/a;", "existingModels", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicy", "", "pickerMode", "Lw8/e;", "filter", "", "I8", "(Ljava/util/List;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;ZLw8/e;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "customizedEffect", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/LightingEffectsVersionUpdateEnum;", "H8", "Lpf0/j;", "H3", "needResponse", "B4", "Lcom/tplink/hellotp/data/lightingeffects/b;", "c", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "d", "Lcom/tplink/hellotp/domain/lightingeffects/a;", "applyLightingEffectInteractor", "Lk8/b;", "e", "Lk8/b;", "lightingEffectsVersionConfigRepository", "Lcom/tplink/hellotp/features/device/e;", "f", "Lcom/tplink/hellotp/features/device/e;", "deviceRateLimiter", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/lightingeffects/a;Lk8/b;)V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CustomizedEffectsSectionPresenter extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.lightingeffects.overview.customized.b> implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f18242i;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k8.b lightingEffectsVersionConfigRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.device.e deviceRateLimiter;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomizedEffectsSectionPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return CustomizedEffectsSectionPresenter.f18242i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((LightingEffectItemViewModel) t11).getLightingEffect().getCreatedOn(), ((LightingEffectItemViewModel) t12).getLightingEffect().getCreatedOn());
        }
    }

    static {
        String simpleName = CustomizedEffectsSectionPresenter.class.getSimpleName();
        j.g(simpleName, "CustomizedEffectsSection…er::class.java.simpleName");
        f18242i = simpleName;
    }

    public CustomizedEffectsSectionPresenter(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.lightingeffects.a applyLightingEffectInteractor, k8.b lightingEffectsVersionConfigRepository) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(applyLightingEffectInteractor, "applyLightingEffectInteractor");
        j.h(lightingEffectsVersionConfigRepository, "lightingEffectsVersionConfigRepository");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.applyLightingEffectInteractor = applyLightingEffectInteractor;
        this.lightingEffectsVersionConfigRepository = lightingEffectsVersionConfigRepository;
        this.deviceRateLimiter = new com.tplink.hellotp.features.device.e(0.0d, 0.0d, 0.0d, 0.0d, 15, null);
        lightingEffectsRepository.c(this);
    }

    private final LightingEffectsVersionUpdateEnum H8(DeviceContext deviceContext, CustomizedEffect customizedEffect) {
        return y8.a.INSTANCE.d(deviceContext, this.lightingEffectsVersionConfigRepository.a(), 2, customizedEffect.getVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I8(java.util.List<yh.LightingEffectItemViewModel> r19, com.tplink.hellotp.util.cache.CachePolicy.Type r20, boolean r21, w8.e r22, kotlin.coroutines.c<? super java.util.List<yh.LightingEffectItemViewModel>> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionPresenter.I8(java.util.List, com.tplink.hellotp.util.cache.CachePolicy$Type, boolean, w8.e, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.a
    public void B4(DeviceContext deviceContext, CustomizedEffect customizedEffect, boolean z11) {
        j.h(customizedEffect, "customizedEffect");
        if (deviceContext != null) {
            this.deviceRateLimiter.e(deviceContext);
            if (this.deviceRateLimiter.d()) {
                r.a(f18242i, "applyPredefinedEffects - is rate limited");
                com.tplink.hellotp.features.lightingeffects.overview.customized.b bVar = (com.tplink.hellotp.features.lightingeffects.overview.customized.b) B8();
                if (bVar != null) {
                    bVar.rf(new d.ErrorState(new GeneralException("rate limited Error")));
                    return;
                }
                return;
            }
            LightingEffectsVersionUpdateEnum lightingEffectsVersionUpdateEnumH8 = H8(deviceContext, customizedEffect);
            if (lightingEffectsVersionUpdateEnumH8 == LightingEffectsVersionUpdateEnum.UP_TO_DATE) {
                DeviceContext deviceContextM129clone = deviceContext.m129clone();
                j.f(deviceContextM129clone, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
                l.d(this, null, null, new CustomizedEffectsSectionPresenter$applyCustomizedEffect$1$1(this, (DeviceContextImpl) deviceContextM129clone, customizedEffect, null), 3, null);
            } else {
                com.tplink.hellotp.features.lightingeffects.overview.customized.b bVar2 = (com.tplink.hellotp.features.lightingeffects.overview.customized.b) B8();
                if (bVar2 != null) {
                    bVar2.rf(new d.LightingEffectsVersioningErrorState(lightingEffectsVersionUpdateEnumH8));
                }
            }
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.a
    public void H3(List<LightingEffectItemViewModel> existingModels, DeviceContext deviceContext, boolean z11, w8.e filter) {
        j.h(existingModels, "existingModels");
        j.h(filter, "filter");
        l.d(this, null, null, new CustomizedEffectsSectionPresenter$loadCustomizedEffects$1(this, existingModels, z11, filter, null), 3, null);
    }
}
