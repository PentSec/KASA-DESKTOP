package com.tplink.iot.viewmodel.ipcamera.play;

import androidx.lifecycle.MediatorLiveData;
import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CloudTerracePresetViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CloudTerracePresetViewModel$initRepository$3 extends FunctionReferenceImpl implements yf0.l<ArrayList<MarkedPositionInfo>, pf0.j> {
    CloudTerracePresetViewModel$initRepository$3(Object obj) {
        super(1, obj, MediatorLiveData.class, "postValue", "postValue(Ljava/lang/Object;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(ArrayList<MarkedPositionInfo> arrayList) {
        invoke2(arrayList);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ArrayList<MarkedPositionInfo> arrayList) {
        ((MediatorLiveData) this.receiver).postValue(arrayList);
    }
}
