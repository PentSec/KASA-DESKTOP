package com.tplink.iot.devicecommon.utils;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: RxJavaTransformers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u0000\u001a0\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00062\u0016\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u0000\u001a@\u0010\u000f\u001a\u00020\f*\u00020\t2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "requestEvent", "Lze0/f;", "n", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/u;", "i", "Landroid/app/Activity;", NotificationCompat.CATEGORY_EVENT, "Lkotlin/Function0;", "Lpf0/j;", "onSuccess", "onFail", "s", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class RxJavaTransformersKt {
    public static final <T> u<T, T> i(final MutableLiveData<p20.a<Integer>> requestEvent) {
        kotlin.jvm.internal.j.h(requestEvent, "requestEvent");
        return new u() { // from class: com.tplink.iot.devicecommon.utils.f
            @Override // ze0.u
            public final t a(q qVar) {
                return RxJavaTransformersKt.j(requestEvent, qVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t j(final MutableLiveData requestEvent, q it) {
        kotlin.jvm.internal.j.h(requestEvent, "$requestEvent");
        kotlin.jvm.internal.j.h(it, "it");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devicecommon.utils.RxJavaTransformersKt$getRequestEventObservableTransformer$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                requestEvent.postValue(new p20.a<>(10));
            }
        };
        q qVarB = it.H(new df0.g() { // from class: com.tplink.iot.devicecommon.utils.g
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaTransformersKt.k(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.devicecommon.utils.h
            @Override // df0.a
            public final void run() {
                RxJavaTransformersKt.l(requestEvent);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.utils.RxJavaTransformersKt$getRequestEventObservableTransformer$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                requestEvent.postValue(new p20.a<>(-1));
            }
        };
        return qVarB.E(new df0.g() { // from class: com.tplink.iot.devicecommon.utils.i
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaTransformersKt.m(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(MutableLiveData requestEvent) {
        kotlin.jvm.internal.j.h(requestEvent, "$requestEvent");
        requestEvent.postValue(new p20.a(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final ze0.f n(final MutableLiveData<p20.a<Integer>> requestEvent) {
        kotlin.jvm.internal.j.h(requestEvent, "requestEvent");
        return new ze0.f() { // from class: com.tplink.iot.devicecommon.utils.e
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return RxJavaTransformersKt.o(requestEvent, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e o(final MutableLiveData requestEvent, ze0.a it) {
        kotlin.jvm.internal.j.h(requestEvent, "$requestEvent");
        kotlin.jvm.internal.j.h(it, "it");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devicecommon.utils.RxJavaTransformersKt$getRequestEventTransformer$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                requestEvent.postValue(new p20.a<>(10));
            }
        };
        ze0.a aVarL = it.o(new df0.g() { // from class: com.tplink.iot.devicecommon.utils.j
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaTransformersKt.p(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devicecommon.utils.k
            @Override // df0.a
            public final void run() {
                RxJavaTransformersKt.q(requestEvent);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicecommon.utils.RxJavaTransformersKt$getRequestEventTransformer$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                requestEvent.postValue(new p20.a<>(-1));
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.devicecommon.utils.l
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaTransformersKt.r(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(MutableLiveData requestEvent) {
        kotlin.jvm.internal.j.h(requestEvent, "$requestEvent");
        requestEvent.postValue(new p20.a(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void s(Activity activity, p20.a<Integer> aVar, yf0.a<pf0.j> aVar2, yf0.a<pf0.j> aVar3) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        if (aVar == null) {
            com.tplink.iot.Utils.extension.l.j();
            return;
        }
        Integer numA = aVar.a();
        if (numA == null) {
            return;
        }
        int iIntValue = numA.intValue();
        if (iIntValue == -1) {
            com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
            if (aVar3 != null) {
                aVar3.invoke();
                return;
            }
            return;
        }
        if (iIntValue != 0) {
            if (iIntValue != 10) {
                return;
            }
            com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
        } else {
            com.tplink.iot.Utils.extension.l.j();
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
    }

    public static /* synthetic */ void t(Activity activity, p20.a aVar, yf0.a aVar2, yf0.a aVar3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar2 = null;
        }
        if ((i11 & 4) != 0) {
            aVar3 = null;
        }
        s(activity, aVar, aVar2, aVar3);
    }
}
