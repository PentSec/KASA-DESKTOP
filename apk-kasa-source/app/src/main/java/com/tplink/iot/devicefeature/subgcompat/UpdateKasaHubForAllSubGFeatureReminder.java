package com.tplink.iot.devicefeature.subgcompat;

import android.content.Context;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.p;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qb0.a;

/* JADX INFO: compiled from: UpdateKasaHubForAllSubGFeatureReminder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0005B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devicefeature/subgcompat/UpdateKasaHubForAllSubGFeatureReminder;", "", "Landroid/content/Context;", "context", "Lpf0/j;", "a", "", "Ljava/lang/String;", "mSubDeviceIdMD5", "b", "mLowestHubFwVer", "", "c", "Z", "mHasShownUpdateHubForAllFeatureRemindDialog", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class UpdateKasaHubForAllSubGFeatureReminder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mSubDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mLowestHubFwVer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mHasShownUpdateHubForAllFeatureRemindDialog;

    public UpdateKasaHubForAllSubGFeatureReminder(String mSubDeviceIdMD5, String mLowestHubFwVer) {
        j.h(mSubDeviceIdMD5, "mSubDeviceIdMD5");
        j.h(mLowestHubFwVer, "mLowestHubFwVer");
        this.mSubDeviceIdMD5 = mSubDeviceIdMD5;
        this.mLowestHubFwVer = mLowestHubFwVer;
    }

    public final void a(final Context context) {
        final BaseALIoTDevice baseALIoTDeviceW0;
        j.h(context, "context");
        BaseALIoTDevice baseALIoTDeviceW02 = TPIoTClientManager.W0(this.mSubDeviceIdMD5);
        if (baseALIoTDeviceW02 == null || baseALIoTDeviceW02.isUserRoleTypeDevice() || !baseALIoTDeviceW02.isSubDevice() || (baseALIoTDeviceW0 = TPIoTClientManager.W0(baseALIoTDeviceW02.getParentDeviceIDMD5())) == null) {
            return;
        }
        String deviceFwVer = baseALIoTDeviceW0.getDeviceFwVer();
        a.d("UpdateHubForAllSubGFeatureReminder", "hub fw ver: " + deviceFwVer + ". target fw ver: " + this.mLowestHubFwVer);
        if (this.mHasShownUpdateHubForAllFeatureRemindDialog || !r.n(deviceFwVer, this.mLowestHubFwVer)) {
            return;
        }
        this.mHasShownUpdateHubForAllFeatureRemindDialog = true;
        l.H(context, new yf0.l<p, pf0.j>() { // from class: com.tplink.iot.devicefeature.subgcompat.UpdateKasaHubForAllSubGFeatureReminder$showUpdateHubForAllFeatureRemindDialog$2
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
            public final void invoke2(p showTPLongMaterialDialogV2) {
                j.h(showTPLongMaterialDialogV2, "$this$showTPLongMaterialDialogV2");
                showTPLongMaterialDialogV2.l(R.string.sub_device_update_hub_to_enjoy_all_features_hint);
                showTPLongMaterialDialogV2.g(R.string.rate_positive_dialog_negative_btn_text, showTPLongMaterialDialogV2.c(), null);
                int iD = showTPLongMaterialDialogV2.d();
                final BaseALIoTDevice baseALIoTDevice = baseALIoTDeviceW0;
                final Context context2 = context;
                showTPLongMaterialDialogV2.j(R.string.sensor_go_to_update_hub, iD, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicefeature.subgcompat.UpdateKasaHubForAllSubGFeatureReminder$showUpdateHubForAllFeatureRemindDialog$2.1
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
                        if (baseALIoTDevice.isLocalOnly()) {
                            CloudConnectGetStateActivity.qh(context2, baseALIoTDevice.getDeviceIdMD5());
                        } else {
                            KasaIoTFirmwareUpdateActivity.Jh(context2, baseALIoTDevice.getDeviceIdMD5());
                        }
                    }
                });
            }
        });
    }
}
