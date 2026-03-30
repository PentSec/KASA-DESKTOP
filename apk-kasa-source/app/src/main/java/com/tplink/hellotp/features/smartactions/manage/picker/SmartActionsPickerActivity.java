package com.tplink.hellotp.features.smartactions.manage.picker;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.ConditionDevicePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.GroupSmartDevicePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.ScenePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.SmartDevicePickerFragment;
import com.tplink.hellotp.features.device.filter.DeviceListFilter;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RulePickerActivity;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesAutoOffFragment;
import com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesScheduleTimePickerFragment;
import com.tplink.hellotp.features.smartactions.SmartActionTimeRangeValidator;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.hellotp.features.smartactions.manage.picker.filter.CameraRuleDeviceFilter;
import com.tplink.hellotp.features.smartactions.manage.picker.filter.SmartActionOnOffDeviceFilter;
import com.tplink.hellotp.features.smartactions.manage.picker.filter.SwitchRuleDeviceFilter;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.o;
import com.tplink.hellotp.util.r;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.smartactions.model.Rule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import km.e;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartActionsPickerActivity extends AbstractMvpActivity<b, com.tplink.hellotp.features.smartactions.manage.picker.a> implements b, RulesScheduleTimePickerFragment.e, TimeRangePickerFragment.f, RulesAutoOffFragment.c, AbstractDevicePickerFragment.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f21128o = "SmartActionsPickerActivity";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f21129p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f21130q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f21131r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private om.a f21132k;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21134b;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f21134b = iArr;
            try {
                iArr[RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21134b[RouterRuleType.TIMER_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21134b[RouterRuleType.SCENE_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21134b[RouterRuleType.CONTROL_WITH_SWITCH_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[RuleBuildingType.values().length];
            f21133a = iArr2;
            try {
                iArr2[RuleBuildingType.RULE_BUILDING_STEP_SCENE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21133a[RuleBuildingType.RULE_BUILDING_STEP_CAMERA_DEVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21133a[RuleBuildingType.RULE_BUILDING_STEP_SWITCH_DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21133a[RuleBuildingType.RULE_BUILDING_STEP_DEVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21133a[RuleBuildingType.RULE_BUILDING_STEP_DEVICE_OR_GROUP.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21133a[RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21133a[RuleBuildingType.RULE_BUILDING_STEP_TIMER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21133a[RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        String simpleName = SmartActionsPickerActivity.class.getSimpleName();
        f21129p = simpleName + "_TAG_SAVE_ERROR_DIALOG";
        f21130q = simpleName + "_TAG_IDENTICAL_DEVICES_SELECTED_DIALOG";
        f21131r = RulePickerActivity.f20259r;
    }

    @Nullable
    private tn.a Ah() {
        try {
            return (tn.a) getSupportFragmentManager().findFragmentById(i.content);
        } catch (ClassCastException e11) {
            r.b(f21128o, Log.getStackTraceString(e11));
            return null;
        }
    }

    @NonNull
    private List<String> Bh() {
        if (getIntent() == null) {
            return new ArrayList();
        }
        if (!getIntent().hasExtra("EXTRA_EXCLUDED_DEVICE_IDS")) {
            return new ArrayList();
        }
        String[] stringArrayExtra = getIntent().getStringArrayExtra("EXTRA_EXCLUDED_DEVICE_IDS");
        return stringArrayExtra == null ? new ArrayList() : Arrays.asList(stringArrayExtra);
    }

    @Nullable
    private Fragment Ch(RuleBuildingType ruleBuildingType) {
        switch (a.f21133a[ruleBuildingType.ordinal()]) {
            case 1:
                return Gh();
            case 2:
            case 3:
                return zh(ruleBuildingType);
            case 4:
                return Fh();
            case 5:
                return Eh(ruleBuildingType);
            case 6:
                return Hh();
            case 7:
                return xh();
            case 8:
                return Jh();
            default:
                return null;
        }
    }

    private om.a Dh(String str) {
        Rule ruleC = ((km.c) this.f10589a.h().get(km.c.class)).c(str);
        RouterRuleType routerRuleType = ((e) this.f10589a.h().get(e.class)).e(ruleC).toRouterRuleType();
        om.a aVar = new om.a();
        aVar.c(ruleC, routerRuleType);
        return aVar;
    }

    private Fragment Eh(RuleBuildingType ruleBuildingType) {
        return GroupSmartDevicePickerFragment.Wd(Ih("EXTRA_ITEM_ID"), ruleBuildingType, new SmartActionOnOffDeviceFilter(zd0.a.s(this).E()));
    }

    private Fragment Fh() {
        SmartDevicePickerFragment smartDevicePickerFragmentEd = SmartDevicePickerFragment.Ed(Ih("EXTRA_ITEM_ID"));
        smartDevicePickerFragmentEd.Gd(new SmartActionOnOffDeviceFilter(zd0.a.s(this).E()));
        return smartDevicePickerFragmentEd;
    }

    private Fragment Gh() {
        return ScenePickerFragment.Ed(Ih("EXTRA_ITEM_ID"));
    }

    private Fragment Hh() {
        return TextUtils.isEmpty(Ih("EXTRA_KEY_SCHEDULE")) ? RulesScheduleTimePickerFragment.Od() : RulesScheduleTimePickerFragment.Sd(Ih("EXTRA_KEY_SCHEDULE"));
    }

    private String Ih(String str) {
        return (getIntent().getExtras() == null || !getIntent().getExtras().containsKey(str)) ? "" : getIntent().getExtras().getString(str);
    }

    private Fragment Jh() {
        return TimeRangePickerFragment.ve(Ih("EXTRA_KEY_TIME_RANGE_START"), Ih("EXTRA_KEY_TIME_RANGE_END"));
    }

    private boolean Kh() {
        return yh("EXTRA_IN_EDIT_MODE");
    }

    private boolean Lh(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = Bh().iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return true;
            }
        }
        return false;
    }

    private void Mh(boolean z11) {
        tn.a aVarAh = Ah();
        if (aVarAh != null) {
            try {
                View viewFindViewById = findViewById(aVarAh.K());
                if (viewFindViewById != null && (viewFindViewById instanceof ButtonWithProgressView)) {
                    ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) viewFindViewById;
                    if (z11) {
                        buttonWithProgressView.c();
                    } else {
                        buttonWithProgressView.a();
                    }
                }
            } catch (ClassCastException e11) {
                r.b(f21128o, Log.getStackTraceString(e11));
            }
        }
    }

    private void Nh(String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str2 = f21130q;
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str2);
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.smart_action_error_trigger_and_action_conflict_title), getString(p.smart_action_error_trigger_and_action_conflict_msg, str), AlertStyleDialogFragment.Tc(this));
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (!this.f10593e || alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(this, str2);
    }

    private void Oh() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.alert_save_smart_action_error_title), getString(p.alert_save_smart_action_error_message), AlertStyleDialogFragment.Tc(this));
        alertStyleDialogFragmentGd.setCancelable(false);
        if (!this.f10593e || alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(this, f21129p);
    }

    public static void Ph(Activity activity, RuleBuildingType ruleBuildingType, String str, List<String> list) {
        Qh(activity, ruleBuildingType, str, list, null, null);
    }

    public static void Qh(Activity activity, RuleBuildingType ruleBuildingType, String str, @Nullable List<String> list, String str2, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) SmartActionsPickerActivity.class);
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (routerRuleType != null) {
            intent.putExtra("EXTRA_ROUTER_RULE_TYPE", routerRuleType.getValue());
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("EXTRA_ITEM_ID", str);
        }
        if (list != null && !list.isEmpty()) {
            intent.putExtra("EXTRA_EXCLUDED_DEVICE_IDS", (String[]) list.toArray(new String[0]));
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("EXTRA_EDITING_RULE_ID", str2);
        }
        uh(str2, intent);
        activity.startActivityForResult(intent, f21131r);
    }

    public static void Rh(Activity activity, RuleBuildingType ruleBuildingType, List<String> list) {
        Qh(activity, ruleBuildingType, null, list, null, null);
    }

    public static void Sh(Activity activity, RuleBuildingType ruleBuildingType) {
        Uh(activity, ruleBuildingType, null, null, null);
    }

    public static void Th(Activity activity, RuleBuildingType ruleBuildingType, Schedule schedule) {
        Uh(activity, ruleBuildingType, schedule, null, null);
    }

    public static void Uh(Activity activity, RuleBuildingType ruleBuildingType, Schedule schedule, String str, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) SmartActionsPickerActivity.class);
        if (schedule != null) {
            String strU = new Gson().u(schedule);
            if (!TextUtils.isEmpty(strU)) {
                intent.putExtra("EXTRA_KEY_SCHEDULE", strU);
            }
        }
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("EXTRA_EDITING_RULE_ID", str);
        }
        if (routerRuleType != null) {
            intent.putExtra("EXTRA_ROUTER_RULE_TYPE", routerRuleType.getValue());
        }
        uh(str, intent);
        activity.startActivityForResult(intent, f21131r);
    }

    public static void Vh(Activity activity, RuleBuildingType ruleBuildingType, Schedule schedule, Schedule schedule2) {
        Wh(activity, ruleBuildingType, null, schedule, schedule2);
    }

    public static void Wh(Activity activity, RuleBuildingType ruleBuildingType, String str, Schedule schedule, Schedule schedule2) {
        Intent intent = new Intent(activity, (Class<?>) SmartActionsPickerActivity.class);
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("EXTRA_EDITING_RULE_ID", str);
        }
        if (schedule != null && schedule2 != null) {
            o.f(intent, "EXTRA_KEY_TIME_RANGE_START", schedule);
            o.f(intent, "EXTRA_KEY_TIME_RANGE_END", schedule2);
        }
        uh(str, intent);
        activity.startActivityForResult(intent, f21131r);
    }

    private void Xh(int i11) {
        String strIh = Ih("EXTRA_EDITING_RULE_ID");
        RouterRuleType routerRuleTypeValueOf = RouterRuleType.valueOf(Ih("EXTRA_ROUTER_RULE_TYPE"));
        om.a aVarDh = Dh(strIh);
        int i12 = a.f21134b[routerRuleTypeValueOf.ordinal()];
        if (i12 == 1 || i12 == 2) {
            aVarDh.h(i11);
        }
        getPresenter().c7(aVarDh.d());
    }

    private void Yh(Schedule schedule) {
        om.a aVarDh = Dh(Ih("EXTRA_EDITING_RULE_ID"));
        aVarDh.l(schedule);
        getPresenter().c7(aVarDh.d());
    }

    private void Zh(wd.a aVar) {
        RuleBuildingType ruleBuildingTypeValueOf = RuleBuildingType.valueOf(Ih("KEY_BUILDING_STEP_TYPE"));
        RouterRuleType routerRuleTypeValueOf = RouterRuleType.valueOf(Ih("EXTRA_ROUTER_RULE_TYPE"));
        om.a aVarDh = Dh(Ih("EXTRA_EDITING_RULE_ID"));
        int i11 = a.f21134b[routerRuleTypeValueOf.ordinal()];
        if (i11 == 1) {
            int i12 = a.f21133a[ruleBuildingTypeValueOf.ordinal()];
            if (i12 == 2) {
                aVarDh.i(aVar.f().getDeviceId());
            } else if (i12 == 4) {
                aVarDh.j(aVar.f().getDeviceId());
            }
        } else if (i11 == 2) {
            aVarDh.i(aVar.f().getDeviceId());
            aVarDh.j(aVar.f().getDeviceId());
        } else if (i11 == 3) {
            aVarDh.j(String.valueOf(aVar.k()));
        } else if (i11 == 4) {
            int i13 = a.f21133a[ruleBuildingTypeValueOf.ordinal()];
            if (i13 == 3) {
                aVarDh.i(aVar.f().getDeviceId());
            } else if (i13 == 5) {
                if (TextUtils.isEmpty(aVar.i())) {
                    aVarDh.j(aVar.f().getDeviceId());
                    aVarDh.k("device");
                } else {
                    aVarDh.j(aVar.i());
                    aVarDh.k(MigrationParams.Trait.GROUP);
                }
            }
        }
        getPresenter().c7(aVarDh.d());
    }

    private void ai(Schedule[] scheduleArr) {
        om.a aVarDh = Dh(Ih("EXTRA_EDITING_RULE_ID"));
        aVarDh.m(lm.a.h(scheduleArr[0], scheduleArr[1]));
        getPresenter().c7(aVarDh.d());
    }

    private void th() {
        Fragment fragmentCh;
        RuleBuildingType ruleBuildingTypeValueOf = RuleBuildingType.valueOf(Ih("KEY_BUILDING_STEP_TYPE"));
        if (ruleBuildingTypeValueOf == null || (fragmentCh = Ch(ruleBuildingTypeValueOf)) == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, fragmentCh, "").commit();
    }

    private static void uh(String str, Intent intent) {
        if (TextUtils.isEmpty(str)) {
            intent.putExtra("EXTRA_IN_EDIT_MODE", false);
        } else {
            intent.putExtra("EXTRA_IN_EDIT_MODE", true);
        }
    }

    private int wh() {
        if (getIntent().getExtras() == null || !getIntent().getExtras().containsKey("EXTRA_KEY_AUTO_OFF_MINS")) {
            return -1;
        }
        return getIntent().getExtras().getInt("EXTRA_KEY_AUTO_OFF_MINS");
    }

    private Fragment xh() {
        if (wh() == -1) {
            return RulesAutoOffFragment.Dd(Ih("EXTRA_DEVICE_ID"));
        }
        return RulesAutoOffFragment.Ed(Ih("EXTRA_DEVICE_ID"), wh());
    }

    private boolean yh(String str) {
        if (getIntent() == null || !getIntent().hasExtra(str)) {
            return false;
        }
        return getIntent().getBooleanExtra(str, false);
    }

    private Fragment zh(RuleBuildingType ruleBuildingType) {
        DeviceListFilter cameraRuleDeviceFilter;
        String string = getString(p.device_picker_title);
        int i11 = a.f21133a[ruleBuildingType.ordinal()];
        if (i11 == 2) {
            string = getString(p.camera_rule_step_1_title);
            cameraRuleDeviceFilter = new CameraRuleDeviceFilter(zd0.a.s(this).E());
        } else if (i11 != 3) {
            cameraRuleDeviceFilter = null;
        } else {
            string = getString(p.control_with_switch_rule_step_1_title);
            cameraRuleDeviceFilter = new SwitchRuleDeviceFilter(zd0.a.s(this).E());
        }
        return ConditionDevicePickerFragment.Od(Ih("EXTRA_ITEM_ID"), string, ruleBuildingType, cameraRuleDeviceFilter);
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment.d
    public void D9(wd.a aVar) {
        if (aVar.f() != null && Lh(aVar.f().getDeviceId())) {
            AnalyticsUtil.l(Kh() ? "edit_smart_action" : "create_smart_action", SmartActionType.CONTROL_WITH_SWITCH.getValue(), "identical_devices_selected");
            Nh(aVar.f().getDeviceAlias());
            return;
        }
        if (Kh()) {
            Mh(true);
            Zh(aVar);
            return;
        }
        Intent intent = new Intent();
        if (aVar.f() != null) {
            intent.putExtra("EXTRA_SELECTED_DEVICE_DATA", JsonUtils.p(aVar.f()));
            intent.putExtra("EXTRA_RULE_ITEM_TITLE", aVar.e());
            intent.putExtra("EXTRA_RULE_ITEM_DETAIL", aVar.n());
        } else if (TextUtils.isEmpty(aVar.i())) {
            intent.putExtra("EXTRA_SCENE_ID", aVar.k());
        } else {
            intent.putExtra("EXTRA_SELECTED_GROUP_ID", aVar.i());
            intent.putExtra("EXTRA_RULE_ITEM_TITLE", aVar.e());
            intent.putExtra("EXTRA_RULE_ITEM_DETAIL", aVar.n());
        }
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.hellotp.features.smartactions.manage.picker.b
    public void F1() {
        Mh(false);
        Oh();
    }

    @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesScheduleTimePickerFragment.e
    public void I1() {
        String strA = xm.a.a();
        String value = SmartActionType.MOTION_SENSING.getValue();
        if (RulesScheduleTimePickerFragment.class.getName().equals(strA)) {
            value = SmartActionType.SCHEDULE_SCENE.getValue();
        }
        AnalyticsUtil.l(Kh() ? "edit_smart_action" : "create_smart_action", value, "schedule_days_not_selected");
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment.f
    public void M6(SmartActionTimeRangeValidator.SmartActionsTimeRangeError smartActionsTimeRangeError) {
        if (smartActionsTimeRangeError == SmartActionTimeRangeValidator.SmartActionsTimeRangeError.VALID) {
            return;
        }
        AnalyticsUtil.l(Kh() ? "edit_smart_action" : "create_smart_action", SmartActionType.MOTION_SENSING.getValue(), SmartActionTimeRangeValidator.SmartActionsTimeRangeError.START_END_TIME_SAME == smartActionsTimeRangeError ? "schedule_time_same_conflict" : "schedule_time_overlaps_sunset_sunrise");
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.TimeRangePickerFragment.f
    public void Qa(Schedule[] scheduleArr) {
        if (Kh()) {
            Mh(true);
            ai(scheduleArr);
            return;
        }
        Intent intent = new Intent();
        o.f(intent, "EXTRA_KEY_TIME_RANGE_START", scheduleArr[0]);
        o.f(intent, "EXTRA_KEY_TIME_RANGE_END", scheduleArr[1]);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.hellotp.features.smartactions.manage.picker.b
    public void S0() {
        Mh(false);
        finish();
    }

    @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesScheduleTimePickerFragment.e
    public void Y4(Schedule schedule) {
        if (Kh()) {
            Mh(true);
            Yh(schedule);
        } else {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_KEY_SCHEDULE", JsonUtils.p(schedule));
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesAutoOffFragment.c
    public void ah(int i11) {
        if (Kh()) {
            Mh(true);
            Xh(i11);
        } else {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_KEY_AUTO_OFF_MINS", i11);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f21132k = new om.a();
        setContentView(j.activity_base_layout);
        th();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.smartactions.manage.picker.a i1() {
        return new c((km.c) x7.i.u().h().get(km.c.class));
    }
}
