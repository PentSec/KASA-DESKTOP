package com.tplink.hellotp.features.device.detail.dimmer;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.countdown.DeviceCountDownActivity;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectionActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlAndSensorStateInteractorImpl;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState;
import com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.smarthome.AntiTheftActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import mc.a;
import mc.b;
import mc.c;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SmartDimmerDetailFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u00012\u00020\u00042\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\u001a\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\u0012\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010\u001c\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/SmartDimmerDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/light/common/AbstractLightCommonDetailFragment;", "Lmc/b;", "Lmc/a;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Xf", "ag", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartModeState;", "smartModeState", "bg", "", "le", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onResume", "X", "v", "onClick", "Lmc/c;", "Wf", "z1", "p0", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartModeState;", "mSmartModeState", "<init>", "()V", "i1", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartDimmerDetailFragment extends AbstractLightCommonDetailFragment<b, a<b>> implements b {

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Map<Integer, View> f13547b1 = new LinkedHashMap();

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private SmartModeState mSmartModeState;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.SmartDimmerDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartDimmerDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/SmartDimmerDetailFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/detail/dimmer/SmartDimmerDetailFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SmartDimmerDetailFragment a(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            SmartDimmerDetailFragment smartDimmerDetailFragment = new SmartDimmerDetailFragment();
            smartDimmerDetailFragment.setArguments(bundle);
            return smartDimmerDetailFragment;
        }

        private Companion() {
        }
    }

    private final boolean Xf(DeviceContext deviceContext) {
        if (deviceContext != null) {
            return j.c(DeviceRegistry.SmartPlug.KS220M, deviceContext.getModel()) || j.c(DeviceRegistry.SmartPlug.ES20M, deviceContext.getModel());
        }
        return false;
    }

    private final void ag() {
        if (td0.b.a0(this.f12739i)) {
            ((a) getPresenter()).M(this.f12739i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void bg(com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L11
            com.tplinkra.iot.devices.smartplug.impl.model.SmartMode r1 = r5.getSmartMode()
            if (r1 == 0) goto L11
            int r1 = r1.isEnable()
            r2 = 1
            if (r1 != r2) goto L11
            goto L12
        L11:
            r2 = r0
        L12:
            if (r2 == 0) goto L49
            android.content.Context r1 = r4.getContext()
            ie.b r1 = ie.b.c(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "TAG_SMART_MODE_SENSOR_NEED_DETAIL_INDICATOR"
            r2.append(r3)
            com.tplinkra.iot.devices.DeviceContext r3 = r4.f12739i
            java.lang.String r3 = r3.getDeviceId()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            boolean r1 = r1.a(r2)
            if (r1 != 0) goto L49
            int r5 = oc.a.u(r5)
            if (r5 == 0) goto L49
            int r5 = u7.i.sensor_state_indicator
            android.view.View r5 = r4._$_findCachedViewById(r5)
            r5.setVisibility(r0)
            goto L54
        L49:
            int r5 = u7.i.sensor_state_indicator
            android.view.View r5 = r4._$_findCachedViewById(r5)
            r0 = 8
            r5.setVisibility(r0)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.dimmer.SmartDimmerDetailFragment.bg(com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState):void");
    }

    private final void initView() {
        if (!Xf(this.f12739i)) {
            ((ImageView) _$_findCachedViewById(i.iv_smart_or_preset)).setImageResource(h.ic_light_presets);
            ((TextViewPlus) _$_findCachedViewById(i.text_smart_or_preset)).setText(getString(p.device_settings_light_presets));
            ((LinearLayout) _$_findCachedViewById(i.button_smart_or_preset)).setContentDescription(getString(p.talkback_set_preset_brightness));
        } else {
            ((ImageView) _$_findCachedViewById(i.iv_smart_or_preset)).setImageResource(h.ic_light_smart);
            TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(i.text_smart_or_preset);
            int i11 = p.smart_control;
            textViewPlus.setText(getString(i11));
            ((LinearLayout) _$_findCachedViewById(i.button_smart_or_preset)).setContentDescription(getString(i11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c i1() {
        com.tplink.hellotp.domain.device.light.b bVar = (com.tplink.hellotp.domain.device.light.b) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.b.class);
        com.tplink.hellotp.domain.device.light.a aVar = (com.tplink.hellotp.domain.device.light.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.a.class);
        com.tplink.hellotp.domain.device.common.c cVar = (com.tplink.hellotp.domain.device.common.c) this.f21517a.h().get(com.tplink.hellotp.domain.device.common.c.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new c(zd0.a.s(getContext()), this.f21517a.c(), bVar, aVar, cVar, new SmartControlAndSensorStateInteractorImpl(aVarS));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, on.b
    public void X() {
        super.X();
        bg(this.mSmartModeState);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment
    public void _$_clearFindViewByIdCache() {
        this.f13547b1.clear();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f13547b1;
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

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment
    protected int le() {
        return u7.j.fragment_smart_dimmer_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.button_timer;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            DeviceCountDownActivity.rh(getActivity(), this.f12739i.getDeviceId());
            return;
        }
        int i12 = i.button_away;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            AntiTheftActivity.ki(getActivity(), this.f12739i.getDeviceId());
            return;
        }
        int i13 = i.button_smart_or_preset;
        if (numValueOf == null || numValueOf.intValue() != i13) {
            super.onClick(view);
            return;
        }
        if (!Xf(this.f12739i)) {
            PresetSelectionActivity.ph(getActivity(), this.f12739i);
            return;
        }
        SmartControlActivity.Companion aVar = SmartControlActivity.INSTANCE;
        FragmentActivity activity = getActivity();
        j.f(activity, "null cannot be cast to non-null type android.app.Activity");
        DeviceContext deviceContext = this.f12739i;
        j.g(deviceContext, "deviceContext");
        aVar.a(activity, deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ag();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        view.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(i.button_timer);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
        if (linearLayout != null) {
            linearLayout.setContentDescription(getString(p.talkback_set_timer));
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(i.button_away);
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(this);
        }
        if (linearLayout2 != null) {
            linearLayout2.setContentDescription(getString(p.talkback_set_away));
        }
        ((LinearLayout) _$_findCachedViewById(i.button_smart_or_preset)).setOnClickListener(this);
        initView();
    }

    @Override // mc.b
    public void z1(SmartModeState smartModeState) {
        if (smartModeState != null) {
            this.mSmartModeState = smartModeState;
        }
        bg(smartModeState);
    }
}
