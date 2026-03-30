package com.tplink.iot.devicefeature.firmware.errorstatus;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.p;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.devices.sensor.view.TempHmdtSensorRestartGuideFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.db.android.model.Device;
import es.g;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: FirmwareErrorStatusUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a2\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u001a<\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u001a\u0018\u0010\u0012\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0010\u001a\u0018\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0002¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "firmwareDownloadState", "", "b", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lpf0/j;", "gotItAction", "howToRestartAction", "c", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "d", "Landroidx/fragment/app/FragmentManager;", "fm", "f", "", Device.DEVICE_MODEL, "showTopContent", "Landroidx/fragment/app/Fragment;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class FirmwareErrorStatusUtils {
    public static final Fragment a(String str, boolean z11) {
        if (str == null || str.length() == 0) {
            return new Fragment();
        }
        String strH = r.h(str);
        if (pr.a.h(strH)) {
            return BaseRestartGuideFragment.INSTANCE.a(pr.a.f86751a.c(strH), z11);
        }
        if (a0.x(strH) || a0.v(strH) || a0.t(strH) || a0.C(strH)) {
            BaseRestartGuideFragment.Companion companion = BaseRestartGuideFragment.INSTANCE;
            BaseRestartGuideFragment<?> baseRestartGuideFragmentG = a0.g(strH);
            j.g(baseRestartGuideFragmentG, "getRestartGuideFragment(pureModel)");
            return companion.a(baseRestartGuideFragmentG, z11);
        }
        if (!rr.a.f(strH)) {
            return tr.a.t(strH) ? BaseRestartGuideFragment.INSTANCE.a(tr.a.h(), z11) : g.f(strH) ? BaseRestartGuideFragment.INSTANCE.a(g.b(), z11) : new Fragment();
        }
        BaseRestartGuideFragment.Companion companion2 = BaseRestartGuideFragment.INSTANCE;
        BaseRestartGuideFragment<?> baseRestartGuideFragmentG2 = a0.g(strH);
        j.g(baseRestartGuideFragmentG2, "getRestartGuideFragment(pureModel)");
        return companion2.a(baseRestartGuideFragmentG2, z11);
    }

    public static final boolean b(FirmwareDownloadState firmwareDownloadState) {
        return firmwareDownloadState != null && firmwareDownloadState.getStatus() == -1003;
    }

    public static final void c(Context context, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        j.h(context, "context");
        l.H(context, new yf0.l<p, pf0.j>() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils$showFirmwareErrorStatusRemindDialog$1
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
                showTPLongMaterialDialogV2.l(R.string.fw_transfer_failed);
                showTPLongMaterialDialogV2.g(R.string.common_ok, showTPLongMaterialDialogV2.getBtnColorBlack(), aVar);
                showTPLongMaterialDialogV2.j(R.string.how_to_restart, showTPLongMaterialDialogV2.getBtnColorBlue(), aVar2);
            }
        });
    }

    public static final void d(final FragmentActivity activity, final BaseALIoTDevice baseALIoTDevice, yf0.a<pf0.j> aVar, yf0.a<pf0.j> aVar2) {
        j.h(activity, "activity");
        if (aVar == null) {
            aVar = new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils$showFirmwareErrorStatusRemindDialog$2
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
                    activity.finish();
                }
            };
        }
        if (aVar2 == null) {
            aVar2 = new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils$showFirmwareErrorStatusRemindDialog$3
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
                    BaseALIoTDevice baseALIoTDevice2 = baseALIoTDevice;
                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                    j.g(supportFragmentManager, "activity.supportFragmentManager");
                    FirmwareErrorStatusUtils.f(baseALIoTDevice2, supportFragmentManager);
                }
            };
        }
        c(activity, aVar, aVar2);
    }

    public static /* synthetic */ void e(FragmentActivity fragmentActivity, BaseALIoTDevice baseALIoTDevice, yf0.a aVar, yf0.a aVar2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        if ((i11 & 8) != 0) {
            aVar2 = null;
        }
        d(fragmentActivity, baseALIoTDevice, aVar, aVar2);
    }

    public static final void f(BaseALIoTDevice baseALIoTDevice, FragmentManager fm2) {
        j.h(fm2, "fm");
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isTapoProtocolSwitch()) {
            pr.a.f86751a.l(fm2, baseALIoTDevice);
            return;
        }
        if (baseALIoTDevice.isTapoSensor()) {
            a0.I(fm2, baseALIoTDevice);
            return;
        }
        if (baseALIoTDevice.isTapoEnergy()) {
            if (tr.a.q(baseALIoTDevice)) {
                tr.a.f90185a.w(fm2);
            }
        } else if (baseALIoTDevice.isTapoRemodelKasaEnergy()) {
            if (g.e(baseALIoTDevice)) {
                g.f75388a.h(fm2);
            } else {
                TempHmdtSensorRestartGuideFragment.INSTANCE.a(baseALIoTDevice.getDeviceModel()).showSingle(fm2);
            }
        }
    }
}
