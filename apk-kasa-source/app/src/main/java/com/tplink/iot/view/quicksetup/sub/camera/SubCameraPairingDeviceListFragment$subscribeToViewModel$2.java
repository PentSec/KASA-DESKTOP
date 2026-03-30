package com.tplink.iot.view.quicksetup.sub.camera;

import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: SubCameraPairingDeviceListFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SubCameraPairingDeviceListFragment$subscribeToViewModel$2 extends FunctionReferenceImpl implements l<List<? extends PairingDeviceInfo>, j> {
    SubCameraPairingDeviceListFragment$subscribeToViewModel$2(Object obj) {
        super(1, obj, SubCameraPairingDeviceListFragment.class, "handlePairingDeviceInfoListResult", "handlePairingDeviceInfoListResult(Ljava/util/List;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ j invoke(List<? extends PairingDeviceInfo> list) {
        invoke2((List<PairingDeviceInfo>) list);
        return j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<PairingDeviceInfo> list) {
        ((SubCameraPairingDeviceListFragment) this.receiver).fe(list);
    }
}
