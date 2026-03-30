package com.tplink.hellotp.domain.lightingeffects;

import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: LightingEffectSyncDownInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \b2\u00020\u0001:\u0001\tJ\u001d\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/d;", "Lv8/b;", "", "excludeCustomized", "Lpf0/j;", "H0", "(ZLkotlin/coroutines/c;)Ljava/lang/Object;", "u", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface d extends v8.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11405a;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightingEffectSyncDownInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001f\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/d$a;", "", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f11405a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG = d.class.getSimpleName();

        private Companion() {
        }

        public final String a() {
            return TAG;
        }
    }

    /* JADX INFO: compiled from: LightingEffectSyncDownInteractor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        public static /* synthetic */ Object a(d dVar, boolean z11, kotlin.coroutines.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return dVar.H0(z11, cVar);
        }
    }

    Object H0(boolean z11, kotlin.coroutines.c<? super j> cVar);

    void u(boolean z11);
}
