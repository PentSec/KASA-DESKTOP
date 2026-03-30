package com.tplink.hellotp.ui.mvp.component;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qn.a;

/* JADX INFO: compiled from: AbstractUIComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/ui/mvp/component/AbstractUIComponent;", "Lcom/tplink/hellotp/ui/mvp/c;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/b;", "P", "Lqn/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lpf0/j;", "onCreate", "onDestroy", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractUIComponent<V extends c, P extends b<V>> implements a<V, P>, DefaultLifecycleObserver {
    public void onCreate(LifecycleOwner owner) {
        j.h(owner, "owner");
        getPresenter().D1(getView());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        j.h(owner, "owner");
        getPresenter().s4(false);
    }
}
