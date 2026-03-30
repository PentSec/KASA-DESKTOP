package qo;

import android.content.Context;
import android.view.View;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: SDCardUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002\u001a\u001c\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r¨\u0006\u0011"}, d2 = {"", "otherDataSpaceInMB", "", "e", "(Ljava/lang/Float;)Z", "", "deviceIdMD5", "d", "shown", "Lpf0/j;", "f", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "formatAction", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV3;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class c {
    public static final TPMaterialDialogV3 b(Context context, final yf0.a<j> formatAction) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(formatAction, "formatAction");
        TPMaterialDialogV3 tPMaterialDialogV3Create = new TPMaterialDialogV3.Builder(context).setTitle(R.string.new_sd_card_identified_title).setMessage(R.string.new_sd_card_identified_text).k(R.string.common_cancel, R.color.common_iot_light_black, null).n(R.string.sd_card_format_now, R.color.common_iot_red, new TPMaterialDialogV3.d() { // from class: qo.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                c.c(formatAction, view);
            }
        }).setCancelable(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV3Create, "Builder(context)\n       …(false)\n        .create()");
        return tPMaterialDialogV3Create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.a formatAction, View view) {
        kotlin.jvm.internal.j.h(formatAction, "$formatAction");
        formatAction.invoke();
    }

    public static final boolean d(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(deviceIdMD5);
        boolean z11 = false;
        if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub()) {
            z11 = true;
        }
        if (z11) {
            return w10.c.f(deviceIdMD5);
        }
        return true;
    }

    public static final boolean e(Float f11) {
        qb0.a.d("SDCardUtils", "isCameraHubSdCardOtherDataExceed1GB otherDataSpaceInMB: " + f11);
        return f11 != null && f11.floatValue() >= 1000.0f;
    }

    public static final void f(String deviceIdMD5, boolean z11) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(deviceIdMD5);
        boolean z12 = false;
        if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub()) {
            z12 = true;
        }
        if (z12) {
            qb0.a.d("SDCardUtils", "setCameraHubHasShownFormatSDCardForOtherDataDialogTag " + z11);
            w10.c.o0(deviceIdMD5, z11);
        }
    }
}
