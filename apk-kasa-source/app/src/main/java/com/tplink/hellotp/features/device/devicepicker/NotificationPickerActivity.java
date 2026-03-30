package com.tplink.hellotp.features.device.devicepicker;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.smartactions.SmartActionTimeRangeValidator;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.common.Schedule;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationPickerActivity extends TPActivity implements AbstractDevicePickerFragment.d, TimeRangePickerFragment.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15265f = pn.a.a();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15266a;

        static {
            int[] iArr = new int[RuleBuildingType.values().length];
            f15266a = iArr;
            try {
                iArr[RuleBuildingType.RULE_BUILDING_STEP_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15266a[RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void oh() {
        Fragment fragmentPh;
        RuleBuildingType ruleBuildingTypeValueOf = RuleBuildingType.valueOf(rh("KEY_BUILDING_STEP_TYPE"));
        if (ruleBuildingTypeValueOf == null || (fragmentPh = ph(ruleBuildingTypeValueOf)) == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, fragmentPh, "").commit();
    }

    @Nullable
    private Fragment ph(RuleBuildingType ruleBuildingType) {
        int i11 = a.f15266a[ruleBuildingType.ordinal()];
        if (i11 == 1) {
            return qh();
        }
        if (i11 != 2) {
            return null;
        }
        return sh();
    }

    private Fragment qh() {
        return NotificationDevicePickerFragment.Od(rh("EXTRA_ITEM_ID"));
    }

    private String rh(String str) {
        return (getIntent().getExtras() == null || !getIntent().getExtras().containsKey(str)) ? "" : getIntent().getExtras().getString(str);
    }

    private Fragment sh() {
        return TimeRangePickerFragment.ve(rh("EXTRA_KEY_FROM_SCHEDULE"), rh("EXTRA_KEY_TO_SCHEDULE"));
    }

    public static void th(Activity activity, RuleBuildingType ruleBuildingType) {
        uh(activity, ruleBuildingType, null, null, null);
    }

    public static void uh(Activity activity, RuleBuildingType ruleBuildingType, String str, Long l11, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) NotificationPickerActivity.class);
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (routerRuleType != null) {
            intent.putExtra("EXTRA_RULE_TYPE", routerRuleType.getValue());
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("EXTRA_ITEM_ID", str);
        }
        if (l11 != null) {
            intent.putExtra("EXTRA_EDITING_NOTIFICATION_ID", l11);
        }
        activity.startActivityForResult(intent, f15265f);
    }

    public static void vh(Activity activity, RuleBuildingType ruleBuildingType) {
        wh(activity, ruleBuildingType, null, null);
    }

    public static void wh(Activity activity, RuleBuildingType ruleBuildingType, Schedule schedule, Schedule schedule2) {
        Intent intent = new Intent(activity, (Class<?>) NotificationPickerActivity.class);
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (schedule != null && schedule2 != null) {
            String strU = new Gson().u(schedule);
            String strU2 = new Gson().u(schedule2);
            intent.putExtra("EXTRA_KEY_FROM_SCHEDULE", strU);
            intent.putExtra("EXTRA_KEY_TO_SCHEDULE", strU2);
        }
        activity.startActivityForResult(intent, f15265f);
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment.d
    public void D9(wd.a aVar) {
        Intent intent = new Intent();
        if (aVar.f() != null) {
            intent.putExtra("EXTRA_SELECTED_DEVICE_DATA", JsonUtils.p(aVar.f()));
            intent.putExtra("EXTRA_NOTIFICATION_ITEM_TITLE", aVar.e());
            intent.putExtra("EXTRA_RULE_ITEM_DETAIL", aVar.n());
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment.f
    public void Qa(Schedule[] scheduleArr) {
        Intent intent = new Intent();
        if (scheduleArr.length > 0) {
            String strP = JsonUtils.p(scheduleArr[0]);
            String strP2 = JsonUtils.p(scheduleArr[1]);
            intent.putExtra("EXTRA_KEY_FROM_SCHEDULE", strP);
            intent.putExtra("EXTRA_KEY_TO_SCHEDULE", strP2);
            setResult(-1, intent);
        }
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment.f
    public void M6(SmartActionTimeRangeValidator.SmartActionsTimeRangeError smartActionsTimeRangeError) {
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment.f
    public void I1() {
    }
}
