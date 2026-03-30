package com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice;

import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GetLightingEffectUsageInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\fJ%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "Lv8/b;", "", "targetId", "Lcom/tplinkra/iot/IOTResponse;", "Lvd0/c;", "L", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "effectId", "", "e0", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends v8.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11399a;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: GetLightingEffectUsageInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a$a;", "", "", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f11399a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG;

        static {
            String simpleName = a.class.getSimpleName();
            j.g(simpleName, "GetLightingEffectUsageIn…or::class.java.simpleName");
            TAG = simpleName;
        }

        private Companion() {
        }

        public final String a() {
            return TAG;
        }
    }

    Object L(String str, c<? super IOTResponse<vd0.c>> cVar);

    Object e0(String str, c<? super Boolean> cVar);
}
