package com.tplink.libtpnetwork.IoTNetwork.util;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import df0.g;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.f;

/* JADX INFO: compiled from: DeviceControlFailCounter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\fR\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/util/DeviceControlFailCounter;", "", "Lpf0/j;", "m", "", "throwable", "", "l", "n", "k", "", "j", "Lze0/f;", "e", "a", "I", "mControlFailCount", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "mControlFailCountLiveData", "Landroidx/lifecycle/LiveData;", "c", "Landroidx/lifecycle/LiveData;", "i", "()Landroidx/lifecycle/LiveData;", "controlFailCountLiveData", "<init>", "()V", "d", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceControlFailCounter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mControlFailCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mControlFailCountLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> controlFailCountLiveData;

    public DeviceControlFailCounter() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.mControlFailCountLiveData = mutableLiveData;
        this.controlFailCountLiveData = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e f(final DeviceControlFailCounter this$0, ze0.a it) {
        j.h(this$0, "this$0");
        j.h(it, "it");
        ze0.a aVarL = it.l(new df0.a() { // from class: com.tplink.libtpnetwork.IoTNetwork.util.b
            @Override // df0.a
            public final void run() {
                DeviceControlFailCounter.g(this.f70665a);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.IoTNetwork.util.DeviceControlFailCounter$getControlCompletableTransformer$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable throwable) {
                DeviceControlFailCounter deviceControlFailCounter = this.this$0;
                j.g(throwable, "throwable");
                if (deviceControlFailCounter.l(throwable)) {
                    this.this$0.k();
                }
            }
        };
        return aVarL.m(new g() { // from class: com.tplink.libtpnetwork.IoTNetwork.util.c
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceControlFailCounter.h(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(DeviceControlFailCounter this$0) {
        j.h(this$0, "this$0");
        this$0.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l(Throwable throwable) {
        return ((throwable instanceof IoTTransportException) && ((IoTTransportException) throwable).getErrCode() == 1001) ? false : true;
    }

    private final void m() {
        this.mControlFailCountLiveData.postValue(Integer.valueOf(this.mControlFailCount));
    }

    public final f e() {
        return new f() { // from class: com.tplink.libtpnetwork.IoTNetwork.util.a
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return DeviceControlFailCounter.f(this.f70664a, aVar);
            }
        };
    }

    public final LiveData<Integer> i() {
        return this.controlFailCountLiveData;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMControlFailCount() {
        return this.mControlFailCount;
    }

    public final void k() {
        this.mControlFailCount++;
        m();
    }

    public final void n() {
        this.mControlFailCount = 0;
        m();
    }
}
