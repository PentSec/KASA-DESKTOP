package com.tplink.hellotp.features.rules.builder;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.ScenePickerFragment;
import com.tplink.hellotp.features.device.devicepicker.SensorPickerFragment;
import com.tplink.hellotp.features.device.devicepicker.SmartDevicePickerFragment;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesAutoOffFragment;
import com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesScheduleTimePickerFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.router.iotrouter.rules.RouterRules;
import com.tplinkra.router.iotrouter.xml.Rule;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RulePickerActivity extends AbstractMvpActivity<c, b> implements c, RulesScheduleTimePickerFragment.e, RulesAutoOffFragment.c, AbstractDevicePickerFragment.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f20257p = "RulePickerActivity";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20258q = RulePickerActivity.class.getSimpleName() + "_TAG_SAVE_ERROR_DIALOG";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f20259r = pn.a.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RouterRules f20260k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.rules.d f20261o;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20263b;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f20263b = iArr;
            try {
                iArr[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20263b[RouterRuleType.TIMER_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20263b[RouterRuleType.SCENE_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RuleBuildingType.values().length];
            f20262a = iArr2;
            try {
                iArr2[RuleBuildingType.RULE_BUILDING_STEP_SCENE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20262a[RuleBuildingType.RULE_BUILDING_STEP_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20262a[RuleBuildingType.RULE_BUILDING_STEP_DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20262a[RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20262a[RuleBuildingType.RULE_BUILDING_STEP_TIMER.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private Long Ah(String str) {
        if (getIntent() == null || getIntent().getLongExtra(str, 0L) == 0) {
            return null;
        }
        return Long.valueOf(getIntent().getLongExtra(str, 0L));
    }

    @Nullable
    private Fragment Bh(RuleBuildingType ruleBuildingType) {
        int i11 = a.f20262a[ruleBuildingType.ordinal()];
        if (i11 == 1) {
            return Eh();
        }
        if (i11 == 2) {
            return Fh();
        }
        if (i11 == 3) {
            return Dh();
        }
        if (i11 == 4) {
            return Gh();
        }
        if (i11 != 5) {
            return null;
        }
        return xh();
    }

    private vl.d Ch(Long l11) {
        Rule ruleG = ((com.tplink.hellotp.features.rules.a) this.f20260k).g(l11);
        vl.d dVar = new vl.d();
        dVar.c(ruleG);
        return dVar;
    }

    private Fragment Dh() {
        SmartDevicePickerFragment smartDevicePickerFragmentEd = SmartDevicePickerFragment.Ed(Hh("EXTRA_ITEM_ID"));
        smartDevicePickerFragmentEd.Gd(new RuleDeviceListFilter());
        return smartDevicePickerFragmentEd;
    }

    private Fragment Eh() {
        return ScenePickerFragment.Ed(Hh("EXTRA_ITEM_ID"));
    }

    private Fragment Fh() {
        return SensorPickerFragment.Ed(Hh("EXTRA_ITEM_ID"));
    }

    private Fragment Gh() {
        return TextUtils.isEmpty(Hh("EXTRA_KEY_SCHEDULE")) ? RulesScheduleTimePickerFragment.Od() : RulesScheduleTimePickerFragment.Sd(Hh("EXTRA_KEY_SCHEDULE"));
    }

    private String Hh(String str) {
        return (getIntent().getExtras() == null || !getIntent().getExtras().containsKey(str)) ? "" : getIntent().getExtras().getString(str);
    }

    private boolean Ih() {
        return yh("EXTRA_IN_EDIT_MODE");
    }

    private void Jh(boolean z11) {
        tn.a aVarZh = zh();
        if (aVarZh != null) {
            try {
                View viewFindViewById = findViewById(aVarZh.K());
                if (viewFindViewById != null && (viewFindViewById instanceof ButtonWithProgressView)) {
                    ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) viewFindViewById;
                    if (z11) {
                        buttonWithProgressView.c();
                    } else {
                        buttonWithProgressView.a();
                    }
                }
            } catch (ClassCastException e11) {
                r.b(f20257p, Log.getStackTraceString(e11));
            }
        }
    }

    private void Kh() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.alert_save_smart_action_error_title), getString(p.alert_save_smart_action_error_message), AlertStyleDialogFragment.Tc(this));
        alertStyleDialogFragmentGd.setCancelable(false);
        if (!this.f10593e || alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(this, f20258q);
    }

    public static void Lh(Activity activity, RuleBuildingType ruleBuildingType, String str, int i11) {
        Mh(activity, ruleBuildingType, str, i11, null, null);
    }

    public static void Mh(Activity activity, RuleBuildingType ruleBuildingType, String str, int i11, Long l11, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) RulePickerActivity.class);
        intent.putExtra("EXTRA_DEVICE_ID", str);
        intent.putExtra("EXTRA_KEY_AUTO_OFF_MINS", i11);
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (l11 != null) {
            intent.putExtra("EXTRA_EDITING_RULE_ID", l11);
        }
        if (routerRuleType != null) {
            intent.putExtra("EXTRA_ROUTER_RULE_TYPE", routerRuleType.getValue());
        }
        uh(l11, intent);
        activity.startActivityForResult(intent, f20259r);
    }

    public static void Nh(Activity activity, RuleBuildingType ruleBuildingType) {
        Ph(activity, ruleBuildingType, null, null, null);
    }

    public static void Oh(Activity activity, RuleBuildingType ruleBuildingType, String str) {
        Ph(activity, ruleBuildingType, str, null, null);
    }

    public static void Ph(Activity activity, RuleBuildingType ruleBuildingType, String str, Long l11, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) RulePickerActivity.class);
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (routerRuleType != null) {
            intent.putExtra("EXTRA_ROUTER_RULE_TYPE", routerRuleType.getValue());
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("EXTRA_ITEM_ID", str);
        }
        if (l11 != null) {
            intent.putExtra("EXTRA_EDITING_RULE_ID", l11);
        }
        uh(l11, intent);
        activity.startActivityForResult(intent, f20259r);
    }

    public static void Qh(Activity activity, RuleBuildingType ruleBuildingType) {
        Sh(activity, ruleBuildingType, null, null, null);
    }

    public static void Rh(Activity activity, RuleBuildingType ruleBuildingType, Schedule schedule) {
        Sh(activity, ruleBuildingType, schedule, null, null);
    }

    public static void Sh(Activity activity, RuleBuildingType ruleBuildingType, Schedule schedule, Long l11, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) RulePickerActivity.class);
        if (schedule != null) {
            String strU = new Gson().u(schedule);
            if (!TextUtils.isEmpty(strU)) {
                intent.putExtra("EXTRA_KEY_SCHEDULE", strU);
            }
        }
        if (ruleBuildingType != null) {
            intent.putExtra("KEY_BUILDING_STEP_TYPE", ruleBuildingType.getValue());
        }
        if (l11 != null) {
            intent.putExtra("EXTRA_EDITING_RULE_ID", l11);
        }
        if (routerRuleType != null) {
            intent.putExtra("EXTRA_ROUTER_RULE_TYPE", routerRuleType.getValue());
        }
        uh(l11, intent);
        activity.startActivityForResult(intent, f20259r);
    }

    private void Th(int i11) {
        Long lAh = Ah("EXTRA_EDITING_RULE_ID");
        RouterRuleType routerRuleTypeValueOf = RouterRuleType.valueOf(Hh("EXTRA_ROUTER_RULE_TYPE"));
        vl.d dVarCh = Ch(lAh);
        int i12 = a.f20263b[routerRuleTypeValueOf.ordinal()];
        if (i12 == 1) {
            dVarCh.i(i11);
        } else if (i12 == 2) {
            dVarCh.j(i11);
        }
        getPresenter().q2(dVarCh.d());
    }

    private void Uh(Schedule schedule) {
        vl.d dVarCh = Ch(Ah("EXTRA_EDITING_RULE_ID"));
        dVarCh.r(schedule, this.f20261o.l());
        getPresenter().q2(dVarCh.d());
    }

    private void Vh(wd.a aVar) {
        RuleBuildingType ruleBuildingTypeValueOf = RuleBuildingType.valueOf(Hh("KEY_BUILDING_STEP_TYPE"));
        RouterRuleType routerRuleTypeValueOf = RouterRuleType.valueOf(Hh("EXTRA_ROUTER_RULE_TYPE"));
        vl.d dVarCh = Ch(Ah("EXTRA_EDITING_RULE_ID"));
        int i11 = a.f20263b[routerRuleTypeValueOf.ordinal()];
        if (i11 == 1) {
            int i12 = a.f20262a[ruleBuildingTypeValueOf.ordinal()];
            if (i12 == 2) {
                dVarCh.o(aVar.f());
            } else if (i12 == 3) {
                dVarCh.h(aVar.f(), routerRuleTypeValueOf);
            }
        } else if (i11 == 2) {
            dVarCh.o(aVar.f());
            dVarCh.h(aVar.f(), routerRuleTypeValueOf);
        } else if (i11 == 3) {
            dVarCh.l(aVar.k());
        }
        getPresenter().q2(dVarCh.d());
    }

    private void th() {
        Fragment fragmentBh;
        RuleBuildingType ruleBuildingTypeValueOf = RuleBuildingType.valueOf(Hh("KEY_BUILDING_STEP_TYPE"));
        if (ruleBuildingTypeValueOf == null || (fragmentBh = Bh(ruleBuildingTypeValueOf)) == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, fragmentBh, "").commit();
    }

    private static void uh(Long l11, Intent intent) {
        if (l11 == null) {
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
            return RulesAutoOffFragment.Dd(Hh("EXTRA_DEVICE_ID"));
        }
        return RulesAutoOffFragment.Ed(Hh("EXTRA_DEVICE_ID"), wh());
    }

    private boolean yh(String str) {
        if (getIntent() == null || !getIntent().hasExtra(str)) {
            return false;
        }
        return getIntent().getBooleanExtra(str, false);
    }

    @Nullable
    private tn.a zh() {
        try {
            return (tn.a) getSupportFragmentManager().findFragmentById(i.content);
        } catch (ClassCastException e11) {
            r.b(f20257p, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment.d
    public void D9(wd.a aVar) {
        if (Ih()) {
            Jh(true);
            Vh(aVar);
            return;
        }
        Intent intent = new Intent();
        if (aVar.f() != null) {
            intent.putExtra("EXTRA_SELECTED_DEVICE_DATA", JsonUtils.p(aVar.f()));
            intent.putExtra("EXTRA_RULE_ITEM_TITLE", aVar.e());
            intent.putExtra("EXTRA_RULE_ITEM_DETAIL", aVar.n());
        } else {
            intent.putExtra("EXTRA_SCENE_ID", aVar.k());
        }
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.hellotp.features.rules.builder.c
    public void F1() {
        Jh(false);
        Kh();
    }

    @Override // com.tplink.hellotp.features.rules.builder.c
    public void S0() {
        Jh(false);
        finish();
    }

    @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesScheduleTimePickerFragment.e
    public void Y4(Schedule schedule) {
        if (Ih()) {
            Jh(true);
            Uh(schedule);
        } else {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_KEY_SCHEDULE", JsonUtils.p(schedule));
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesAutoOffFragment.c
    public void ah(int i11) {
        if (Ih()) {
            Jh(true);
            Th(i11);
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
        this.f20261o = x7.i.u().m().a();
        setContentView(j.activity_base_layout);
        th();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] */
    public b i1() {
        this.f20260k = x7.i.u().m().b();
        return new d(this.f20260k, zd0.a.s(getApplicationContext()));
    }

    @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.RulesScheduleTimePickerFragment.e
    public void I1() {
    }
}
