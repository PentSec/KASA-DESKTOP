package com.tplink.iot.adapter.iotsensor;

import com.tplink.iot.cloud.bean.smart.common.RelatedSmartInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import yf0.l;

/* JADX INFO: compiled from: SensorTriggerLogAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SensorTriggerLogAdapter$generateTriggerLogContent$1 extends FunctionReferenceImpl implements l<RelatedSmartInfo, String> {
    SensorTriggerLogAdapter$generateTriggerLogContent$1(Object obj) {
        super(1, obj, SensorTriggerLogAdapter.class, "getSmartActionName", "getSmartActionName(Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;)Ljava/lang/String;", 0);
    }

    @Override // yf0.l
    public final String invoke(RelatedSmartInfo relatedSmartInfo) {
        return ((SensorTriggerLogAdapter) this.receiver).P(relatedSmartInfo);
    }
}
