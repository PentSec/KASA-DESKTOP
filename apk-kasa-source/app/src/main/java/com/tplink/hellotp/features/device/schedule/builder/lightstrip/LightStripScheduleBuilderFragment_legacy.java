package com.tplink.hellotp.features.device.schedule.builder.lightstrip;

import ae.a;
import ae.f;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import td0.b;
import u7.i;

/* JADX INFO: compiled from: LightStripScheduleBuilderFragment_legacy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b(\u0010)J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J&\u0010\u000f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J$\u0010\u0013\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0002H\u0014J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0014J\b\u0010\u0018\u001a\u00020\bH\u0014J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0014J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u001c\u001a\u00020\bH\u0014J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014J\u0012\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001dH\u0014R\u0018\u0010$\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/lightstrip/LightStripScheduleBuilderFragment_legacy;", "Lcom/tplink/hellotp/features/device/schedule/builder/dimmer/SmartDimmerScheduleBuilderFragment_Legacy;", "", FirebaseAnalytics.Param.INDEX, "Lcom/tplinkra/iot/devices/common/LightState;", "Xf", "Landroid/view/View;", "v", "Lpf0/j;", "cg", "Lcom/tplink/hellotp/ui/BulbPreferredStateView;", "presetView", "Landroid/widget/TextView;", "presetTv", EnumAutoLightControlType.TYPE_PRESET, "dg", "scheduleLightState", "bg", "ag", "lg", "le", "view", "qf", "Ff", "Pf", "", "jf", "onClick", "ff", "Lcom/tplinkra/iot/devices/common/Schedule;", "rule", "Od", "schedule", "xe", "p2", "Lcom/tplink/hellotp/ui/BulbPreferredStateView;", "preset4", "v2", "Landroid/widget/TextView;", "preset4Tv", "<init>", "()V", "y2", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripScheduleBuilderFragment_legacy extends SmartDimmerScheduleBuilderFragment_Legacy {

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private BulbPreferredStateView preset4;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private TextView preset4Tv;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public Map<Integer, View> f15550x2 = new LinkedHashMap();

    private final LightState Xf(int index) {
        List<LightState> list = this.f15522v1;
        if (list == null) {
            return null;
        }
        for (LightState lightState : list) {
            Integer index2 = lightState.getIndex();
            if (index2 != null && index2.intValue() == index) {
                return lightState;
            }
        }
        return null;
    }

    private final void ag(LightState lightState) {
        if (this.Q != null) {
            if (lightState.getMode() == LightMode.LAST_STATUS) {
                Wf(this.f15523x1);
                return;
            }
            Wf(this.Q);
            Sf();
            this.f15521p1.setColor(a.g(this.f15481z, lightState));
            TextView textView = this.f15520p0;
            StringBuilder sb2 = new StringBuilder();
            Integer brightness = lightState.getBrightness();
            sb2.append(brightness != null ? String.valueOf(brightness) : null);
            sb2.append('%');
            textView.setText(sb2.toString());
            this.Q.setSelected(true);
            this.Q.setActivated(true);
        }
    }

    private final void bg(LightState lightState) {
        LightState lightStateE = f.e(this.f15481z, lightState, this.f15522v1);
        if (lightStateE == null) {
            ag(lightState);
            return;
        }
        BulbPreferredStateView bulbPreferredStateView = this.f15518b2.get(lightStateE.getIndex());
        if (bulbPreferredStateView != null) {
            onClick(bulbPreferredStateView);
        }
    }

    private final void cg(int i11, View view) {
        if (Xf(i11) != null) {
            Wf(view);
            Lf(i11);
            LightState lightStateXf = Xf(i11);
            this.V1 = lightStateXf;
            lightStateXf.setMode(LightMode.CUSTOMIZE_PRESET);
        }
    }

    private final void dg(BulbPreferredStateView bulbPreferredStateView, TextView textView, LightState lightState) {
        if (lightState != null) {
            lg(bulbPreferredStateView, textView, lightState);
        }
    }

    private final void lg(BulbPreferredStateView bulbPreferredStateView, TextView textView, LightState lightState) {
        if (lightState.getLightingEffectState() != null) {
            return;
        }
        if (bulbPreferredStateView != null) {
            bulbPreferredStateView.setColor(a.g(this.f15481z, lightState));
            Integer brightness = lightState.getBrightness();
            j.e(brightness);
            bulbPreferredStateView.setCurrentBrightness(brightness.intValue());
        }
        if (textView != null) {
            textView.setVisibility(0);
            StringBuilder sb2 = new StringBuilder();
            Integer brightness2 = lightState.getBrightness();
            sb2.append(brightness2 != null ? String.valueOf(brightness2) : null);
            sb2.append('%');
            textView.setText(sb2.toString());
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy
    protected void Ff() {
        ImageView imageView = this.Q;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy, com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    protected Schedule Od(Schedule rule) {
        j.h(rule, "rule");
        if (this.f15523x1.isActivated()) {
            rule.setAction(Action.CUSTOM);
            LightState lightState = new LightState();
            lightState.setMode(LightMode.LAST_STATUS);
            lightState.setColorTemperature(0);
            lightState.setHue(0);
            lightState.setBrightness(0);
            lightState.setSaturation(0);
            lightState.setRelayState(1);
            rule.setLightState(lightState);
        } else if (this.f15524y1.isActivated()) {
            rule.setAction(Action.OFF);
        } else {
            LightState lightState2 = this.V1;
            if (lightState2 != null) {
                lightState2.setRelayState(1);
                rule.setAction(Action.CUSTOM);
                rule.setLightState(this.V1);
            }
        }
        return rule;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy
    protected void Pf() {
        dg(this.I, this.W, Xf(0));
        dg(this.L, this.X, Xf(1));
        dg(this.M, this.Y, Xf(2));
        dg(this.P, this.Z, Xf(3));
        dg(this.preset4, this.preset4Tv, Xf(4));
    }

    public void _$_clearFindViewByIdCache() {
        this.f15550x2.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f15550x2;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy
    protected void ff() {
        LightState lightState;
        Sf();
        LightDeviceState lightDeviceState = (LightDeviceState) b.e(this.f15481z, LightDeviceState.class);
        if (lightDeviceState == null || (lightState = lightDeviceState.getLightState()) == null) {
            return;
        }
        LightState lightState2 = new LightState();
        lightState2.merge(lightState);
        lightState2.setRelayState(1);
        Integer brightness = lightState.getBrightness();
        String strValueOf = brightness != null ? String.valueOf(brightness) : null;
        this.f15520p0.setText(strValueOf + '%');
        lightState2.setMode(LightMode.CUSTOMIZE_PRESET);
        this.f15521p1.setColor(a.g(this.f15481z, lightState2));
        this.Q.setSelected(true);
        this.Q.setActivated(true);
        this.V1 = lightState2;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy
    protected List<LightState> jf() {
        List<LightState> listR = f.r(this.f15481z);
        ArrayList arrayList = new ArrayList();
        if (listR != null) {
            arrayList.addAll(listR);
        }
        return arrayList;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy, com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    protected int le() {
        return u7.j.fragment_light_strip_schedule_builder_legacy;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy, com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.button_last_on;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            Wf(view);
            return;
        }
        int i12 = i.button_off;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            Wf(view);
            return;
        }
        int i13 = i.bulb_schedule_preset_icon_0;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            cg(0, view);
            return;
        }
        int i14 = i.bulb_schedule_preset_icon_1;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            cg(1, view);
            return;
        }
        int i15 = i.bulb_schedule_preset_icon_2;
        if (numValueOf != null && numValueOf.intValue() == i15) {
            cg(2, view);
            return;
        }
        int i16 = i.bulb_schedule_preset_icon_3;
        if (numValueOf != null && numValueOf.intValue() == i16) {
            cg(3, view);
            return;
        }
        int i17 = i.bulb_schedule_preset_icon_4;
        if (numValueOf != null && numValueOf.intValue() == i17) {
            cg(4, view);
            return;
        }
        int i18 = i.bulb_schedule_custom_icon;
        if (numValueOf == null || numValueOf.intValue() != i18) {
            super.onClick(view);
        } else {
            Wf(view);
            ff();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy
    public void qf(View view) {
        super.qf(view);
        BulbPreferredStateView bulbPreferredStateView = (BulbPreferredStateView) _$_findCachedViewById(i.bulb_schedule_preset_icon_4);
        this.preset4 = bulbPreferredStateView;
        if (bulbPreferredStateView != null) {
            bulbPreferredStateView.setIsDrawNumber(false);
        }
        BulbPreferredStateView bulbPreferredStateView2 = this.preset4;
        if (bulbPreferredStateView2 != null) {
            bulbPreferredStateView2.setIsCircadianMode(false);
        }
        BulbPreferredStateView bulbPreferredStateView3 = this.preset4;
        if (bulbPreferredStateView3 != null) {
            bulbPreferredStateView3.setEmptyStateView();
        }
        BulbPreferredStateView bulbPreferredStateView4 = this.preset4;
        if (bulbPreferredStateView4 != null) {
            bulbPreferredStateView4.setOnClickListener(this);
        }
        this.preset4Tv = (TextViewPlus) _$_findCachedViewById(i.bulb_schedule_preset_text_4);
        this.f15519i1.add(this.preset4);
        this.f15517b1.add(this.preset4Tv);
        Map<Integer, BulbPreferredStateView> presetIndexToViewMap = this.f15518b2;
        j.g(presetIndexToViewMap, "presetIndexToViewMap");
        presetIndexToViewMap.put(4, this.preset4);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment_Legacy, com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    protected void xe(Schedule schedule) {
        super.xe(schedule);
        if (schedule == null || schedule.getAction() == null || schedule.getAction() != Action.CUSTOM) {
            return;
        }
        LightState lightState = schedule.getLightState();
        this.V1 = lightState;
        lightState.setRelayState(1);
        LightState customLightState = this.V1;
        j.g(customLightState, "customLightState");
        bg(customLightState);
    }
}
