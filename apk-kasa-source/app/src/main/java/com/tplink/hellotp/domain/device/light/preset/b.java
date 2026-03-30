package com.tplink.hellotp.domain.device.light.preset;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GetLightPresetsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \f2\u00020\u0001:\u0001\rJ+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/preset/b;", "Lv8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "fromStorage", "", "Lcom/tplinkra/iot/devices/common/LightState;", "e", "(Lcom/tplinkra/iot/devices/DeviceContext;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "b", "d", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends v8.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11337a;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.device.light.preset.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GetLightPresetsInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/preset/b$a;", "", "", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f11337a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG;

        static {
            String simpleName = b.class.getSimpleName();
            j.g(simpleName, "GetLightPresetsInteractor::class.java.simpleName");
            TAG = simpleName;
        }

        private Companion() {
        }

        public final String a() {
            return TAG;
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.device.light.preset.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GetLightPresetsInteractor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C0228b {
        public static /* synthetic */ Object a(b bVar, DeviceContext deviceContext, boolean z11, kotlin.coroutines.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i11 & 2) != 0) {
                z11 = true;
            }
            return bVar.e(deviceContext, z11, cVar);
        }
    }

    p000do.b<List<LightState>> b(DeviceContext deviceContext, boolean fromStorage);

    Object e(DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super List<? extends LightState>> cVar);
}
