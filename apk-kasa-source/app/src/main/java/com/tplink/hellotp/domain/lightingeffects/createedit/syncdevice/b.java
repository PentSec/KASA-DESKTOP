package com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SyncDeviceEffectsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \f2\u00020\u0001:\u0001\rJ7\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "Lv8/b;", "", "targetId", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "effect", "", "checkUsage", "Lcom/tplinkra/iot/IOTResponse;", "Lvd0/c;", "w", "(Ljava/lang/String;Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "j", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends v8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11402a;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SyncDeviceEffectsInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b$a;", "", "", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f11402a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG;

        static {
            String simpleName = b.class.getSimpleName();
            j.g(simpleName, "SyncDeviceEffectsInteractor::class.java.simpleName");
            TAG = simpleName;
        }

        private Companion() {
        }

        public final String a() {
            return TAG;
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SyncDeviceEffectsInteractor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C0231b {
        public static /* synthetic */ Object a(b bVar, String str, AbstractLightingEffect abstractLightingEffect, boolean z11, c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i11 & 1) != 0) {
                str = null;
            }
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            return bVar.w(str, abstractLightingEffect, z11, cVar);
        }
    }

    Object w(String str, AbstractLightingEffect abstractLightingEffect, boolean z11, c<? super IOTResponse<vd0.c>> cVar);
}
