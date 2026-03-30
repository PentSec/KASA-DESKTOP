package com.tplink.iot.viewmodel.ipcamera.play;

import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import com.tplink.libtapocameranetwork.model.MarkedPositionListInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CloudTerracePresetViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CloudTerracePresetViewModel$getMarkedPosition$1 extends FunctionReferenceImpl implements yf0.l<MarkedPositionListInfo, ArrayList<MarkedPositionInfo>> {
    CloudTerracePresetViewModel$getMarkedPosition$1(Object obj) {
        super(1, obj, CloudTerracePresetViewModel.class, "parseData", "parseData(Lcom/tplink/libtapocameranetwork/model/MarkedPositionListInfo;)Ljava/util/ArrayList;", 0);
    }

    @Override // yf0.l
    public final ArrayList<MarkedPositionInfo> invoke(MarkedPositionListInfo p02) {
        kotlin.jvm.internal.j.h(p02, "p0");
        return ((CloudTerracePresetViewModel) this.receiver).J0(p02);
    }
}
