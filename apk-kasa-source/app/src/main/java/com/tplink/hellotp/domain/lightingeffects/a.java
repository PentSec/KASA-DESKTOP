package com.tplink.hellotp.domain.lightingeffects;

import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011J5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/a;", "Lv8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", MigrationParams.Trait.LIGHTING_EFFECT, "", "context", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/ExecuteLightingEffectResponse;", "J0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "j", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends v8.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11364a;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/a$a;", "", "", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f11364a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG;

        static {
            String simpleName = a.class.getSimpleName();
            j.g(simpleName, "ApplyLightingEffectInter…or::class.java.simpleName");
            TAG = simpleName;
        }

        private Companion() {
        }

        public final String a() {
            return TAG;
        }
    }

    /* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        public static /* synthetic */ Object a(a aVar, DeviceContext deviceContext, AbstractLightingEffect abstractLightingEffect, String str, kotlin.coroutines.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i11 & 4) != 0) {
                str = null;
            }
            return aVar.J0(deviceContext, abstractLightingEffect, str, cVar);
        }
    }

    Object J0(DeviceContext deviceContext, AbstractLightingEffect abstractLightingEffect, String str, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar);

    Object j(DeviceContext deviceContext, LightState lightState, String str, kotlin.coroutines.c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar);
}
