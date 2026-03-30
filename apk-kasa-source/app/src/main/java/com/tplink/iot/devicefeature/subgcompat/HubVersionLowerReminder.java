package com.tplink.iot.devicefeature.subgcompat;

import android.content.Context;
import android.view.View;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.extension.p;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import r10.d;
import s7.b;
import u10.a;
import yf0.l;

/* JADX INFO: compiled from: HubVersionLowerReminder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0004H\u0002J0\u0010\u000b\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001c\u0010\u001a\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006 "}, d2 = {"Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "", "", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "Lkotlin/Function1;", "Lpf0/j;", "callback", "Lkotlin/Function0;", "versionLowerChangeEvent", "a", "Landroid/content/Context;", "context", "e", "Landroid/view/View;", "view", "f", "c", "", "Ljava/lang/String;", "mSubDeviceIdMD5", "mLowestHubFwVer", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "kotlin.jvm.PlatformType", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Z", "isVersionLowerChangeEventConsumed", "hasVersionLowerDetected", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubVersionLowerReminder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mSubDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mLowestHubFwVer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager mTPIoTClientManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isVersionLowerChangeEventConsumed;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean hasVersionLowerDetected;

    public HubVersionLowerReminder(String mSubDeviceIdMD5, String mLowestHubFwVer) {
        j.h(mSubDeviceIdMD5, "mSubDeviceIdMD5");
        j.h(mLowestHubFwVer, "mLowestHubFwVer");
        this.mSubDeviceIdMD5 = mSubDeviceIdMD5;
        this.mLowestHubFwVer = mLowestHubFwVer;
        this.mTPIoTClientManager = (TPIoTClientManager) b.a(a.g(), TPIoTClientManager.class);
    }

    private final boolean b() {
        BaseALIoTDevice baseALIoTDeviceS1;
        BaseALIoTDevice baseALIoTDeviceS12 = this.mTPIoTClientManager.s1(this.mSubDeviceIdMD5);
        if (baseALIoTDeviceS12 == null || baseALIoTDeviceS12.isUserRoleTypeDevice() || !baseALIoTDeviceS12.isSubDevice() || (baseALIoTDeviceS1 = this.mTPIoTClientManager.s1(baseALIoTDeviceS12.getParentDeviceIDMD5())) == null || !d(baseALIoTDeviceS1)) {
            return false;
        }
        String deviceFwVer = baseALIoTDeviceS1.getDeviceFwVer();
        qb0.a.d("HubVersionLowerReminder", "hub fw ver: " + deviceFwVer + ". target fw ver: " + this.mLowestHubFwVer);
        return r.n(deviceFwVer, this.mLowestHubFwVer);
    }

    private final boolean d(BaseALIoTDevice baseALIoTDevice) {
        return j.c(r.h(baseALIoTDevice.getDeviceModel()), "H100");
    }

    public final void a(l<? super Boolean, pf0.j> lVar, yf0.a<pf0.j> aVar) {
        boolean zB = b();
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zB));
        }
        if (zB) {
            this.hasVersionLowerDetected = true;
        }
        if (!zB && this.hasVersionLowerDetected && !this.isVersionLowerChangeEventConsumed) {
            this.isVersionLowerChangeEventConsumed = true;
            if (aVar != null) {
                aVar.invoke();
            }
            qb0.a.d("HubVersionLowerReminder", "versionLowerChangeEvent.invoke()");
        }
        qb0.a.d("HubVersionLowerReminder", "checkAndHandleH100FirmwareVersionLowerEvent isLower: " + zB + " hasVersionLowerDetected: " + this.hasVersionLowerDetected + " isVersionLowerChangeEventConsumed: " + this.isVersionLowerChangeEventConsumed);
    }

    public final void c(Context context) {
        BaseALIoTDevice baseALIoTDeviceS1;
        j.h(context, "context");
        BaseALIoTDevice baseALIoTDeviceS12 = this.mTPIoTClientManager.s1(this.mSubDeviceIdMD5);
        if (baseALIoTDeviceS12 == null || (baseALIoTDeviceS1 = this.mTPIoTClientManager.s1(baseALIoTDeviceS12.getParentDeviceIDMD5())) == null) {
            return;
        }
        if (baseALIoTDeviceS1.isLocalOnly()) {
            CloudConnectGetStateActivity.qh(context, baseALIoTDeviceS1.getDeviceIdMD5());
        } else {
            IoTFirmwareUpdateActivity.Jh(context, baseALIoTDeviceS1.getDeviceIdMD5());
        }
    }

    public final void e(final Context context) {
        j.h(context, "context");
        if (!d.H0().N(this.mSubDeviceIdMD5) && b()) {
            d.H0().v1(this.mSubDeviceIdMD5);
            TPLongMaterialDialogV2.Builder builderH = com.tplink.iot.Utils.extension.l.h(context, new l<p, pf0.j>() { // from class: com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder$showH100VersionLowerRemindDialogIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(p pVar) {
                    invoke2(pVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(p customTPLongMaterialDialogV2) {
                    j.h(customTPLongMaterialDialogV2, "$this$customTPLongMaterialDialogV2");
                    customTPLongMaterialDialogV2.n(R.string.sensor_go_to_update_hub);
                    customTPLongMaterialDialogV2.l(R.string.sub_device_update_hub_to_enjoy_all_features_hint_V2);
                    customTPLongMaterialDialogV2.g(R.string.rate_positive_dialog_negative_btn_text, customTPLongMaterialDialogV2.getBtnColorBlack(), null);
                    int btnColorBlue = customTPLongMaterialDialogV2.getBtnColorBlue();
                    final HubVersionLowerReminder hubVersionLowerReminder = this.this$0;
                    final Context context2 = context;
                    customTPLongMaterialDialogV2.j(R.string.sensor_go_to_update_hub, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder$showH100VersionLowerRemindDialogIfNeeded$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            hubVersionLowerReminder.c(context2);
                        }
                    });
                }
            });
            builderH.setCancelable(false);
            builderH.show();
        }
    }

    public final void f(View view) {
        j.h(view, "view");
        view.setVisibility(b() ? 0 : 8);
    }
}
