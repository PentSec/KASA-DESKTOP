package com.tplink.hellotp.ui.mvp.component;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import lo.a;

/* JADX INFO: compiled from: AbstractObservableUIComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0004\b\u0002\u0010\u00052\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007B\u0017\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\rH\u0016R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/ui/mvp/component/AbstractObservableUIComponent;", "Lcom/tplink/hellotp/ui/mvp/c;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/b;", "P", "LISTENER", "Lcom/tplink/hellotp/ui/mvp/component/AbstractUIComponent;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "Va", "(Ljava/lang/Object;)V", "fc", "", "getListeners", "Llo/a;", "a", "Llo/a;", "observableDelegate", "<init>", "(Llo/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractObservableUIComponent<V extends c, P extends b<V>, LISTENER> extends AbstractUIComponent<V, P> implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<LISTENER> observableDelegate;

    public AbstractObservableUIComponent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // lo.a
    public void Va(LISTENER listener) {
        this.observableDelegate.Va(listener);
    }

    @Override // lo.a
    public void fc(LISTENER listener) {
        this.observableDelegate.fc(listener);
    }

    @Override // lo.a
    public Set<LISTENER> getListeners() {
        return this.observableDelegate.getListeners();
    }

    public /* synthetic */ AbstractObservableUIComponent(a aVar, int i11, f fVar) {
        this((i11 & 1) != 0 ? a.InterfaceC0601a.INSTANCE.a() : aVar);
    }

    public AbstractObservableUIComponent(a<LISTENER> observableDelegate) {
        j.h(observableDelegate, "observableDelegate");
        this.observableDelegate = observableDelegate;
    }
}
