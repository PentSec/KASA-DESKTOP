package com.tplink.iot.aclauth.utils;

import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AclAuthTapoSupportKasaDeviceUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "thingInfo", "", "b", "", "things", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final boolean a(List<? extends ThingInfo> things) {
        j.h(things, "things");
        List<? extends ThingInfo> list = things;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (b((ThingInfo) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(ThingInfo thingInfo) {
        j.h(thingInfo, "thingInfo");
        return true;
    }
}
