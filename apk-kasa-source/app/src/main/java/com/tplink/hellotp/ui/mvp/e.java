package com.tplink.hellotp.ui.mvp;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.ui.mvp.c;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.t1;

/* JADX INFO: compiled from: ScopedAbstractPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\f\u001a\u00020\t8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/ui/mvp/c;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/a;", "Lkotlinx/coroutines/j0;", "", "retainInstance", "Lpf0/j;", "s4", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class e<V extends c> extends a<V> implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ j0 f22625b = io.b.e(null, 1, null);

    @Override // kotlinx.coroutines.j0
    public CoroutineContext getCoroutineContext() {
        return this.f22625b.getCoroutineContext();
    }

    @Override // com.tplink.hellotp.ui.mvp.a, p4.a
    public void s4(boolean z11) {
        super.s4(z11);
        t1.g(getCoroutineContext(), null, 1, null);
    }
}
