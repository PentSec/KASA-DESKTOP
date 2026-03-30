package com.tplink.iot.devicecommon.utils;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.Utils.extension.p;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.devices.sensor.view.TempHmdtReplaceBatteryFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceLowBatteryUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0018\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¨\u0006\r"}, d2 = {"Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Landroidx/fragment/app/FragmentManager;", "fm", "Lpf0/j;", "a", "", Device.DEVICE_MODEL, "b", "Landroidx/fragment/app/FragmentActivity;", "activity", "d", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class DeviceLowBatteryUtils {
    public static final void a(BaseALIoTDevice baseALIoTDevice, FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isTapoPlug()) {
            y.v(fm2, baseALIoTDevice);
            return;
        }
        if (baseALIoTDevice.isTapoProtocolSwitch()) {
            pr.a.f86751a.i(fm2, baseALIoTDevice);
            return;
        }
        if (baseALIoTDevice.isTapoSensor()) {
            a0.F(fm2, baseALIoTDevice);
            return;
        }
        if (baseALIoTDevice.isTapoEnergy()) {
            if (tr.a.q(baseALIoTDevice)) {
                tr.a.v(fm2);
            }
        } else if (baseALIoTDevice.isTapoCamera()) {
            m.c0(fm2, baseALIoTDevice);
        } else if (baseALIoTDevice.isTapoRemodelKasaEnergy()) {
            if (es.g.e(baseALIoTDevice)) {
                es.g.g(fm2);
            } else {
                TempHmdtReplaceBatteryFragment.INSTANCE.a(baseALIoTDevice.getDeviceModel()).showSingle(fm2);
            }
        }
    }

    public static final void b(String str, FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        if (str == null || str.length() == 0) {
            return;
        }
        String strH = r.h(str);
        if (pr.a.h(strH)) {
            pr.a.f86751a.j(fm2, strH);
            return;
        }
        if (a0.x(strH) || a0.v(strH) || a0.t(strH)) {
            a0.G(fm2, strH);
            return;
        }
        if (rr.a.f(strH)) {
            a0.G(fm2, strH);
            return;
        }
        if (tr.a.t(strH)) {
            tr.a.v(fm2);
        } else if (m.J(strH)) {
            m.d0(fm2, strH);
        } else if (es.g.f(strH)) {
            es.g.g(fm2);
        }
    }

    public static final void c(FragmentActivity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        com.tplink.iot.Utils.extension.l.I(activity, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils$showLowBatteryRemindDialog$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                invoke2(uVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(u showTPMaterialDialogV3) {
                kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                showTPMaterialDialogV3.l(R.string.fw_at_low_battery_message);
                u.j(showTPMaterialDialogV3, R.string.common_ok, showTPMaterialDialogV3.getBtnColorBlue(), null, 4, null);
            }
        });
    }

    public static final void d(final FragmentActivity activity, final BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(activity, "activity");
        if (baseALIoTDevice == null) {
            com.tplink.iot.Utils.extension.l.s(activity, R.string.common_unknown_device, null, 2, null);
        } else {
            com.tplink.iot.Utils.extension.l.H(activity, new yf0.l<p, pf0.j>() { // from class: com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils$showLowBatteryTipDialog$1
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
                    kotlin.jvm.internal.j.h(showTPLongMaterialDialogV2, "$this$showTPLongMaterialDialogV2");
                    showTPLongMaterialDialogV2.l(R.string.disallow_update_due_to_low_battery);
                    showTPLongMaterialDialogV2.g(R.string.common_ok, showTPLongMaterialDialogV2.getBtnColorBlack(), null);
                    int btnColorBlue = showTPLongMaterialDialogV2.getBtnColorBlue();
                    final BaseALIoTDevice baseALIoTDevice2 = baseALIoTDevice;
                    final FragmentActivity fragmentActivity = activity;
                    showTPLongMaterialDialogV2.j(R.string.trv_how_to_replace_battery, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils$showLowBatteryTipDialog$1.1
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
                            BaseALIoTDevice baseALIoTDevice3 = baseALIoTDevice2;
                            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                            kotlin.jvm.internal.j.g(supportFragmentManager, "activity.supportFragmentManager");
                            DeviceLowBatteryUtils.a(baseALIoTDevice3, supportFragmentManager);
                        }
                    });
                }
            });
        }
    }
}
