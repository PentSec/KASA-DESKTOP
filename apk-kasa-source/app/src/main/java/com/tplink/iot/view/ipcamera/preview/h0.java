package com.tplink.iot.view.ipcamera.preview;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/h0;", "Ljava/util/Comparator;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "o1", "o2", "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h0 implements Comparator<BaseALIoTDevice> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(BaseALIoTDevice o12, BaseALIoTDevice o22) {
        kotlin.jvm.internal.j.h(o12, "o1");
        kotlin.jvm.internal.j.h(o22, "o2");
        g0 g0Var = g0.f52922a;
        return g0Var.a(o12).compareTo(g0Var.a(o22));
    }
}
