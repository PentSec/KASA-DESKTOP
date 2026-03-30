package com.tplink.iot.debug.utils;

import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: RxJavaDebugUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/debug/utils/RxJavaDebugUtils;", "", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/fragment/app/FragmentActivity;", "activity", "Lze0/u;", "n", "Lze0/f;", "i", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RxJavaDebugUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RxJavaDebugUtils f38995a = new RxJavaDebugUtils();

    private RxJavaDebugUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e j(final FragmentActivity activity, ze0.a it) {
        j.h(activity, "$activity");
        j.h(it, "it");
        ze0.a aVarU = it.u(bf0.a.a());
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.debug.utils.RxJavaDebugUtils$createCompletableTransformerForShowingDialog$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.debug.utils.c
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaDebugUtils.k(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.debug.utils.d
            @Override // df0.a
            public final void run() {
                RxJavaDebugUtils.l(activity);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.debug.utils.RxJavaDebugUtils$createCompletableTransformerForShowingDialog$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.t(activity, th2.getMessage(), null, 2, null);
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.debug.utils.e
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaDebugUtils.m(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(FragmentActivity activity) {
        j.h(activity, "$activity");
        com.tplink.iot.Utils.extension.l.o(activity, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t o(final FragmentActivity activity, q it) {
        j.h(activity, "$activity");
        j.h(it, "it");
        q qVarO0 = it.o0(bf0.a.a());
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.debug.utils.RxJavaDebugUtils$createObservableTransformerForShowingDialog$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
            }
        };
        q qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.iot.debug.utils.f
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaDebugUtils.p(lVar, obj);
            }
        });
        final RxJavaDebugUtils$createObservableTransformerForShowingDialog$1$2 rxJavaDebugUtils$createObservableTransformerForShowingDialog$1$2 = new l<T, pf0.j>() { // from class: com.tplink.iot.debug.utils.RxJavaDebugUtils$createObservableTransformerForShowingDialog$1$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Object obj) {
                invoke2(obj);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t11) {
                com.tplink.iot.Utils.extension.l.j();
            }
        };
        q qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.debug.utils.g
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaDebugUtils.q(rxJavaDebugUtils$createObservableTransformerForShowingDialog$1$2, obj);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.debug.utils.RxJavaDebugUtils$createObservableTransformerForShowingDialog$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.t(activity, th2.getMessage(), null, 2, null);
            }
        };
        return qVarG.E(new df0.g() { // from class: com.tplink.iot.debug.utils.h
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaDebugUtils.r(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ze0.f i(final FragmentActivity activity) {
        j.h(activity, "activity");
        return new ze0.f() { // from class: com.tplink.iot.debug.utils.a
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return RxJavaDebugUtils.j(activity, aVar);
            }
        };
    }

    public final <T> u<T, T> n(final FragmentActivity activity) {
        j.h(activity, "activity");
        return new u() { // from class: com.tplink.iot.debug.utils.b
            @Override // ze0.u
            public final t a(q qVar) {
                return RxJavaDebugUtils.o(activity, qVar);
            }
        };
    }
}
