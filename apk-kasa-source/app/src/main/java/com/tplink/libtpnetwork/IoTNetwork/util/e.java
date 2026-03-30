package com.tplink.libtpnetwork.IoTNetwork.util;

import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingService;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ThingModelUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/common/ThingService;", "", "inputParamId", "", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class e {
    public static final boolean a(ThingService thingService, String inputParamId) {
        List<ThingProperty> inputParams;
        j.h(inputParamId, "inputParamId");
        Object obj = null;
        if (thingService != null && (inputParams = thingService.getInputParams()) != null) {
            Iterator<T> it = inputParams.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (j.c(((ThingProperty) next).getId(), inputParamId)) {
                    obj = next;
                    break;
                }
            }
            obj = (ThingProperty) obj;
        }
        return obj != null;
    }
}
