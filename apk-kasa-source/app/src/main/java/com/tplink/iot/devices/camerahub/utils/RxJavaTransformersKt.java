package com.tplink.iot.devices.camerahub.utils;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import df0.g;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.f;

/* JADX INFO: compiled from: RxJavaTransformers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u0000\u001a.\u0010\u000b\u001a\u00020\t*\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¨\u0006\f"}, d2 = {"Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "requestEvent", "Lze0/f;", "e", "Landroid/app/Activity;", NotificationCompat.CATEGORY_EVENT, "Lkotlin/Function0;", "Lpf0/j;", "onSuccess", "j", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class RxJavaTransformersKt {
    public static final f e(final MutableLiveData<p20.a<Integer>> requestEvent) {
        j.h(requestEvent, "requestEvent");
        return new f() { // from class: com.tplink.iot.devices.camerahub.utils.b
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return RxJavaTransformersKt.f(requestEvent, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e f(final MutableLiveData requestEvent, ze0.a it) {
        j.h(requestEvent, "$requestEvent");
        j.h(it, "it");
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt$getRequestEventTransformer$1$1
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
        ze0.a aVarL = it.o(new g() { // from class: com.tplink.iot.devices.camerahub.utils.c
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaTransformersKt.g(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.camerahub.utils.d
            @Override // df0.a
            public final void run() {
                RxJavaTransformersKt.h(requestEvent);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt$getRequestEventTransformer$1$3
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
        return aVarL.m(new g() { // from class: com.tplink.iot.devices.camerahub.utils.e
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaTransformersKt.i(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(MutableLiveData requestEvent) {
        j.h(requestEvent, "$requestEvent");
        requestEvent.postValue(new p20.a(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void j(Activity activity, p20.a<Integer> aVar, yf0.a<pf0.j> aVar2) {
        j.h(activity, "<this>");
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

    public static /* synthetic */ void k(Activity activity, p20.a aVar, yf0.a aVar2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar2 = null;
        }
        j(activity, aVar, aVar2);
    }
}
