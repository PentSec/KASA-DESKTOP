package com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail;

import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.triggersensor.TriggerSensorManagerActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.SelectTimeBottomSheet;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.SwitchOnOffActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideActivity;
import com.tplink.hellotp.ui.CircleTimePickerView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import gh.b;
import java.util.ArrayList;
import java.util.List;
import pn.d;
import u7.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CreateEditSmartModeFragment extends AbstractMvpFragment<b, com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a> implements b, CircleTimePickerView.a, d, SelectTimeBottomSheet.a {
    private ImageView A;
    private DeleteSmartModeButton B;
    private View H;
    private CircleTimePickerView I;
    private View L;
    private TextView M;
    private TextView P;
    private ImageView Q;
    private TextView W;
    private List<Routine> X;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f13615i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13616k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f13617o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private gh.a f13621r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private gh.a f13622s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f13623v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private gh.a f13624w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f13625x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f13626y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f13627z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13618p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13620q = true;
    private View.OnClickListener Y = new View.OnClickListener() { // from class: pc.n
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f86425a.wf(view);
        }
    };
    private View.OnClickListener Z = new View.OnClickListener() { // from class: pc.o
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f86426a.Bf(view);
        }
    };

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View.OnClickListener f13619p0 = new View.OnClickListener() { // from class: pc.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f86410a.Ff(view);
        }
    };

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private View.OnClickListener f13614b1 = new View.OnClickListener() { // from class: pc.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f86411a.tf(view);
        }
    };

    class a extends com.google.gson.reflect.a<List<Routine>> {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bf(View view) {
        SwitchOnOffActivity.rh(getActivity(), this.I.getSelectedPos(), 17, 0);
    }

    private int De(List<Routine> list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return list.size();
    }

    private void Fe(SmartMode smartMode) {
        List<Routine> routineList = smartMode.getRoutineList();
        if (routineList == null || routineList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < routineList.size(); i11++) {
            arrayList.add(new CircleTimePickerView.b(routineList.get(i11).getStartTime(), routineList.get(i11).getEndTime(), routineList.get(i11).getColor()));
        }
        this.I.setTimeCirques(arrayList, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ff(View view) {
        SwitchOnOffActivity.th(getActivity(), this.I.getSelectedPos(), 23, this.f13615i.getDeviceId());
    }

    private void Hg(SmartMode smartMode) {
        String strR = oc.a.r(getContext(), smartMode, Boolean.valueOf(this.f13618p), Boolean.valueOf(this.f13620q));
        if (TextUtils.isEmpty(strR)) {
            this.W.setVisibility(8);
        } else {
            this.W.setText(strR);
            this.W.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void If(ActionDialogFragment actionDialogFragment, View view) {
        actionDialogFragment.dismiss();
        ag();
    }

    private void Ig(Routine routine) {
        if (routine == null) {
            return;
        }
        cg(true);
        this.M.setText(oc.a.y(getContext(), routine.getStartTime()));
        this.P.setText(oc.a.z(getContext(), routine.getEndTime()));
        this.f13627z.setText(getString(p.from_to, oc.a.y(getContext(), routine.getStartTime()), oc.a.z(getContext(), routine.getEndTime())));
        ((GradientDrawable) this.Q.getBackground()).setColor(this.I.getSelectedCirqueRGBColor());
        this.f13621r.x(oc.a.q(getContext(), routine.getOnTriggerType()));
        this.f13621r.A(false);
        this.f13622s.x(oc.a.j(getContext(), routine.getOnBrightness(), routine.getOnStatus() == 0));
        this.f13622s.A(false);
        this.f13623v.setText(oc.a.p(getContext(), routine.getOnTriggerType(), routine.getOnStatus(), routine.getOnBrightness(), this.f13615i));
        this.f13624w.x(oc.a.o(getContext(), routine.getOffTriggerType(), routine.getOffWaitTime()));
        this.f13624w.A(false);
        this.f13625x.setText(oc.a.w(getContext(), routine.getOffTriggerType(), routine.getOffWaitTime()));
    }

    private void Jg(boolean z11) {
        this.H.setVisibility(z11 ? 8 : 0);
        this.L.setVisibility(z11 ? 8 : 0);
    }

    private void Ke(View view) {
        ((TextView) view.findViewById(i.text_title)).setText(getString(this.f13616k ? p.edit_rule : p.create_rule));
        ((ImageView) view.findViewById(i.image_nav_icon)).setOnClickListener(new View.OnClickListener() { // from class: pc.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f86418a.Ve(view2);
            }
        });
        this.L = view.findViewById(i.ll_smart_mode_time);
        TextView textView = (TextView) view.findViewById(i.tv_routine_start_time);
        this.M = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: pc.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f86419a.Ye(view2);
            }
        });
        TextView textView2 = (TextView) view.findViewById(i.tv_routine_end_time);
        this.P = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: pc.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f86420a.Ze(view2);
            }
        });
        this.H = view.findViewById(i.layout_auto_mode_setting);
        TextView textView3 = (TextView) view.findViewById(i.tv_default_manual_control_msg);
        if (textView3 != null) {
            textView3.setText(getString(p.default_manual_control_msg, oc.a.t(getContext(), this.f13615i)));
        }
        CircleTimePickerView circleTimePickerView = (CircleTimePickerView) view.findViewById(i.create_edit_smart_mode_timer_selector);
        this.I = circleTimePickerView;
        circleTimePickerView.setOnTimeChanged(this);
        this.I.setEditMode(true);
        this.I.setRefreshOnCirqueChanged(true);
        TextView textView4 = (TextView) view.findViewById(i.text_nav_action);
        this.f13626y = textView4;
        textView4.setTextColor(getResources().getColor(f.button_primary));
        this.f13626y.setOnClickListener(new View.OnClickListener() { // from class: pc.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f86421a.ff(view2);
            }
        });
        cg(false);
        ((TextView) view.findViewById(i.button_add_time)).setOnClickListener(new View.OnClickListener() { // from class: pc.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f86422a.jf(view2);
            }
        });
        TextView textView5 = (TextView) view.findViewById(i.tv_trigger_time);
        this.f13627z = textView5;
        textView5.setText(getString(p.from_to, "00:00", "00:00"));
        ImageView imageView = (ImageView) view.findViewById(i.iv_delete_routine);
        this.A = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: pc.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f86423a.nf(view2);
            }
        });
        DeleteSmartModeButton deleteSmartModeButton = (DeleteSmartModeButton) view.findViewById(i.button_delete);
        this.B = deleteSmartModeButton;
        if (!this.f13616k) {
            deleteSmartModeButton.setVisibility(8);
        }
        this.B.setOnClickListener(new View.OnClickListener() { // from class: pc.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f86424a.qf(view2);
            }
        });
        Jg(!this.f13616k);
        View viewFindViewById = view.findViewById(i.view_row_switch_on_trigger_mode);
        if (viewFindViewById != null) {
            gh.a aVar = new gh.a(viewFindViewById);
            this.f13621r = aVar;
            aVar.a(new b.C0502b().o(getString(p.trigger)).p(this.Y).n());
            this.f13621r.A(true);
        }
        View viewFindViewById2 = view.findViewById(i.view_row_auto_on_brightness_value);
        if (viewFindViewById2 != null) {
            if (!oc.a.D(this.f13615i)) {
                viewFindViewById2.setVisibility(8);
            }
            gh.a aVar2 = new gh.a(viewFindViewById2);
            this.f13622s = aVar2;
            aVar2.a(new b.C0502b().o(getString(p.group_details_tab_brightness)).p(this.Z).n());
            this.f13622s.A(true);
        }
        this.f13623v = (TextView) view.findViewById(i.switch_on_des);
        View viewFindViewById3 = view.findViewById(i.view_row_switch_off_trigger_mode);
        if (viewFindViewById != null) {
            gh.a aVar3 = new gh.a(viewFindViewById3);
            this.f13624w = aVar3;
            aVar3.a(new b.C0502b().o(getString(p.trigger)).p(this.f13619p0).n());
            this.f13624w.A(true);
        }
        this.f13625x = (TextView) view.findViewById(i.switch_off_des);
        this.Q = (ImageView) view.findViewById(i.iv_routine_circle_tag);
        TextView textView6 = (TextView) view.findViewById(i.state_indicator);
        this.W = textView6;
        textView6.setOnClickListener(this.f13614b1);
    }

    private boolean Le(Routine routine, Routine routine2) {
        return routine.getColor() == routine2.getColor() && routine.getStartTime() == routine2.getStartTime() && routine.getEndTime() == routine2.getEndTime() && routine.getOnTriggerType() == routine2.getOnTriggerType() && routine.getOnBrightness() == routine2.getOnBrightness() && routine.getOffTriggerType() == routine2.getOffTriggerType() && routine.getOffWaitTime() == routine2.getOffWaitTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lf(ActionDialogFragment actionDialogFragment, View view) {
        actionDialogFragment.dismiss();
        Xf();
    }

    private void Lg(Routine routine) {
        if (routine == null) {
            return;
        }
        Jg(false);
        Ig(routine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pf(ActionDialogFragment actionDialogFragment, View view) {
        SmartModeDataManager.INSTANCE.clearData();
        actionDialogFragment.dismiss();
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(View view) {
        sg();
    }

    private void Vf() {
        if (getPresenter() != null) {
            if (this.f13616k) {
                getPresenter().B1(this.f13615i);
            } else if (this.f13617o) {
                w7(SmartModeDataManager.INSTANCE.getCurrentSmartMode());
            } else if (oc.a.D(this.f13615i)) {
                getPresenter().N1(this.f13615i);
            }
        }
    }

    public static CreateEditSmartModeFragment Wf(String str, boolean z11, SmartMode smartMode, boolean z12, boolean z13, boolean z14) {
        Bundle bundle = new Bundle();
        bundle.putString("CreateEditModeFragment_EXTRA_KEY_DEVICE_ID", str);
        bundle.putBoolean("CreateEditModeFragmentEXTRA_KEY_IS_EDIT", z11);
        bundle.putSerializable("CreateEditModeFragment_EXTRA_KEY_SMART_MODE", smartMode);
        bundle.putBoolean("CreateEditModeFragmentEXTRA_KEY_IS_PREDEFINED", z12);
        bundle.putBoolean("CreateEditModeFragmentEXTRA_KEY_IS_MOTION_SENSOR_ENABLED", z13);
        bundle.putBoolean("CreateEditModeFragmentEXTRA_KEY_IS_LIGHT_SENSOR_ENABLED", z14);
        CreateEditSmartModeFragment createEditSmartModeFragment = new CreateEditSmartModeFragment();
        createEditSmartModeFragment.setArguments(bundle);
        return createEditSmartModeFragment;
    }

    private void Xf() {
        SmartModeDataManager smartModeDataManager = SmartModeDataManager.INSTANCE;
        smartModeDataManager.deleteRoutineByPosition(this.I.getSelectedPos());
        this.I.h();
        if (this.I.getSelectedPos() == -1) {
            Jg(true);
            cg(false);
        } else {
            Ig(smartModeDataManager.getRoutineByPosition(this.I.getSelectedPos()));
        }
        Hg(smartModeDataManager.getCurrentSmartMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(View view) {
        vg(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(View view) {
        vg(false);
    }

    private void ag() {
        if (getPresenter() != null) {
            this.B.a(true);
            getPresenter().m(this.f13615i, SmartModeDataManager.INSTANCE.getCurrentSmartMode().getId());
        }
    }

    private void bg() {
        SmartModeDataManager smartModeDataManager = SmartModeDataManager.INSTANCE;
        if (smartModeDataManager.getCurrentSmartMode() == null || getPresenter() == null) {
            return;
        }
        f1(true);
        if (this.f13616k) {
            getPresenter().t5(this.f13615i, smartModeDataManager.getCurrentSmartMode());
        } else {
            getPresenter().a4(this.f13615i, smartModeDataManager.getCurrentSmartMode());
        }
    }

    private void cg(boolean z11) {
        this.f13626y.setEnabled(z11);
        if (z11) {
            this.f13626y.setTextColor(getResources().getColor(f.blue_robins_egg));
        } else {
            this.f13626y.setTextColor(getResources().getColor(f.gray_dark));
        }
    }

    private void dg() {
        final ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.delete_rule));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.delete_mode_msg));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Jc(p.button_cancel);
        actionDialogFragment.Pc(p.button_delete);
        actionDialogFragment.Lc(new View.OnClickListener() { // from class: pc.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f86416a.If(actionDialogFragment, view);
            }
        });
        actionDialogFragment.setCancelable(true);
        actionDialogFragment.show(getChildFragmentManager(), "CreateEditModeFragmentDELETE_SMART_MODE_DIALOG_TAG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff(View view) {
        bg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jf(View view) {
        pe();
    }

    private void lg() {
        Routine routineByPosition = SmartModeDataManager.INSTANCE.getRoutineByPosition(this.I.getSelectedPos());
        if (routineByPosition == null) {
            return;
        }
        final ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.delete_select_rule_confirm_dialog_msg, oc.a.y(getContext(), routineByPosition.getStartTime()), oc.a.z(getContext(), routineByPosition.getEndTime())));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Jc(p.button_cancel);
        actionDialogFragment.Pc(p.button_delete);
        actionDialogFragment.Lc(new View.OnClickListener() { // from class: pc.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f86414a.Lf(actionDialogFragment, view);
            }
        });
        actionDialogFragment.setCancelable(true);
        actionDialogFragment.show(getChildFragmentManager(), "CreateEditModeFragmentDELETE_SELECT_MODE_DIALOG_TAG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(View view) {
        lg();
    }

    private void ng() {
        final ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.mode_not_save_confirm_dialog_title));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.mode_not_save_confirm_dialog_msg));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Jc(p.button_cancel);
        actionDialogFragment.Pc(p.button_leave);
        actionDialogFragment.Lc(new View.OnClickListener() { // from class: pc.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f86412a.Pf(actionDialogFragment, view);
            }
        });
        actionDialogFragment.setCancelable(true);
        actionDialogFragment.show(getChildFragmentManager(), "CreateEditModeFragmentDELETE_SMART_MODE_DIALOG_TAG");
    }

    private void pe() {
        if (this.I.getTimeCirques() != null && this.I.getCurrentTimeNumbers() >= 4) {
            Snackbar.make(getView(), getString(p.over_max_routine_count_msg, 4), 0).show();
            return;
        }
        int iB = this.I.b();
        if (-1 == iB) {
            Snackbar.make(getView(), getString(p.can_not_add_new_routine), 0).show();
            return;
        }
        SmartModeDataManager smartModeDataManager = SmartModeDataManager.INSTANCE;
        smartModeDataManager.addDefaultRoutineToSmartMode(this.I.getSelectedCirqueStartTime(), this.I.getSelectedCirqueEndTime(), this.I.getSelectedCirqueColor(), iB);
        Lg(smartModeDataManager.getRoutineByPosition(this.I.getSelectedPos()));
        Hg(smartModeDataManager.getCurrentSmartMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qf(View view) {
        dg();
    }

    private void sg() {
        List<Routine> routineList;
        int iDe;
        boolean z11;
        SmartModeDataManager smartModeDataManager = SmartModeDataManager.INSTANCE;
        if (smartModeDataManager.getCurrentSmartMode() != null) {
            routineList = smartModeDataManager.getCurrentSmartMode().getRoutineList();
            iDe = De(routineList);
        } else {
            routineList = null;
            iDe = 0;
        }
        if (iDe != De(this.X)) {
            ng();
            return;
        }
        if (iDe == 0) {
            getActivity().finish();
            return;
        }
        for (int i11 = 0; i11 < iDe; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 >= iDe) {
                    z11 = false;
                    break;
                } else {
                    if (Le(routineList.get(i11), this.X.get(i12))) {
                        z11 = true;
                        break;
                    }
                    i12++;
                }
            }
            if (!z11) {
                ng();
                return;
            }
        }
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void tf(View view) {
        if (this.f13615i == null) {
            return;
        }
        int iV = oc.a.v(SmartModeDataManager.INSTANCE.getCurrentSmartMode(), Boolean.valueOf(this.f13618p), Boolean.valueOf(this.f13620q));
        if (iV == 2) {
            TriggerSensorManagerActivity.sh(getActivity(), 17, this.f13615i.getDeviceId());
        } else if (iV == 1 || iV == 3) {
            TriggerSensorManagerActivity.sh(getActivity(), 16, this.f13615i.getDeviceId());
        }
    }

    private void tg() {
        Snackbar.make(getView(), getString(p.set_time_conflict_remind), 0).show();
    }

    @Nullable
    private void ve() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("CreateEditModeFragment_EXTRA_KEY_DEVICE_ID") || !arguments.containsKey("CreateEditModeFragmentEXTRA_KEY_IS_EDIT")) {
            getActivity().finish();
            return;
        }
        String string = arguments.getString("CreateEditModeFragment_EXTRA_KEY_DEVICE_ID", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f13615i = x7.i.u().c().z(string);
        this.f13616k = arguments.getBoolean("CreateEditModeFragmentEXTRA_KEY_IS_EDIT", false);
        if (arguments.containsKey("CreateEditModeFragmentEXTRA_KEY_IS_PREDEFINED")) {
            this.f13617o = arguments.getBoolean("CreateEditModeFragmentEXTRA_KEY_IS_PREDEFINED");
        }
        if (arguments.containsKey("CreateEditModeFragment_EXTRA_KEY_SMART_MODE")) {
            SmartMode smartMode = (SmartMode) arguments.getSerializable("CreateEditModeFragment_EXTRA_KEY_SMART_MODE");
            SmartModeDataManager.INSTANCE.setCurrentSmartMode(smartMode);
            if (this.f13616k && smartMode != null && smartMode.getRoutineList() != null) {
                this.X = (List) JsonUtils.d(JsonUtils.p(smartMode.getRoutineList()), new a().getType());
            }
        } else {
            SmartModeDataManager.INSTANCE.createDefaultSmartMode();
        }
        if (arguments.containsKey("CreateEditModeFragmentEXTRA_KEY_IS_MOTION_SENSOR_ENABLED")) {
            this.f13618p = arguments.getBoolean("CreateEditModeFragmentEXTRA_KEY_IS_MOTION_SENSOR_ENABLED");
        }
        if (arguments.containsKey("CreateEditModeFragmentEXTRA_KEY_IS_LIGHT_SENSOR_ENABLED")) {
            this.f13620q = arguments.getBoolean("CreateEditModeFragmentEXTRA_KEY_IS_LIGHT_SENSOR_ENABLED");
        }
    }

    private void vg(boolean z11) {
        Routine routine = SmartModeDataManager.INSTANCE.getCurrentSmartMode().getRoutineList().get(this.I.getSelectedPos());
        if (routine == null) {
            return;
        }
        SelectTimeBottomSheet selectTimeBottomSheetRc = SelectTimeBottomSheet.Rc(z11, z11 ? routine.getStartTime() : routine.getEndTime());
        selectTimeBottomSheetRc.Tc(this);
        selectTimeBottomSheetRc.show(getActivity().getSupportFragmentManager(), SelectTimeBottomSheet.f13631e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wf(View view) {
        SwitchOnOffActivity.uh(getActivity(), this.I.getSelectedPos(), 22);
    }

    private void xe(SmartMode smartMode) {
        List<Routine> routineList = smartMode.getRoutineList();
        if (routineList == null || routineList.isEmpty()) {
            return;
        }
        int iL = oc.a.l(getContext());
        for (int i11 = 0; i11 < routineList.size(); i11++) {
            Routine routine = routineList.get(i11);
            if (routine.getStartTime() < iL && routine.getEndTime() > iL) {
                this.I.P(i11);
                Ig(routine);
                return;
            }
        }
        if (this.I.getSelectedPos() == -1) {
            this.I.P(0);
            Ig(routineList.get(0));
        }
    }

    private void yg() {
        final ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.smart_control_conflict));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.smart_control_conflict_msg, oc.a.t(getContext(), this.f13615i)));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Jc(p.empty_word);
        actionDialogFragment.Pc(p.button_ok);
        actionDialogFragment.Lc(new View.OnClickListener() { // from class: pc.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                actionDialogFragment.dismiss();
            }
        });
        actionDialogFragment.setCancelable(true);
        actionDialogFragment.show(getChildFragmentManager(), "CreateEditModeFragmentSMART_MODE_CONFLICTED_DIALOG_TAG");
    }

    private void zg() {
        Routine routineByPosition = SmartModeDataManager.INSTANCE.getRoutineByPosition(this.I.getSelectedPos());
        if (routineByPosition != null && routineByPosition.getOnTriggerType() == 0 && routineByPosition.getOffTriggerType() == 0) {
            yg();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void Ca() {
        Snackbar.make(getView(), getString(p.set_time_conflict_remind), 0).show();
    }

    @Override // com.tplink.hellotp.ui.CircleTimePickerView.a
    public void J6(int i11, int i12, int i13) {
        r.e("wwww", "wwww: onTimeChanged: " + i11 + "   " + i12 + "   " + i13);
        List<Routine> routineList = SmartModeDataManager.INSTANCE.getCurrentSmartMode().getRoutineList();
        if (routineList != null && !routineList.isEmpty()) {
            Routine routine = routineList.get(i13);
            routine.setStartTime(i11);
            routine.setEndTime(i12);
        }
        Pg();
    }

    public void Pg() {
        SmartModeDataManager smartModeDataManager = SmartModeDataManager.INSTANCE;
        if (smartModeDataManager.getCurrentSmartMode() == null || this.I.getSelectedPos() == -1) {
            Jg(true);
            return;
        }
        List<Routine> routineList = smartModeDataManager.getCurrentSmartMode().getRoutineList();
        if (routineList == null || routineList.isEmpty()) {
            Jg(true);
        } else {
            Lg(routineList.get(this.I.getSelectedPos()));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void Q0(boolean z11) {
        this.B.a(false);
        if (z11) {
            getActivity().finish();
        } else {
            i();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.SelectTimeBottomSheet.a
    public void Qa(boolean z11, int i11) {
        Routine routine = SmartModeDataManager.INSTANCE.getCurrentSmartMode().getRoutineList().get(this.I.getSelectedPos());
        if (routine == null) {
            return;
        }
        int iR = z11 ? this.I.R(i11) : this.I.Q(i11);
        if (-2 == iR) {
            tg();
            return;
        }
        if (-1 == iR) {
            Snackbar.make(getView(), getString(p.routine_time_at_least_one_hour), 0).show();
            return;
        }
        if (z11) {
            routine.setStartTime(this.I.getSelectedCirqueStartTime());
        } else {
            routine.setEndTime(this.I.getSelectedCirqueEndTime());
        }
        Pg();
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void a(String str) {
        if (str != null) {
            Snackbar.make(getView(), str, 0).show();
        } else {
            i();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void a1() {
        this.B.a(false);
        i();
    }

    @Override // com.tplink.hellotp.ui.CircleTimePickerView.a
    public void e0(int i11) {
        r.e("wwww", "wwww: selectedNumber: " + i11);
        if (i11 == -1) {
            Jg(true);
            this.I.f();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void f1(boolean z11) {
        if (getActivity() != null) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), ln.b.f82009a, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void i() {
        Snackbar.make(getView(), getString(p.text_something_went_wrong), 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if ((i11 == 22 || i11 == 23) && i12 == -1) {
            Hg(SmartModeDataManager.INSTANCE.getCurrentSmartMode());
            zg();
            return;
        }
        if (i11 == SmartModeGuideActivity.f13777o) {
            int intExtra = intent.getIntExtra("KEY_SELECTED_MODE_POS", 0);
            List<SmartMode> listH = oc.a.h();
            if (listH == null || intExtra >= listH.size()) {
                return;
            }
            SmartMode smartMode = listH.get(intExtra);
            SmartModeDataManager smartModeDataManager = SmartModeDataManager.INSTANCE;
            smartModeDataManager.updateCurrentRoutine(smartMode.getRoutineList());
            w7(smartModeDataManager.getCurrentSmartMode());
            return;
        }
        if (i11 == TriggerSensorManagerActivity.f13595i && i12 == -1 && intent != null && intent.getExtras() != null && intent.getExtras().containsKey("KEY_EXTRA_FRAGMENT_CODE")) {
            int i13 = intent.getExtras().getInt("KEY_EXTRA_FRAGMENT_CODE");
            if (i13 == 16) {
                if (intent.getExtras().containsKey("KEY_EXTRA_RETURN_STATE")) {
                    this.f13618p = intent.getExtras().getBoolean("KEY_EXTRA_RETURN_STATE");
                    Hg(SmartModeDataManager.INSTANCE.getCurrentSmartMode());
                    return;
                }
                return;
            }
            if (i13 == 17 && intent.getExtras().containsKey("KEY_EXTRA_RETURN_STATE")) {
                this.f13620q = intent.getExtras().getBoolean("KEY_EXTRA_RETURN_STATE");
                Hg(SmartModeDataManager.INSTANCE.getCurrentSmartMode());
            }
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        sg();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_create_edit_smart_mode, viewGroup, false);
        ve();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Pg();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ke(view);
        Vf();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: re, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a i1() {
        return new c(zd0.a.s(getContext()), getContext());
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void s3(boolean z11) {
        if (!this.f13616k) {
            SmartControlActivity.INSTANCE.a(getActivity(), this.f13615i);
        }
        getActivity().finish();
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void w7(SmartMode smartMode) {
        if (smartMode == null) {
            return;
        }
        Fe(smartMode);
        xe(smartMode);
        Hg(smartMode);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b
    public void Ha(ManualAction manualAction) {
    }
}
