package com.tplink.iot.view.smart.actionsetup;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.lightingeffects.LightingEffectsActivity;
import com.tplink.iot.base.BaseLocationFragment;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingFutureAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.viewmodel.iotplug.factory.IoTKasaViewModelFactory;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.DeviceTaskViewModel;
import com.tplink.iot.widget.colorbulb.SmartColorBulbPresetStatusView;
import com.tplink.iot.widget.time.HourMinSecTimePickerView;
import com.tplink.iot.widget.viewgroup.SmartLightingEffectPresetStatusView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.AbstractLight;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class TaskDeviceControlFragment extends BaseLocationFragment implements Toolbar.OnMenuItemClickListener {
    private View A;
    private FanSpeedLevelView B;
    private DeviceTaskViewModel H;
    private ActionSetupViewModel I;
    private int L = 0;
    private int M;
    private e P;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BaseALIoTDevice f57148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f57149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MenuItem f57150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RadioGroup f57151g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RadioButton f57152i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioButton f57153k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RadioButton f57154o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BulbBrightnessView f57155p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SmartColorBulbPresetStatusView f57156q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SmartLightingEffectPresetStatusView f57157r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f57158s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FanSpeedLevelView f57159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private BulbBrightnessView f57160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SmartColorBulbPresetStatusView f57161x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private SmartLightingEffectPresetStatusView f57162y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private HourMinSecTimePickerView f57163z;

    public interface e {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bf() {
        this.L = R.id.item_auto;
        if (this.H.p()) {
            Vc(this.f57148d.getDeviceIdMD5());
        } else {
            Yc();
        }
    }

    private boolean De() {
        return this.H.O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fe(View view) {
        onBackPressed();
    }

    private SmartThingAction Gd() {
        Map<String, Object> map = new HashMap<>(4);
        SmartThingAction smartThingAction = new SmartThingAction(this.f57148d.getDeviceId(), map, this.I.A0());
        ThingInfo thingInfoR = this.I.R(this.f57148d.getDeviceId());
        if (thingInfoR != null) {
            smartThingAction.setNickname(thingInfoR.getNickname());
            smartThingAction.setAvatarUrl(thingInfoR.getAvatarUrl());
            smartThingAction.setSubThing(thingInfoR.isSubThing());
            smartThingAction.setCategory(thingInfoR.getCategory());
            smartThingAction.setDeviceType(thingInfoR.getDeviceType());
            smartThingAction.setModel(thingInfoR.getModel());
            smartThingAction.setHwVer(thingInfoR.getHwVer());
        } else {
            smartThingAction.setNickname(this.f57148d.getDeviceName());
            smartThingAction.setAvatarUrl(this.f57148d.getDeviceIcon());
            smartThingAction.setSubThing(this.f57148d.isSubDevice());
            smartThingAction.setCategory(this.f57148d.getCategory());
            smartThingAction.setDeviceType(this.f57148d.getDeviceType());
            smartThingAction.setModel(this.f57148d.getDeviceModel());
            smartThingAction.setHwVer(this.f57148d.getDeviceHwVer());
        }
        BaseALIoTDevice baseALIoTDevice = this.f57148d;
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoCamera()) {
            map.put("type", EnumIoTCategory.CAMERA.value());
        }
        int i11 = this.M;
        if (i11 == R.id.turn_on_rb) {
            map.put("on", Boolean.TRUE);
            smartThingAction.setStateDesired(map);
            smartThingAction.setService(null);
        } else if (i11 == R.id.turn_off_rb) {
            map.put("on", Boolean.FALSE);
            smartThingAction.setStateDesired(map);
            smartThingAction.setService(null);
        } else if (i11 == R.id.turn_reverse_rb) {
            smartThingAction.setService(new ThingServiceParams("reverseStatus", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        } else if (i11 == R.id.rb_set_lighting) {
            map.put("on", Boolean.TRUE);
            if (xe()) {
                boolean zRe = re(this.f57148d);
                if (pe()) {
                    map = this.f57157r.getDesiredStates().toMap();
                } else if (zRe) {
                    map = this.f57156q.getDesireStates().toMap();
                } else {
                    map.put(DefaultStatesBean.KEY_BRIGHTNESS, Long.valueOf(this.f57155p.getBrightness()));
                }
            }
            smartThingAction.setStateDesired(map);
            smartThingAction.setService(null);
            if (pe() && this.H.J()) {
                int pickedKasaPresetIndex = this.f57157r.getPickedKasaPresetIndex();
                com.google.gson.j jVar = new com.google.gson.j();
                jVar.q(FirebaseAnalytics.Param.INDEX, Integer.valueOf(pickedKasaPresetIndex));
                ThingServiceParams thingServiceParams = new ThingServiceParams(AbstractLight.applyPreset, jVar);
                smartThingAction.setStateDesired(null);
                smartThingAction.setService(thingServiceParams);
            }
        } else if (i11 == R.id.turn_custom_on_duration_rb) {
            map.put("on", Boolean.TRUE);
            if (xe()) {
                boolean zRe2 = re(this.f57148d);
                if (pe()) {
                    map = this.f57162y.getDesiredStates().toMap();
                } else if (zRe2) {
                    map = this.f57161x.getDesireStates().toMap();
                } else {
                    map.put(DefaultStatesBean.KEY_BRIGHTNESS, Long.valueOf(this.f57160w.getBrightness()));
                }
            } else if (De()) {
                map.put("speed_level", Long.valueOf(this.B.getLevel()));
            }
            smartThingAction.setStateDesired(map);
            smartThingAction.setService(null);
            if (pe() && this.H.J()) {
                int pickedKasaPresetIndex2 = this.f57162y.getPickedKasaPresetIndex();
                com.google.gson.j jVar2 = new com.google.gson.j();
                jVar2.q(FirebaseAnalytics.Param.INDEX, Integer.valueOf(pickedKasaPresetIndex2));
                ThingServiceParams thingServiceParams2 = new ThingServiceParams(AbstractLight.applyPreset, jVar2);
                smartThingAction.setStateDesired(null);
                smartThingAction.setService(thingServiceParams2);
            }
            SmartThingFutureAction smartThingFutureAction = new SmartThingFutureAction();
            smartThingFutureAction.setDelaySeconds(this.f57163z.getTimeInSeconds());
            HashMap map2 = new HashMap(1);
            map2.put("on", Boolean.FALSE);
            smartThingFutureAction.setStateDesired(map2);
            smartThingAction.setFutureAction(smartThingFutureAction);
        } else if (i11 == R.id.rb_increase_brightness) {
            smartThingAction.setService(new ThingServiceParams("increaseBrightness", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        } else if (i11 == R.id.rb_decrease_brightness) {
            smartThingAction.setService(new ThingServiceParams("decreaseBrightness", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        } else if (i11 == R.id.rb_increase_color_temp) {
            smartThingAction.setService(new ThingServiceParams("increaseCCT", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        } else if (i11 == R.id.rb_decrease_color_temp) {
            smartThingAction.setService(new ThingServiceParams("decreaseCCT", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        } else if (i11 == R.id.rb_random_color) {
            smartThingAction.setService(new ThingServiceParams("randomColor", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        } else if (i11 == R.id.rb_speed_level) {
            map.put("on", Boolean.TRUE);
            map.put("speed_level", Integer.valueOf(this.f57159v.getLevel()));
            smartThingAction.setStateDesired(map);
            smartThingAction.setService(null);
        } else if (i11 == R.id.rb_increase_level) {
            smartThingAction.setService(new ThingServiceParams("increaseLevel", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        } else if (i11 == R.id.rb_decrease_level) {
            smartThingAction.setService(new ThingServiceParams("decreaseLevel", new com.google.gson.j()));
            smartThingAction.setStateDesired(null);
        }
        qb0.a.q("Smart", "SmartThingAction配置：" + xc0.b.k(smartThingAction));
        return smartThingAction;
    }

    private void If() {
        this.H.t().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57386a.ff((List) obj);
            }
        });
        this.H.u().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57388a.jf((List) obj);
            }
        });
        this.H.z().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57391a.nf((List) obj);
            }
        });
        this.H.y().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57394a.qf((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke(View view) {
        de();
    }

    private void Ld() {
        if (!this.H.K()) {
            Lf(true);
            return;
        }
        int i11 = this.M;
        if (!(i11 == R.id.rb_set_lighting || i11 == R.id.turn_custom_on_duration_rb)) {
            Lf(true);
        } else {
            List<LightState> value = this.H.y().getValue();
            Lf(!(value == null || value.isEmpty()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(View view) {
        de();
    }

    private void Lf(boolean z11) {
        MenuItem menuItem = this.f57150f;
        if (menuItem != null) {
            menuItem.setEnabled(z11);
        }
    }

    private void Od(int i11, boolean z11) {
        if (z11) {
            this.f57151g.check(i11);
        }
    }

    private void Pf(@Nullable List<LightState> list) {
        int i11 = this.M;
        int i12 = i11 == R.id.rb_set_lighting ? 0 : 8;
        int i13 = i11 != R.id.turn_custom_on_duration_rb ? 8 : 0;
        if (list == null || list.isEmpty()) {
            this.f57158s.setVisibility(i12);
            this.A.setVisibility(i13);
        } else {
            if (list.size() >= 5) {
                je();
                return;
            }
            this.f57158s.setVisibility(i12);
            this.A.setVisibility(i13);
            this.f57158s.findViewById(R.id.tv_hint).setVisibility(8);
            this.A.findViewById(R.id.tv_hint).setVisibility(8);
        }
    }

    private boolean Sd() {
        SmartTrigger triggerSetting = this.I.Z().getTriggerSetting();
        if (triggerSetting != null && triggerSetting.getThings() != null) {
            for (SmartThingTrigger smartThingTrigger : triggerSetting.getThings()) {
                if (smartThingTrigger.getEvent() != null && "smartSingleClick".equals(smartThingTrigger.getEvent().getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    private void Sf(int i11) {
        if (i11 == R.id.rb_set_lighting) {
            if (this.f57153k.getVisibility() == 8) {
                this.f57149e.findViewById(R.id.divider_on).setVisibility(0);
                this.f57153k.setVisibility(0);
                return;
            }
            return;
        }
        if (i11 == R.id.turn_custom_on_duration_rb) {
            if (this.f57154o.getVisibility() == 8) {
                this.f57149e.findViewById(R.id.divider_on).setVisibility(0);
                this.f57154o.setVisibility(0);
                return;
            }
            return;
        }
        if (i11 == R.id.rb_speed_level && this.f57152i.getVisibility() == 8) {
            this.f57149e.findViewById(R.id.divider_on).setVisibility(0);
            this.f57152i.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(RadioGroup radioGroup, int i11) {
        if (radioGroup.getId() == R.id.rg_turn_radio) {
            this.M = i11;
            Sf(i11);
            Wd(this.f57148d);
            Ld();
        }
    }

    private void Wd(BaseALIoTDevice baseALIoTDevice) {
        fe();
        int i11 = this.M;
        int i12 = i11 == R.id.rb_set_lighting ? 0 : 8;
        int i13 = i11 == R.id.turn_custom_on_duration_rb ? 0 : 8;
        int i14 = i11 != R.id.rb_speed_level ? 8 : 0;
        if (ve(this.f57148d)) {
            this.f57159v.setVisibility(i14);
            this.B.setVisibility(i13);
        }
        if (xe()) {
            boolean zRe = re(baseALIoTDevice);
            if (pe()) {
                this.f57157r.setVisibility(i12);
                this.f57162y.setVisibility(i13);
                if (me()) {
                    Pf(this.H.y().getValue());
                } else {
                    je();
                }
            } else if (zRe) {
                this.f57156q.setVisibility(i12);
                this.f57161x.setVisibility(i13);
                je();
            } else {
                this.f57155p.setVisibility(i12);
                this.f57160w.setVisibility(i13);
                je();
            }
        }
        this.f57163z.setVisibility(i13);
        if (this.f57153k.getVisibility() == 0 || this.f57152i.getVisibility() == 0) {
            this.f57154o.setBackgroundResource(i13 == 0 ? R.drawable.bg_radio_button_no_divider : R.drawable.bg_radio_button_divider_bottom_corner_no_divider);
        } else {
            this.f57154o.setBackgroundResource(i13 == 0 ? R.drawable.bg_radio_button_divider_top_corner_no_divider : R.drawable.bg_radio_button_divider_top_bottom_corner_no_divider);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(View view) {
        this.f57151g.check(R.id.turn_reverse_rb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(View view) {
        this.f57151g.check(R.id.turn_on_rb);
    }

    private void ce() {
        boolean zXe = xe();
        ViewKt.setVisible(this.f57149e.findViewById(R.id.turn_on_rb), this.H.N());
        boolean z11 = true;
        ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_turn_on), this.H.N() && zXe);
        ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_line_turn_on), this.H.N() && !zXe);
        ViewKt.setVisible(this.f57149e.findViewById(R.id.turn_off_rb), this.H.N());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.turn_custom_on_duration_rb), this.H.N());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_on), this.H.N());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_speed_level), this.H.O());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_set_lighting), this.H.N() && zXe);
        ViewKt.setVisible(this.f57149e.findViewById(R.id.turn_reverse_rb), this.H.W());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_turn_reverse), this.H.W());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_increase_brightness), this.H.S());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_decrease_brightness), this.H.P());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_brightness), this.H.S() || this.H.P());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_increase_color_temp), this.H.T());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_decrease_color_temp), this.H.Q());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_color_temp), this.H.T() || this.H.Q());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_random_color), this.H.V());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_random_color), this.H.V());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_increase_level), this.H.U());
        ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_decrease_level), this.H.R() && !Sd());
        View viewFindViewById = this.f57149e.findViewById(R.id.divider_level);
        if (!this.H.U() && !this.H.R()) {
            z11 = false;
        }
        ViewKt.setVisible(viewFindViewById, z11);
        if (this.H.K() && !this.H.G()) {
            this.f57149e.findViewById(R.id.rb_set_lighting).setVisibility(8);
            this.f57149e.findViewById(R.id.turn_custom_on_duration_rb).setVisibility(8);
            this.f57149e.findViewById(R.id.divider_on).setVisibility(8);
        }
        for (int i11 = 0; i11 < this.f57151g.getChildCount(); i11++) {
            View childAt = this.f57151g.getChildAt(i11);
            if ((childAt instanceof RadioButton) && childAt.getVisibility() == 0) {
                this.f57151g.check(childAt.getId());
                return;
            }
        }
    }

    private void de() {
        DeviceContext deviceContextW = this.H.w();
        if (deviceContextW != null) {
            startActivityForResult(LightingEffectsActivity.INSTANCE.a(requireActivity(), deviceContextW, false), 27);
        }
    }

    private void fe() {
        this.f57155p.setVisibility(8);
        this.f57156q.setVisibility(8);
        this.f57157r.setVisibility(8);
        this.f57158s.setVisibility(8);
        this.f57159v.setVisibility(8);
        this.f57160w.setVisibility(8);
        this.f57161x.setVisibility(8);
        this.f57162y.setVisibility(8);
        this.A.setVisibility(8);
        this.B.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff(List list) {
        this.f57155p.setPresets(list);
        this.f57160w.setPresets(list);
    }

    @SuppressLint({"SetTextI18n"})
    private void initView() {
        Toolbar toolbar = (Toolbar) this.f57149e.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menu_done);
        this.f57150f = toolbar.getMenu().findItem(R.id.action_done);
        toolbar.setOnMenuItemClickListener(this);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57397a.Fe(view);
            }
        });
        ((TextView) this.f57149e.findViewById(R.id.toolbar_title)).setText(com.tplink.iot.Utils.iot.q.f(getContext(), this.f57148d));
        this.f57155p = (BulbBrightnessView) this.f57149e.findViewById(R.id.set_lighting_bulb_brightness_view);
        SmartColorBulbPresetStatusView smartColorBulbPresetStatusView = (SmartColorBulbPresetStatusView) this.f57149e.findViewById(R.id.set_lighting_color_bulb_preset_view);
        this.f57156q = smartColorBulbPresetStatusView;
        smartColorBulbPresetStatusView.setFragmentManager(getChildFragmentManager());
        this.f57156q.setDeviceIdMD5(this.f57148d.getDeviceIdMD5());
        this.f57156q.setAutoViewVisible(this.H.L());
        this.f57156q.i(this.H.s());
        this.f57156q.setCanEditAuto(this.H.p());
        this.f57156q.setSupportAutoModes(this.H.B());
        this.f57156q.setColorTempRange(this.H.v());
        this.f57156q.setDesiredStates(null);
        this.f57156q.setOnPresetStatusListener(new a());
        SmartLightingEffectPresetStatusView smartLightingEffectPresetStatusView = (SmartLightingEffectPresetStatusView) this.f57149e.findViewById(R.id.set_lighting_effect_preset_view);
        this.f57157r = smartLightingEffectPresetStatusView;
        smartLightingEffectPresetStatusView.setSetLightingTextViewVisible(false);
        this.f57157r.setFragmentManager(getChildFragmentManager());
        this.f57157r.setDesiredStates(null);
        this.f57157r.setDeviceIdMD5(this.f57148d.getDeviceIdMD5());
        this.f57157r.setAutoLightViewVisible(this.H.L());
        this.f57157r.setAutoLightMode(this.H.s());
        this.f57157r.setCanEditStatus(this.H.q());
        this.f57157r.setOnPresetStatusChangedListener(new b());
        View viewFindViewById = this.f57149e.findViewById(R.id.layout_set_lighting_kasa_preset_empty);
        this.f57158s = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f57158s.findViewById(R.id.btn_add).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57400a.Ke(view);
            }
        });
        this.f57160w = (BulbBrightnessView) this.f57149e.findViewById(R.id.on_duration_bulb_brightness_view);
        SmartColorBulbPresetStatusView smartColorBulbPresetStatusView2 = (SmartColorBulbPresetStatusView) this.f57149e.findViewById(R.id.on_duration_color_bulb_preset_view);
        this.f57161x = smartColorBulbPresetStatusView2;
        smartColorBulbPresetStatusView2.setFragmentManager(getChildFragmentManager());
        this.f57161x.setDeviceIdMD5(this.f57148d.getDeviceIdMD5());
        this.f57161x.setAutoViewVisible(this.H.L());
        this.f57161x.i(this.H.s());
        this.f57161x.setCanEditAuto(this.H.p());
        this.f57161x.setSupportAutoModes(this.H.B());
        this.f57161x.setColorTempRange(this.H.v());
        this.f57161x.setDesiredStates(null);
        this.f57161x.setOnPresetStatusListener(new c());
        SmartLightingEffectPresetStatusView smartLightingEffectPresetStatusView2 = (SmartLightingEffectPresetStatusView) this.f57149e.findViewById(R.id.on_duration_effect_preset_view);
        this.f57162y = smartLightingEffectPresetStatusView2;
        smartLightingEffectPresetStatusView2.setSetLightingTextViewVisible(false);
        this.f57162y.setFragmentManager(getChildFragmentManager());
        this.f57162y.setDesiredStates(null);
        this.f57162y.setDeviceIdMD5(this.f57148d.getDeviceIdMD5());
        this.f57162y.setAutoLightViewVisible(this.H.L());
        this.f57162y.setAutoLightMode(this.H.s());
        this.f57162y.setCanEditStatus(this.H.q());
        this.f57162y.setOnPresetStatusChangedListener(new d());
        View viewFindViewById2 = this.f57149e.findViewById(R.id.layout_on_duration_kasa_preset_empty);
        this.A = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.A.findViewById(R.id.btn_add).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57403a.Le(view);
            }
        });
        this.f57151g = (RadioGroup) this.f57149e.findViewById(R.id.rg_turn_radio);
        HourMinSecTimePickerView hourMinSecTimePickerView = (HourMinSecTimePickerView) this.f57149e.findViewById(R.id.hour_min_sec_time_picker);
        this.f57163z = hourMinSecTimePickerView;
        hourMinSecTimePickerView.setMinTimeInSeconds(1);
        this.f57163z.setMaxHours(3);
        this.f57163z.setTimeInSeconds(1);
        this.f57159v = (FanSpeedLevelView) this.f57149e.findViewById(R.id.fan_speed_level_view);
        this.B = (FanSpeedLevelView) this.f57149e.findViewById(R.id.on_duration_fan_speed_level_view);
        this.f57152i = (RadioButton) this.f57149e.findViewById(R.id.rb_speed_level);
        this.f57153k = (RadioButton) this.f57149e.findViewById(R.id.rb_set_lighting);
        this.f57154o = (RadioButton) this.f57149e.findViewById(R.id.turn_custom_on_duration_rb);
        ce();
        Wd(this.f57148d);
        this.f57151g.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.view.smart.actionsetup.q1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                this.f57406a.Ve(radioGroup, i11);
            }
        });
        this.f57149e.findViewById(R.id.divider_turn_reverse).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57409a.Ye(view);
            }
        });
        this.f57149e.findViewById(R.id.divider_turn_on).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57412a.Ze(view);
            }
        });
        this.M = this.f57151g.getCheckedRadioButtonId();
        ((RadioButton) this.f57149e.findViewById(R.id.rb_increase_brightness)).setText(getString(R.string.smart_action_increase_brightness) + "5%");
        ((RadioButton) this.f57149e.findViewById(R.id.rb_decrease_brightness)).setText(getString(R.string.smart_action_decrease_brightness) + "5%");
        ((RadioButton) this.f57149e.findViewById(R.id.rb_increase_color_temp)).setText(R.string.smart_action_increase_color_temp);
        ((RadioButton) this.f57149e.findViewById(R.id.rb_decrease_color_temp)).setText(R.string.smart_action_decrease_color_temp);
        if (tf()) {
            ViewKt.setVisible(this.f57149e.findViewById(R.id.turn_on_rb), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_turn_on), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.turn_off_rb), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_on), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_speed_level), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_set_lighting), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.ll_set_lighting), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.turn_custom_on_duration_rb), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.hour_min_sec_time_picker), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.ll_on_duration), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_brightness), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_increase_brightness), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_decrease_brightness), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_color_temp), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_increase_color_temp), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_decrease_color_temp), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_random_color), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_random_color), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.divider_level), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_increase_level), false);
            ViewKt.setVisible(this.f57149e.findViewById(R.id.rb_decrease_level), false);
            this.f57151g.check(R.id.turn_reverse_rb);
        }
    }

    private void je() {
        this.f57158s.setVisibility(8);
        this.A.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jf(List list) {
        this.f57156q.setPresetList(list);
        this.f57161x.setPresetList(list);
    }

    private void le() {
        List<SmartThingAction> things;
        SmartInfo smartInfoZ = this.I.Z();
        if (smartInfoZ == null || smartInfoZ.getActionSetting() == null || (things = smartInfoZ.getActionSetting().getThings()) == null || things.isEmpty()) {
            return;
        }
        String deviceId = this.f57148d.getDeviceId();
        for (SmartThingAction smartThingAction : things) {
            if (deviceId.equals(smartThingAction.getThingName())) {
                wf(smartThingAction);
                return;
            }
        }
    }

    private boolean me() {
        return this.f57148d instanceof ALKasaDevice;
    }

    private boolean ne(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALKasaDevice) {
            return com.tplink.libkasanetwork.bean.a.d((ALKasaDevice) baseALIoTDevice);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(List list) {
        this.f57157r.u(list);
        this.f57162y.u(list);
    }

    private boolean pe() {
        BaseALIoTDevice baseALIoTDevice = this.f57148d;
        return baseALIoTDevice instanceof ALKasaDevice ? x10.a.g(((ALKasaDevice) baseALIoTDevice).getDeviceContext().getModel()) : baseALIoTDevice != null && baseALIoTDevice.isTapoLightStrip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qf(List list) {
        this.f57157r.setKasaLightStripPresets(list);
        this.f57162y.setKasaLightStripPresets(list);
        Pf(list);
        Ld();
    }

    private boolean re(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALIoTDevice) {
            return ((ALIoTDevice) baseALIoTDevice).isSupportColorAndColorTemp();
        }
        if (baseALIoTDevice instanceof ALKasaDevice) {
            return this.H.I(baseALIoTDevice);
        }
        return false;
    }

    private boolean tf() {
        return Sd() && (this.f57148d.isKasaBulb() || this.f57148d.isTapoBulb() || this.f57148d.isTapoProtocolSwitch() || qz.a.f(this.f57148d));
    }

    private boolean ve(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALIoTDevice) {
            return ((ALIoTDevice) baseALIoTDevice).isSupportComponent(EnumIoTComponent.FAN_CONTROL);
        }
        return false;
    }

    private void wf(@NonNull SmartThingAction smartThingAction) {
        int iC;
        Map<String, Object> stateDesired = smartThingAction.getStateDesired();
        ThingServiceParams service = smartThingAction.getService();
        int i11 = R.id.rb_set_lighting;
        boolean z11 = false;
        int i12 = R.id.turn_custom_on_duration_rb;
        if (stateDesired != null) {
            DesiredStatesBean desiredStatesBean = (DesiredStatesBean) xc0.b.c(xc0.b.j(stateDesired), DesiredStatesBean.class);
            if (desiredStatesBean != null) {
                boolean zIsOn = desiredStatesBean.isOn();
                SmartThingFutureAction futureAction = smartThingAction.getFutureAction();
                boolean z12 = zIsOn && futureAction != null && futureAction.getDelaySeconds() > 0;
                if (z12) {
                    this.f57163z.setTimeInSeconds(futureAction.getDelaySeconds());
                }
                boolean zXe = xe();
                int i13 = R.id.turn_off_rb;
                if (zXe) {
                    if (zIsOn) {
                        i13 = z12 ? R.id.turn_custom_on_duration_rb : R.id.turn_on_rb;
                        if (stateDesired.containsKey("on") && stateDesired.size() > 1) {
                            boolean zRe = re(this.f57148d);
                            if (pe()) {
                                if (z12) {
                                    this.f57162y.setDesiredStates(desiredStatesBean);
                                } else {
                                    this.f57157r.setDesiredStates(desiredStatesBean);
                                }
                            } else if (zRe) {
                                if (z12) {
                                    this.f57161x.setDesiredStates(desiredStatesBean);
                                } else {
                                    this.f57156q.setDesiredStates(desiredStatesBean);
                                }
                            } else if (z12) {
                                this.f57160w.f(desiredStatesBean.getBrightness());
                            } else {
                                this.f57155p.f(desiredStatesBean.getBrightness());
                            }
                            if (z12) {
                                i11 = R.id.turn_custom_on_duration_rb;
                            }
                            i13 = i11;
                        }
                    }
                } else if (!De()) {
                    if (this.f57148d.isTapoProtocolPlug() || this.f57148d.isTapoProtocolSwitch() || ne(this.f57148d)) {
                        if (!z12) {
                            i12 = zIsOn ? R.id.turn_on_rb : R.id.turn_off_rb;
                        }
                        i13 = i12;
                    }
                    i13 = R.id.turn_on_rb;
                } else if (zIsOn) {
                    if ((stateDesired.get("speed_level") instanceof Number) && stateDesired.size() > 1) {
                        Integer numF = com.tplink.iot.view.smart.utils.e.f(stateDesired, "speed_level");
                        if (numF == null) {
                            numF = 0;
                        }
                        if (z12) {
                            this.B.setLevel(numF.intValue());
                        } else {
                            this.f57159v.setLevel(numF.intValue());
                        }
                        if (!z12) {
                            i12 = R.id.rb_speed_level;
                        }
                        i13 = i12;
                    }
                    i13 = R.id.turn_on_rb;
                }
                this.f57151g.check(i13);
                return;
            }
            return;
        }
        if (service != null) {
            String serviceId = service.getServiceId();
            serviceId.hashCode();
            iC = -1;
            switch (serviceId) {
                case "applyPreset":
                    SmartThingFutureAction futureAction2 = smartThingAction.getFutureAction();
                    if (futureAction2 != null && futureAction2.getDelaySeconds() > 0) {
                        z11 = true;
                    }
                    if (service.getInputParams() != null) {
                        try {
                            iC = service.getInputParams().f().s(FirebaseAnalytics.Param.INDEX).c();
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        break;
                    }
                    if (z11) {
                        this.f57151g.check(R.id.turn_custom_on_duration_rb);
                        this.f57162y.setKasaPickedPresetActualIndex(iC);
                        this.f57163z.setTimeInSeconds(futureAction2.getDelaySeconds());
                        break;
                    } else {
                        this.f57151g.check(R.id.rb_set_lighting);
                        this.f57157r.setKasaPickedPresetActualIndex(iC);
                        break;
                    }
                    break;
                case "decreaseCCT":
                    Od(R.id.rb_decrease_color_temp, this.H.Q());
                    break;
                case "increaseLevel":
                    Od(R.id.rb_increase_level, this.H.U());
                    break;
                case "increaseBrightness":
                    Od(R.id.rb_increase_brightness, this.H.S());
                    break;
                case "randomColor":
                    Od(R.id.rb_random_color, this.H.V());
                    break;
                case "decreaseLevel":
                    Od(R.id.rb_decrease_level, this.H.R());
                    break;
                case "decreaseBrightness":
                    Od(R.id.rb_decrease_brightness, this.H.P());
                    break;
                case "increaseCCT":
                    Od(R.id.rb_increase_color_temp, this.H.T());
                    break;
                case "reverseStatus":
                    Od(R.id.turn_reverse_rb, this.H.W());
                    break;
            }
        }
    }

    private boolean xe() {
        return this.H.M();
    }

    public void Ff(e eVar) {
        this.P = eVar;
    }

    @Override // com.tplink.iot.base.BaseLocationFragment
    public void Yc() {
        if (this.L == R.id.item_auto) {
            int i11 = this.M;
            if (i11 == R.id.rb_set_lighting) {
                this.f57156q.f();
                this.f57157r.k();
            } else if (i11 == R.id.turn_custom_on_duration_rb) {
                this.f57161x.f();
                this.f57162y.k();
            }
        }
    }

    @Override // com.tplink.iot.base.BaseLocationFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 27 && i12 == -1) {
            this.H.A();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (getFragmentManager() == null) {
            return true;
        }
        getFragmentManager().popBackStackImmediate();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f57149e = layoutInflater.inflate(R.layout.fragment_smart_device_control_card_ui, viewGroup, false);
        if (getActivity() == null) {
            Lc();
        }
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        com.tplink.iot.view.quicksetup.base.j.P(smartActionDetailActivity, this.f57149e.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        ActionSetupViewModel actionSetupViewModel = (ActionSetupViewModel) ViewModelProviders.of(smartActionDetailActivity).get(ActionSetupViewModel.class);
        this.I = actionSetupViewModel;
        BaseALIoTDevice baseALIoTDevice = actionSetupViewModel.getBaseALIoTDevice();
        if (baseALIoTDevice == null) {
            Lc();
            return this.f57149e;
        }
        this.f57148d = baseALIoTDevice;
        if (baseALIoTDevice instanceof ALKasaDevice) {
            this.H = (DeviceTaskViewModel) new ViewModelProvider(this, new IoTKasaViewModelFactory(this, this.f57148d.getDeviceIdMD5())).get(DeviceTaskViewModel.class);
        } else {
            this.H = (DeviceTaskViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.f57148d.getDeviceIdMD5())).get(DeviceTaskViewModel.class);
        }
        initView();
        If();
        if (xe()) {
            this.H.A();
        }
        le();
        return this.f57149e;
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_done && this.P != null) {
            SmartThingAction smartThingActionGd = Gd();
            SmartInfo smartInfoZ = this.I.Z();
            SmartAction actionSetting = smartInfoZ.getActionSetting();
            if (actionSetting == null) {
                actionSetting = new SmartAction();
            }
            List<SmartThingAction> things = actionSetting.getThings();
            if (things == null) {
                things = new ArrayList<>();
            }
            String deviceId = this.f57148d.getDeviceId();
            boolean z11 = true;
            for (SmartThingAction smartThingAction : things) {
                if (deviceId.equals(smartThingAction.getThingName())) {
                    smartThingAction.setStateDesired(smartThingActionGd.getStateDesired());
                    smartThingAction.setService(smartThingActionGd.getService());
                    smartThingAction.setDelaySeconds(smartThingActionGd.getDelaySeconds());
                    smartThingAction.setFutureAction(smartThingActionGd.getFutureAction());
                    z11 = false;
                }
            }
            if (z11) {
                things.add(0, smartThingActionGd);
            }
            actionSetting.setThings(things);
            if (actionSetting.getSmarts() != null && actionSetting.getSmarts().isEmpty()) {
                actionSetting.setSmarts(null);
            }
            if (actionSetting.getGroups() != null && actionSetting.getGroups().isEmpty()) {
                actionSetting.setGroups(null);
            }
            smartInfoZ.setActionSetting(actionSetting);
            this.I.N1(smartInfoZ);
            this.P.a();
        }
        return true;
    }

    class a implements SmartColorBulbPresetStatusView.a {
        a() {
        }

        @Override // com.tplink.iot.widget.colorbulb.SmartColorBulbPresetStatusView.a
        public void W() {
            TaskDeviceControlFragment.this.Bf();
        }

        @Override // com.tplink.iot.widget.colorbulb.SmartColorBulbPresetStatusView.a
        public void Y1() {
        }
    }

    class b implements SmartLightingEffectPresetStatusView.b {
        b() {
        }

        @Override // com.tplink.iot.widget.viewgroup.SmartLightingEffectPresetStatusView.b
        public void P() {
            TaskDeviceControlFragment.this.Bf();
        }

        @Override // com.tplink.iot.widget.viewgroup.SmartLightingEffectPresetStatusView.b
        public void a() {
        }
    }

    class c implements SmartColorBulbPresetStatusView.a {
        c() {
        }

        @Override // com.tplink.iot.widget.colorbulb.SmartColorBulbPresetStatusView.a
        public void W() {
            TaskDeviceControlFragment.this.Bf();
        }

        @Override // com.tplink.iot.widget.colorbulb.SmartColorBulbPresetStatusView.a
        public void Y1() {
        }
    }

    class d implements SmartLightingEffectPresetStatusView.b {
        d() {
        }

        @Override // com.tplink.iot.widget.viewgroup.SmartLightingEffectPresetStatusView.b
        public void P() {
            TaskDeviceControlFragment.this.Bf();
        }

        @Override // com.tplink.iot.widget.viewgroup.SmartLightingEffectPresetStatusView.b
        public void a() {
        }
    }
}
