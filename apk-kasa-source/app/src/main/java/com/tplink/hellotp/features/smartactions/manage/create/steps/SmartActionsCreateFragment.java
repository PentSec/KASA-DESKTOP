package com.tplink.hellotp.features.smartactions.manage.create.steps;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.google.gson.JsonSyntaxException;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.smartactions.manage.picker.SmartActionsPickerActivity;
import com.tplink.hellotp.ui.e;
import com.tplink.hellotp.util.r;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.Collections;
import km.f;
import u7.h;
import u7.i;
import zl.c;

/* JADX INFO: loaded from: classes3.dex */
public class SmartActionsCreateFragment extends RuleBuildingFragment {
    public static final String X = "SmartActionsCreateFragment";
    private Schedule P;
    private Schedule Q;
    private CompoundButton.OnCheckedChangeListener W = new a();

    class a extends e {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SmartActionsCreateFragment.this.de(2);
            if (SmartActionsCreateFragment.this.Ke(2)) {
                int id2 = compoundButton.getId();
                if (id2 == i.radio_detail) {
                    if (SmartActionsCreateFragment.this.Ke(3)) {
                        SmartActionsCreateFragment.this.Ld(true);
                    } else {
                        SmartActionsCreateFragment.this.Ld(false);
                    }
                    SmartActionsCreateFragment.this.Ye();
                } else if (id2 == i.radio_always) {
                    SmartActionsCreateFragment.this.Ld(true);
                    SmartActionsCreateFragment.this.Fe(null, null);
                }
                ((RuleBuildingFragment) SmartActionsCreateFragment.this).f20340g.notifyDataSetChanged();
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21127b;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f21127b = iArr;
            try {
                iArr[RouterRuleType.CONTROL_WITH_SWITCH_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21127b[RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21127b[RouterRuleType.TIMER_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[RuleBuildingType.values().length];
            f21126a = iArr2;
            try {
                iArr2[RuleBuildingType.RULE_BUILDING_STEP_CAMERA_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21126a[RuleBuildingType.RULE_BUILDING_STEP_SWITCH_DEVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21126a[RuleBuildingType.RULE_BUILDING_STEP_DEVICE_OR_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21126a[RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21126a[RuleBuildingType.RULE_BUILDING_STEP_DEVICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private void De(String str, RuleBuildingType ruleBuildingType, String str2) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof om.a)) {
            return;
        }
        om.a aVar = (om.a) this.f20345q.getBuilder();
        int i11 = b.f21126a[ruleBuildingType.ordinal()];
        if (i11 == 1 || i11 == 2) {
            aVar.i(str);
            return;
        }
        if (i11 == 3 || i11 == 5) {
            int i12 = b.f21127b[this.f20342k.ordinal()];
            if (i12 == 1 || i12 == 2) {
                aVar.k(str2);
                aVar.j(str);
            } else {
                if (i12 != 3) {
                    return;
                }
                aVar.i(str);
                aVar.j(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fe(Schedule schedule, Schedule schedule2) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof om.a)) {
            return;
        }
        ((om.a) this.f20345q.getBuilder()).m(lm.a.h(schedule, schedule2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ke(int i11) {
        return this.f20340g.b(i11);
    }

    public static SmartActionsCreateFragment Le(RouterRuleType routerRuleType) {
        Bundle bundle = new Bundle();
        bundle.putString("RuleCreationStepsFragment.ROUTER_RULE_TYPE_ARG", routerRuleType.getValue());
        SmartActionsCreateFragment smartActionsCreateFragment = new SmartActionsCreateFragment();
        smartActionsCreateFragment.setArguments(bundle);
        return smartActionsCreateFragment;
    }

    private void Ve(String str, RuleBuildingType ruleBuildingType, String str2) {
        if (TextUtils.isEmpty(str)) {
            SmartActionsPickerActivity.Rh(getActivity(), ruleBuildingType, TextUtils.isEmpty(str2) ? null : Collections.singletonList(str2));
        } else {
            SmartActionsPickerActivity.Ph(getActivity(), ruleBuildingType, str, TextUtils.isEmpty(str2) ? null : Collections.singletonList(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ye() {
        SmartActionsPickerActivity.Vh(getActivity(), RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE, this.P, this.Q);
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void Ad(DeviceContext deviceContext, RuleBuildingType ruleBuildingType) {
        De(deviceContext.getDeviceId(), ruleBuildingType, "device");
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void Cd(Schedule schedule) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof om.a)) {
            return;
        }
        ((om.a) this.f20345q.getBuilder()).l(schedule);
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void Dd(Long l11) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof om.a)) {
            return;
        }
        ((om.a) this.f20345q.getBuilder()).j(String.valueOf(l11));
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void Ed(RuleBuildingType ruleBuildingType, Intent intent, zl.b bVar) {
        if (intent == null || intent.getExtras() == null) {
            super.Ed(ruleBuildingType, intent, bVar);
            return;
        }
        int i11 = b.f21126a[ruleBuildingType.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            try {
                String string = intent.getExtras().getString("EXTRA_RULE_ITEM_TITLE");
                String string2 = getString(intent.getExtras().getInt("EXTRA_RULE_ITEM_DETAIL"));
                int i12 = h.icon_edit_blue;
                if (intent.getExtras().containsKey("EXTRA_SELECTED_GROUP_ID")) {
                    this.f20350x = intent.getExtras().getString("EXTRA_SELECTED_GROUP_ID", "");
                    bVar.k(ContextCompat.getDrawable(getContext(), h.ic_groups_icon));
                    De(this.f20350x, ruleBuildingType, MigrationParams.Trait.GROUP);
                } else {
                    DeviceContext deviceContext = (DeviceContext) JsonUtils.c(intent.getExtras().getString("EXTRA_SELECTED_DEVICE_DATA"), DeviceContextImpl.class);
                    if (ruleBuildingType == RuleBuildingType.RULE_BUILDING_STEP_DEVICE_OR_GROUP) {
                        this.f20350x = deviceContext.getDeviceId();
                    } else {
                        this.f20351y = deviceContext.getDeviceId();
                    }
                    bVar.k(this.f20347s.a(deviceContext));
                    Ad(deviceContext, ruleBuildingType);
                }
                bVar.m(string);
                bVar.l(string2);
                bVar.j(i12);
                return;
            } catch (JsonSyntaxException e11) {
                r.b(X, e11.getMessage());
                return;
            }
        }
        if (i11 != 4) {
            super.Ed(ruleBuildingType, intent, bVar);
            return;
        }
        try {
            String string3 = intent.getExtras().getString("EXTRA_KEY_TIME_RANGE_START");
            String string4 = intent.getExtras().getString("EXTRA_KEY_TIME_RANGE_END");
            this.P = (Schedule) JsonUtils.c(string3, Schedule.class);
            this.Q = (Schedule) JsonUtils.c(string4, Schedule.class);
            String strC = f.INSTANCE.c(getResources(), this.P, this.Q);
            String strD = c.d(getActivity(), this.P.getWday());
            Drawable drawable = ContextCompat.getDrawable(getContext(), h.icon_timer_blue);
            Fe(this.P, this.Q);
            int i13 = h.icon_edit_blue;
            bVar.m(strC);
            bVar.l(strD);
            bVar.j(i13);
            bVar.k(drawable);
        } catch (JsonSyntaxException e12) {
            r.b(X, e12.getMessage());
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void Sd(String str, RuleBuildingType ruleBuildingType) {
        Ve(str, ruleBuildingType, null);
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void Wd(RuleBuildingType ruleBuildingType) {
        int i11 = b.f21126a[ruleBuildingType.ordinal()];
        if (i11 == 1) {
            Sd(this.f20351y, ruleBuildingType);
            return;
        }
        if (i11 == 2) {
            Ve(this.f20351y, ruleBuildingType, this.f20350x);
        } else {
            if (i11 == 3) {
                Ve(this.f20350x, ruleBuildingType, this.f20351y);
                return;
            }
            if (i11 == 4) {
                Ye();
            }
            super.Wd(ruleBuildingType);
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void ce(Schedule schedule) {
        if (schedule == null) {
            SmartActionsPickerActivity.Sh(getActivity(), RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE);
        } else {
            SmartActionsPickerActivity.Th(getActivity(), RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE, schedule);
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment, yl.a
    public String f() {
        return X;
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f20340g.e(this.W);
        return viewOnCreateView;
    }

    @Override // com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment
    protected void yd(int i11) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof om.a)) {
            return;
        }
        om.a aVar = (om.a) this.f20345q.getBuilder();
        int i12 = b.f21127b[this.f20342k.ordinal()];
        if (i12 == 2 || i12 == 3) {
            aVar.h(i11);
        }
    }
}
