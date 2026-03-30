package com.tplink.iot.view.quicksetup.common;

import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SelectCategoryV2Activity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SelectCategoryV2Activity$setViewModel$2 extends FunctionReferenceImpl implements yf0.l<List<? extends TPDiscoverDevice>, pf0.j> {
    SelectCategoryV2Activity$setViewModel$2(Object obj) {
        super(1, obj, SelectCategoryV2Activity.class, "handleDiscoveryDeviceListResult", "handleDiscoveryDeviceListResult(Ljava/util/List;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends TPDiscoverDevice> list) {
        invoke2(list);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends TPDiscoverDevice> list) {
        ((SelectCategoryV2Activity) this.receiver).nh(list);
    }
}
