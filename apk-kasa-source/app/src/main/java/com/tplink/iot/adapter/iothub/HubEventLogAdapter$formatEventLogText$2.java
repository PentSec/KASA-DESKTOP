package com.tplink.iot.adapter.iothub;

import com.tplink.iot.cloud.bean.smart.common.RelatedSmartInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import yf0.l;

/* JADX INFO: compiled from: HubEventLogAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class HubEventLogAdapter$formatEventLogText$2 extends FunctionReferenceImpl implements l<RelatedSmartInfo, String> {
    HubEventLogAdapter$formatEventLogText$2(Object obj) {
        super(1, obj, HubEventLogAdapter.class, "getSmartActionName", "getSmartActionName(Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;)Ljava/lang/String;", 0);
    }

    @Override // yf0.l
    public final String invoke(RelatedSmartInfo relatedSmartInfo) {
        return ((HubEventLogAdapter) this.receiver).J(relatedSmartInfo);
    }
}
