package com.tplink.hellotp.features.device.schedule.builder.dimmer;

import ae.f;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pn.c;
import td0.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDimmerScheduleBuilderFragment_Legacy extends AbstractDeviceScheduleBuilderFragment {

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final String f15516i2 = "com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy";
    protected BulbPreferredStateView I;
    protected BulbPreferredStateView L;
    protected BulbPreferredStateView M;
    private TextView M1;
    protected BulbPreferredStateView P;
    protected ImageView Q;
    protected LightState V1;
    protected TextView W;
    protected TextView X;
    protected TextView Y;
    protected TextView Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected TextView f15520p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    protected GradientDrawable f15521p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    protected List<LightState> f15522v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    protected View f15523x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    protected View f15524y1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected ArrayList<TextView> f15517b1 = new ArrayList<>(11);

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected ArrayList<View> f15519i1 = new ArrayList<>(4);

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    protected Map<Integer, BulbPreferredStateView> f15518b2 = new HashMap();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15525a;

        static {
            int[] iArr = new int[Action.values().length];
            f15525a = iArr;
            try {
                iArr[Action.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15525a[Action.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15525a[Action.CUSTOM_DIMMER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @NonNull
    private List<LightState> Bf(SmartDimmerDeviceState smartDimmerDeviceState) {
        if (smartDimmerDeviceState == null) {
            return Collections.emptyList();
        }
        List<LightState> preferredStates = smartDimmerDeviceState.getPreferredStates();
        return preferredStates == null ? new ArrayList() : preferredStates;
    }

    private void If(DeviceContext deviceContext) {
        this.M1.setText(getString(p.schedule_set_my_device_to, DeviceType.getDeviceTypeFrom(deviceContext).getDisplayString(getContext(), deviceContext)));
    }

    private void Vf() {
        this.Q.setSelected(false);
        this.Q.setActivated(false);
        this.f15521p1.setColor(0);
    }

    private void tf(LightState lightState) {
        ImageView imageView = this.Q;
        if (imageView != null) {
            Wf(imageView);
            Sf();
            this.f15521p1.setColor(ae.a.g(this.f15481z, lightState));
            this.f15520p0.setText(lightState.getBrightness() + "%");
            this.Q.setSelected(true);
            this.Q.setActivated(true);
        }
    }

    private void wf(LightState lightState) {
        LightState lightStateE = f.e(this.f15481z, lightState, this.f15522v1);
        if (lightStateE == null) {
            tf(lightState);
            return;
        }
        BulbPreferredStateView bulbPreferredStateView = this.f15518b2.get(lightStateE.getIndex());
        if (bulbPreferredStateView != null) {
            onClick(bulbPreferredStateView);
        }
    }

    protected void Ff() {
        Wf(this.f15523x1);
    }

    protected void Lf(int i11) {
        for (int i12 = 0; i12 < this.f15519i1.size(); i12++) {
            if (i12 == i11) {
                ((BulbPreferredStateView) this.f15519i1.get(i12)).setIsSlected(true);
            } else {
                ((BulbPreferredStateView) this.f15519i1.get(i12)).setIsSlected(false);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    @NonNull
    protected Schedule Od(Schedule schedule) {
        if (this.f15523x1.isActivated()) {
            schedule.setAction(Action.ON);
        } else if (this.f15524y1.isActivated()) {
            schedule.setAction(Action.OFF);
        } else {
            LightState lightState = this.V1;
            if (lightState != null) {
                lightState.setRelayState(1);
                schedule.setAction(Action.CUSTOM_DIMMER);
                schedule.setLightState(this.V1);
            }
        }
        return schedule;
    }

    protected void Pf() {
        this.I.setColor(ae.a.g(this.f15481z, this.f15522v1.get(0)));
        this.I.setCurrentBrightness(this.f15522v1.get(0).getBrightness().intValue());
        this.L.setColor(ae.a.g(this.f15481z, this.f15522v1.get(1)));
        this.L.setCurrentBrightness(this.f15522v1.get(1).getBrightness().intValue());
        this.M.setColor(ae.a.g(this.f15481z, this.f15522v1.get(2)));
        this.M.setCurrentBrightness(this.f15522v1.get(2).getBrightness().intValue());
        this.P.setColor(ae.a.g(this.f15481z, this.f15522v1.get(3)));
        this.P.setCurrentBrightness(this.f15522v1.get(3).getBrightness().intValue());
        this.W.setText(this.f15522v1.get(0).getBrightness() + "%");
        this.X.setText(this.f15522v1.get(1).getBrightness() + "%");
        this.Y.setText(this.f15522v1.get(2).getBrightness() + "%");
        this.Z.setText(this.f15522v1.get(3).getBrightness() + "%");
    }

    protected void Sf() {
        for (int i11 = 0; i11 < this.f15519i1.size(); i11++) {
            ((BulbPreferredStateView) this.f15519i1.get(i11)).setIsSlected(false);
        }
    }

    protected void Wf(View view) {
        if (view == null) {
            return;
        }
        view.setActivated(true);
        View view2 = this.f15523x1;
        if (view == view2) {
            this.f15524y1.setActivated(false);
            Sf();
            Vf();
            return;
        }
        View view3 = this.f15524y1;
        if (view == view3) {
            view2.setActivated(false);
            Sf();
            Vf();
        } else {
            view3.setActivated(false);
            this.f15523x1.setActivated(false);
            Vf();
        }
    }

    protected void ff() {
        Sf();
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) b.e(this.f15481z, SmartDimmerDeviceState.class);
        LightState lightState = new LightState();
        lightState.setRelayState(1);
        lightState.setBrightness(smartDimmerDeviceState.getBrightness());
        this.f15520p0.setText(smartDimmerDeviceState.getBrightness() + "%");
        this.f15521p1.setColor(ae.a.g(this.f15481z, lightState));
        this.Q.setSelected(true);
        this.Q.setActivated(true);
        this.V1 = lightState;
    }

    protected List<LightState> jf() {
        return Bf((SmartDimmerDeviceState) b.e(this.f15481z, SmartDimmerDeviceState.class));
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    protected int le() {
        return j.fragment_smart_dimmer_schedule_builder_legacy;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    protected String me() {
        return this.f15523x1.isActivated() ? "last_on_state" : this.f15524y1.isActivated() ? "off" : "custom";
    }

    protected LightState nf(int i11) {
        return this.f15522v1.get(i11);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.button_last_on) {
            Wf(view);
            return;
        }
        if (id2 == i.button_off) {
            Wf(view);
            return;
        }
        if (id2 == i.bulb_schedule_preset_icon_0) {
            Wf(view);
            Lf(0);
            this.V1 = nf(0);
            return;
        }
        if (id2 == i.bulb_schedule_preset_icon_1) {
            Wf(view);
            Lf(1);
            this.V1 = nf(1);
            return;
        }
        if (id2 == i.bulb_schedule_preset_icon_2) {
            Wf(view);
            Lf(2);
            this.V1 = nf(2);
        } else if (id2 == i.bulb_schedule_preset_icon_3) {
            Wf(view);
            Lf(3);
            this.V1 = nf(3);
        } else if (id2 != i.bulb_schedule_custom_icon) {
            super.onClick(view);
        } else {
            Wf(view);
            ff();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        pn.b.u().n(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pn.b.u().s(this);
    }

    public void onEventMainThread(c cVar) {
        onActivityResult(cVar.b(), cVar.c(), cVar.a());
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        qf(view);
        this.f15522v1 = jf();
        Pf();
        View viewFindViewById = view.findViewById(i.button_last_on);
        this.f15523x1 = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(i.button_off);
        this.f15524y1 = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.M1 = (TextView) view.findViewById(i.text_set_control_title);
        If(this.f15481z);
        Ff();
        super.onViewCreated(view, bundle);
    }

    public void qf(View view) {
        r.e(f15516i2, "initView...");
        BulbPreferredStateView bulbPreferredStateView = (BulbPreferredStateView) view.findViewById(i.bulb_schedule_preset_icon_0);
        this.I = bulbPreferredStateView;
        bulbPreferredStateView.setOnClickListener(this);
        this.I.setIsCircadianMode(false);
        this.I.setEmptyStateView();
        this.f15518b2.put(0, this.I);
        this.f15519i1.add(this.I);
        BulbPreferredStateView bulbPreferredStateView2 = (BulbPreferredStateView) view.findViewById(i.bulb_schedule_preset_icon_1);
        this.L = bulbPreferredStateView2;
        bulbPreferredStateView2.setOnClickListener(this);
        this.L.setIsCircadianMode(false);
        this.L.setEmptyStateView();
        this.f15518b2.put(1, this.L);
        this.f15519i1.add(this.L);
        BulbPreferredStateView bulbPreferredStateView3 = (BulbPreferredStateView) view.findViewById(i.bulb_schedule_preset_icon_2);
        this.M = bulbPreferredStateView3;
        bulbPreferredStateView3.setOnClickListener(this);
        this.M.setIsCircadianMode(false);
        this.M.setEmptyStateView();
        this.f15518b2.put(2, this.M);
        this.f15519i1.add(this.M);
        BulbPreferredStateView bulbPreferredStateView4 = (BulbPreferredStateView) view.findViewById(i.bulb_schedule_preset_icon_3);
        this.P = bulbPreferredStateView4;
        bulbPreferredStateView4.setOnClickListener(this);
        this.P.setIsCircadianMode(false);
        this.P.setEmptyStateView();
        this.f15518b2.put(3, this.P);
        this.f15519i1.add(this.P);
        ImageView imageView = (ImageView) view.findViewById(i.bulb_schedule_custom_icon);
        this.Q = imageView;
        imageView.setOnClickListener(this);
        GradientDrawable gradientDrawable = (GradientDrawable) this.Q.getBackground();
        this.f15521p1 = gradientDrawable;
        gradientDrawable.setColor(0);
        TextView textView = (TextView) view.findViewById(i.bulb_schedule_preset_text_0);
        this.W = textView;
        this.f15517b1.add(textView);
        TextView textView2 = (TextView) view.findViewById(i.bulb_schedule_preset_text_1);
        this.X = textView2;
        this.f15517b1.add(textView2);
        TextView textView3 = (TextView) view.findViewById(i.bulb_schedule_preset_text_2);
        this.Y = textView3;
        this.f15517b1.add(textView3);
        TextView textView4 = (TextView) view.findViewById(i.bulb_schedule_preset_text_3);
        this.Z = textView4;
        this.f15517b1.add(textView4);
        this.f15520p0 = (TextView) view.findViewById(i.bulb_schedule_custom_text);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    protected void xe(Schedule schedule) {
        if (schedule == null || schedule.getAction() == null) {
            return;
        }
        int i11 = a.f15525a[schedule.getAction().ordinal()];
        if (i11 == 1) {
            Wf(this.f15523x1);
            return;
        }
        if (i11 == 2) {
            Wf(this.f15524y1);
        } else {
            if (i11 != 3) {
                return;
            }
            LightState lightState = schedule.getLightState();
            this.V1 = lightState;
            lightState.setRelayState(1);
            wf(this.V1);
        }
    }
}
