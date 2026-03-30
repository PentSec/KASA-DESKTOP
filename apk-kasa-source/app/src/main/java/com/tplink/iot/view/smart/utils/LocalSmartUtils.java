package com.tplink.iot.view.smart.utils;

import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.kasa_android.R;
import g80.o;
import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: LocalSmartUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/smart/utils/LocalSmartUtils;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "", "b", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lpf0/j;", "c", "", "deviceId", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LocalSmartUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LocalSmartUtils f57746a = new LocalSmartUtils();

    private LocalSmartUtils() {
    }

    public static final boolean a(String deviceId) {
        return o.d(deviceId);
    }

    public static final boolean b(SmartInfo smartInfo) {
        if (smartInfo == null) {
            return false;
        }
        String localEdgeThingName = smartInfo.getLocalEdgeThingName();
        return !(localEdgeThingName == null || localEdgeThingName.length() == 0);
    }

    public static final void c(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            l.I(fragmentActivity, new yf0.l<u, j>() { // from class: com.tplink.iot.view.smart.utils.LocalSmartUtils$showLocalSmartDeviceOfflineDialog$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(u uVar) {
                    invoke2(uVar);
                    return j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.m(R.string.operation_failed);
                    showTPMaterialDialogV3.l(R.string.smart_local_sa_apply_settings_failed);
                    u.j(showTPMaterialDialogV3, R.string.common_ok, showTPMaterialDialogV3.getBtnColorBlue(), null, 4, null);
                }
            });
        }
    }
}
