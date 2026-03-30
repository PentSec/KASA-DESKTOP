package com.tplink.iot.robot.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.robot.common.RobotDeviceModel;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanErrorType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotPromptType;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: RobotUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b0\u00101J$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\"\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0007J\"\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0004H\u0007J\"\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0007J\u001a\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001aH\u0007J\"\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001aH\u0007J!\u0010\"\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\"\u0010#J\u0014\u0010%\u001a\u0004\u0018\u00010\u0004*\u00020\u000e2\u0006\u0010$\u001a\u00020\u0007J\u0014\u0010'\u001a\u0004\u0018\u00010\u0004*\u00020\u000e2\u0006\u0010&\u001a\u00020\u0007J\u0010\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u0007J \u0010-\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020+J\u0016\u0010.\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0004J \u0010/\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001a¨\u00062"}, d2 = {"Lcom/tplink/iot/robot/utils/RobotUtils;", "", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTAvatarType;", "sceneAvatar", "", Device.DEVICE_MODEL, "specs", "", "m", "k", "l", "g", "f", "e", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "textView", "resId", "Lpf0/j;", "p", "resetStr", "q", "o", "Landroid/app/Activity;", "n", "Lkotlin/Function0;", "leaveListener", "x", "action", "t", "meterArea", "areaUnit", "", "d", "(Ljava/lang/Integer;Ljava/lang/Integer;)D", "errorCode", "i", "promptCode", "j", "h", "activity", NotificationCompat.CATEGORY_MESSAGE, "", "long", "y", "w", "r", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RobotUtils f48893a = new RobotUtils();

    /* JADX INFO: compiled from: RobotUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48894a;

        static {
            int[] iArr = new int[RobotDeviceModel.values().length];
            try {
                iArr[RobotDeviceModel.ROBOT_RV10.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV10_LITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV10_PLUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV30.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV30_PLUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f48894a = iArr;
        }
    }

    private RobotUtils() {
    }

    public static final int e(String deviceModel) {
        j.h(deviceModel, "deviceModel");
        return (!StringsKt__StringsKt.F(deviceModel, "RV10", false, 2, null) && StringsKt__StringsKt.F(deviceModel, "RV30", false, 2, null)) ? R.drawable.robot_detail_model_rv30 : R.drawable.model_robot_rv10_detail;
    }

    public static final int f(String deviceModel) {
        j.h(deviceModel, "deviceModel");
        if (!StringsKt__StringsKt.F(deviceModel, "RV10", false, 2, null)) {
            return StringsKt__StringsKt.F(deviceModel, "RV30", false, 2, null) ? StringsKt__StringsKt.F(deviceModel, "Plus", false, 2, null) ? R.mipmap.model_robot_rv30_plus : R.drawable.robot_detail_model_rv30 : R.mipmap.model_robot_rv10_lite;
        }
        if (StringsKt__StringsKt.F(deviceModel, "Plus", false, 2, null)) {
            return R.mipmap.model_robot_rv10_plus;
        }
        StringsKt__StringsKt.F(deviceModel, "Lite", false, 2, null);
        return R.mipmap.model_robot_rv10_lite;
    }

    public static final int g(String deviceModel) {
        int i11 = a.f48894a[RobotDeviceModel.INSTANCE.a(deviceModel).ordinal()];
        return (i11 == 1 || i11 == 2) ? R.drawable.vac_fw_rv10 : i11 != 3 ? i11 != 4 ? i11 != 5 ? R.drawable.vac_fw_rv10 : R.drawable.vac_fw_rv30_plus : R.drawable.vac_fw_rv30 : R.drawable.vac_fw_rv10_plus;
    }

    public static final int k(String deviceModel) {
        return R.mipmap.iot_vac_36;
    }

    public static final int l(String deviceModel) {
        return R.mipmap.iot_vac_48;
    }

    public static final int m(EnumIoTAvatarType sceneAvatar, String deviceModel, String specs) {
        j.h(sceneAvatar, "sceneAvatar");
        return R.mipmap.iot_vac_b1_70;
    }

    public static final void n(Activity context, String str) {
        j.h(context, "context");
        if (str != null) {
            String strF = kt.d.f("robotVac" + StringsKt__StringsKt.F0(t.y(t.y(str, "\\(.*?)", "", false, 4, null), SSLClient.WHITE_SPACE, "", false, 4, null)).toString());
            j.g(strF, "getFeedbackFaqWithProductType(productType)");
            HelpAndFeedbackActivity.mh(context, strF, context.getString(R.string.iot_robot_vacuums), new EnumFeedbackCategory[]{EnumFeedbackCategory.ROBOVAC});
        }
    }

    public static final void o(Context context, TextView textView, int i11) {
        j.h(context, "context");
        try {
            String string = context.getString(i11);
            j.g(string, "context.getString(resId)");
            SpannableString spannableString = new SpannableString(string);
            int iQ = StringsKt__StringsKt.Q(string, "%1$s", 0, false, 6, null);
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.robot_vac_btn_area);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableString.setSpan(new ImageSpan(drawable), iQ, iQ + 4, 17);
            }
            if (textView == null) {
                return;
            }
            textView.setText(spannableString);
        } catch (Exception e11) {
            qb0.a.d("robotResetText", "e:" + e11.getMessage());
        }
    }

    public static final void p(Context context, TextView textView, int i11) {
        j.h(context, "context");
        String string = context.getString(i11);
        j.g(string, "context.getString(resId)");
        q(context, textView, string);
    }

    public static final void q(Context context, TextView textView, String resetStr) {
        j.h(context, "context");
        j.h(resetStr, "resetStr");
        try {
            SpannableString spannableString = new SpannableString(resetStr);
            int iQ = StringsKt__StringsKt.Q(resetStr, "%1$s", 0, false, 6, null);
            int iQ2 = StringsKt__StringsKt.Q(resetStr, "%2$s", 0, false, 6, null);
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.robot_vac_btn_area);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableString.setSpan(new ImageSpan(drawable), iQ, iQ + 4, 17);
            }
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.robot_vac_btn_home);
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                spannableString.setSpan(new ImageSpan(drawable2), iQ2, iQ2 + 4, 17);
            }
            if (textView == null) {
                return;
            }
            textView.setText(spannableString);
        } catch (Exception e11) {
            qb0.a.d("robotResetText", "e:" + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(yf0.a aVar, View view) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static final void t(Context context, final yf0.a<pf0.j> aVar) {
        j.h(context, "context");
        new TPLongMaterialDialogV2.Builder(context).setTitle(R.string.robot_pause_mapping).g(context.getString(R.string.robot_pause_mapping_tips, 10)).m(R.string.robot_pause_task, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.utils.c
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotUtils.u(aVar, view);
            }
        }).j(R.string.common_cancel, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.utils.d
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotUtils.v(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(yf0.a aVar, View view) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static final void x(Context context, final yf0.a<pf0.j> leaveListener) {
        j.h(context, "context");
        j.h(leaveListener, "leaveListener");
        l.I(context, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.robot.utils.RobotUtils$showLeaveDialog$1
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
                showTPMaterialDialogV3.l(R.string.not_save_tip);
                u.g(showTPMaterialDialogV3, R.string.common_stay, showTPMaterialDialogV3.getBtnColorBlue(), null, 4, null);
                int btnColorRed = showTPMaterialDialogV3.getBtnColorRed();
                final yf0.a<pf0.j> aVar = leaveListener;
                showTPMaterialDialogV3.i(R.string.common_leave, btnColorRed, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.utils.RobotUtils$showLeaveDialog$1.1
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
                        aVar.invoke();
                    }
                });
            }
        });
    }

    public static /* synthetic */ void z(RobotUtils robotUtils, Activity activity, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        robotUtils.y(activity, str, z11);
    }

    public final double d(Integer meterArea, Integer areaUnit) {
        int iIntValue = meterArea != null ? meterArea.intValue() : 0;
        return (areaUnit != null && areaUnit.intValue() == 1) ? ((double) iIntValue) * 10.764d : iIntValue;
    }

    public final String h(int errorCode) {
        int i11;
        if (errorCode == RobotCleanErrorType.ROBOT_ERR_COLLISION_STUCK.getValue()) {
            i11 = 3460;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_EDGE_STUCK.getValue()) {
            i11 = 3461;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_MIDDLE_STUCK.getValue()) {
            i11 = 3462;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_LIDAR_STUCK_OR_ENTANGLED.getValue()) {
            i11 = 3463;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_CLIFF_BLOCKED.getValue()) {
            i11 = 3464;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_LIDAR_OBSTRUCTED.getValue()) {
            i11 = 3465;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_BATTERY.getValue()) {
            i11 = 3467;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_WHEEL.getValue()) {
            i11 = 3468;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_EDGE_SWEEP.getValue()) {
            i11 = 3469;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_SUCTION_FAN.getValue()) {
            i11 = 3470;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_MIDDLE_SWEEP.getValue()) {
            i11 = 3471;
        } else if (errorCode == RobotCleanErrorType.ROBOT_ERR_LIDAR_ERROR.getValue()) {
            i11 = 3472;
        } else {
            if (errorCode != RobotCleanErrorType.ROBOT_ERR_WATER_PUMP.getValue()) {
                return null;
            }
            i11 = 3473;
        }
        return "https://www.tp-link.com/support/faq/" + i11 + '/';
    }

    public final String i(Context context, int i11) {
        j.h(context, "<this>");
        if (i11 == RobotCleanErrorType.ROBOT_ERR_WHEEL_STUCK.getValue()) {
            return context.getString(R.string.robot_err_wheel_stuck);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_EDGE_STUCK.getValue()) {
            return context.getString(R.string.robot_err_edge_stuck);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_MIDDLE_STUCK.getValue()) {
            return context.getString(R.string.robot_err_middle_stuck);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_SUSPEND.getValue()) {
            return context.getString(R.string.robot_err_suspend);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_COLLISION_STUCK.getValue()) {
            return context.getString(R.string.robot_err_collision_stuck);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_TRAPPED.getValue()) {
            return context.getString(R.string.robot_err_trapped);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_CLIFF_BLOCKED.getValue()) {
            return context.getString(R.string.robot_err_cliff_blocked);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_BATTERY.getValue()) {
            return context.getString(R.string.robot_err_battery);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_WHEEL.getValue()) {
            return context.getString(R.string.robot_err_wheel);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_EDGE_SWEEP.getValue()) {
            return context.getString(R.string.robot_err_edge_sweep);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_MIDDLE_SWEEP.getValue()) {
            return context.getString(R.string.robot_err_middle_sweep);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_SUCTION_FAN.getValue()) {
            return context.getString(R.string.robot_err_suction_fan);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_WATER_PUMP.getValue()) {
            return context.getString(R.string.robot_err_water_pump);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_DUST_BOX_UNINSTALL.getValue()) {
            return context.getString(R.string.robot_err_dust_box_uninstall);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_DEVICE_TILTING.getValue()) {
            return context.getString(R.string.robot_err_device_tilting);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_LIDAR_OBSTRUCTED.getValue()) {
            return context.getString(R.string.robot_err_lidar_obstructed);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_LIDAR_STUCK_OR_ENTANGLED.getValue()) {
            return context.getString(R.string.robot_err_lidar_stuck_or_entangled);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_LIDAR_ERROR.getValue()) {
            return context.getString(R.string.robot_err_lidar_error);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_FAILED_TO_LOCATE_CLEANING.getValue()) {
            return context.getString(R.string.robot_err_failed_to_locate_cleaning);
        }
        if (i11 == RobotCleanErrorType.ROBOT_ERR_FAILED_TO_LOCATE_HEADING_HOME.getValue()) {
            return context.getString(R.string.robot_err_failed_to_locate_heading_home);
        }
        return null;
    }

    public final String j(Context context, int i11) {
        j.h(context, "<this>");
        if (i11 == RobotPromptType.ROBOT_PROMPT_LOW_BATTERY_START.getValue()) {
            return context.getString(R.string.robot_operation_start_clean_failed_low_battery);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_LOW_BATTERY_START2.getValue()) {
            return context.getString(R.string.robot_prompt_low_battery_start2);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_MOP_INSTALL.getValue()) {
            return context.getString(R.string.robot_prompt_mop_install);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_MOP_REMOVE.getValue()) {
            return context.getString(R.string.robot_prompt_mop_remove);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_START_COLLECT_DUST.getValue()) {
            return context.getString(R.string.robot_prompt_start_collect_dust);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_CHARGE_UNKNOWN.getValue()) {
            return context.getString(R.string.robot_prompt_charge_unknown);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_DUST_BAG_FULL.getValue()) {
            return context.getString(R.string.robot_prompt_dust_bag_full);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_DUST_BAG_UNINSTALLED.getValue()) {
            return context.getString(R.string.robot_prompt_no_dust_bag);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_DUST_STUCK.getValue()) {
            return context.getString(R.string.robot_prompt_dust_stuck);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_FREQUENT_DUST.getValue()) {
            return context.getString(R.string.robot_prompt_collect_dust_frequently);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_DESIGNATED_AREA_LIMIT.getValue()) {
            return context.getString(R.string.robot_prompt_designated_area_limit);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_RECREATING_MAP.getValue()) {
            return context.getString(R.string.robot_prompt_recreating_map);
        }
        if (i11 == RobotPromptType.ROBOT_PROMPT_RESTRICTED_AREA_DETECTED.getValue()) {
            return context.getString(R.string.robot_prompt_restricted_area_detected);
        }
        return null;
    }

    public final void r(Context context, final yf0.a<pf0.j> aVar) {
        j.h(context, "context");
        new TPLongMaterialDialogV2.Builder(context).setMessage(R.string.robot_confirm_stop_build_map_tips).l(R.string.robot_stop_anyway, R.color.common_iot_red, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.utils.e
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotUtils.s(aVar, view);
            }
        }).i(R.string.common_cancel, R.color.common_iot_main_blue, null).setCancelable(true).c(true).create().show();
    }

    public final void w(Activity activity, String msg) {
        j.h(activity, "activity");
        j.h(msg, "msg");
        new TPMaterialDialogV3.Builder(activity).i(msg).m(R.string.common_ok).show();
    }

    public final void y(Activity activity, String msg, boolean z11) {
        j.h(activity, "activity");
        j.h(msg, "msg");
        TSnackbar.D(TSnackbar.s(activity), msg, z11 ? 5000 : 3000, va0.a.r(10, activity)).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(View view) {
    }
}
