package com.tplink.iot.devices.wifiswitch.utils;

import android.app.Activity;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.firmware.AutoUpdateHintActivity;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WiFiSwitchDialogUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/utils/WiFiSwitchDialogUtils;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "quickSetupInfoBean", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchDialogUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WiFiSwitchDialogUtils f41854a = new WiFiSwitchDialogUtils();

    private WiFiSwitchDialogUtils() {
    }

    public final void a(final Activity activity, final CommonQuickSetupBean commonQuickSetupBean) {
        j.h(activity, "activity");
        l.I(activity, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.utils.WiFiSwitchDialogUtils$showExitDimmingTestRemindDialogWhenOnboarding$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                invoke2(uVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(u showTPMaterialDialogV3) {
                j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                showTPMaterialDialogV3.l(R.string.p135_dimmer_test_exit_double_check_dialog_content);
                u.g(showTPMaterialDialogV3, R.string.common_cancel, showTPMaterialDialogV3.getBtnColorBlack(), null, 4, null);
                int btnColorBlue = showTPMaterialDialogV3.getBtnColorBlue();
                final Activity activity2 = activity;
                final CommonQuickSetupBean commonQuickSetupBean2 = commonQuickSetupBean;
                showTPMaterialDialogV3.i(R.string.action_exit, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.utils.WiFiSwitchDialogUtils$showExitDimmingTestRemindDialogWhenOnboarding$1.1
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
                        AutoUpdateHintActivity.a aVar = AutoUpdateHintActivity.f56382p;
                        Activity activity3 = activity2;
                        CommonQuickSetupBean commonQuickSetupBean3 = commonQuickSetupBean2;
                        if (commonQuickSetupBean3 == null) {
                            commonQuickSetupBean3 = new CommonQuickSetupBean();
                        }
                        aVar.a(activity3, commonQuickSetupBean3);
                        activity2.finish();
                    }
                });
            }
        });
    }
}
