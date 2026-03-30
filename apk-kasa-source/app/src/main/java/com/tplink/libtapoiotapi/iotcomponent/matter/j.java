package com.tplink.libtapoiotapi.iotcomponent.matter;

import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterBindFabric;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: MatterUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "b", "", "code", "a", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class j {
    public static final String a(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        Integer[] numArr = {3, 6};
        StringBuilder sb2 = new StringBuilder();
        int length = code.length();
        for (int i11 = 0; i11 < length; i11++) {
            sb2.append(code.charAt(i11));
            if (i11 != StringsKt__StringsKt.K(code) && m.o(numArr, Integer.valueOf(i11))) {
                sb2.append('-');
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.g(string, "displayText.toString()");
        return string;
    }

    public static final boolean b(MatterCommissionedStatusResult matterCommissionedStatusResult) {
        kotlin.jvm.internal.j.h(matterCommissionedStatusResult, "<this>");
        List<MatterBindFabric> bindFabrics = matterCommissionedStatusResult.getBindFabrics();
        return bindFabrics != null && (bindFabrics.isEmpty() ^ true);
    }

    public static final boolean c(MatterSetupInfo matterSetupInfo) {
        kotlin.jvm.internal.j.h(matterSetupInfo, "<this>");
        String setupPayload = matterSetupInfo.getSetupPayload();
        if (setupPayload == null || t.t(setupPayload)) {
            String setupCode = matterSetupInfo.getSetupCode();
            if (setupCode == null || t.t(setupCode)) {
                return false;
            }
        }
        return true;
    }
}
