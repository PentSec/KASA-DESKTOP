package com.tplink.hellotp.features.device.detail.dimmer.preset;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorItemViewModel;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorView;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.features.device.detail.light.preset_old.LightPresetSelectionFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import en.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDimmerPresetSelectionFragment extends AbstractMvpFragment<com.tplink.hellotp.features.device.detail.dimmer.preset.b, com.tplink.hellotp.features.device.detail.dimmer.preset.a> implements com.tplink.hellotp.features.device.detail.dimmer.preset.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f13549p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f13550q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PresetSelectorView f13551i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f13552k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a.d f13553o = new b();

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            SmartDimmerPresetSelectionFragment.this.f13551i.getViewTreeObserver().removeOnPreDrawListener(this);
            SmartDimmerPresetSelectionFragment.this.f13551i.f(SmartDimmerPresetSelectionFragment.this.f13553o);
            SmartDimmerPresetSelectionFragment smartDimmerPresetSelectionFragment = SmartDimmerPresetSelectionFragment.this;
            smartDimmerPresetSelectionFragment.ne(smartDimmerPresetSelectionFragment.Sd());
            return true;
        }
    }

    class b implements a.d {
        b() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            if (view.getId() == i.edit_selector) {
                SmartDimmerPresetSelectionFragment.this.de(i11);
                return;
            }
            try {
                SmartDimmerPresetSelectionFragment.this.fe(SmartDimmerPresetSelectionFragment.this.f13551i.getItems().get(i11).d());
            } catch (IndexOutOfBoundsException e11) {
                r.b(SmartDimmerPresetSelectionFragment.f13549p, Log.getStackTraceString(e11));
            }
        }
    }

    static {
        String simpleName = LightPresetSelectionFragment.class.getSimpleName();
        f13549p = simpleName;
        f13550q = simpleName + "_EXTRA_KEY_DEVICE_ID";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<PresetSelectorItemViewModel> Sd() {
        ArrayList arrayList = new ArrayList();
        List<LightState> listMe = me((SmartDimmerDeviceState) td0.b.e(this.f13552k, SmartDimmerDeviceState.class));
        if (this.f13552k != null && !je()) {
            LightState lightState = new LightState();
            lightState.setBrightness(0);
            lightState.setTransitionPeriod(1);
            lightState.setMode(LightMode.GENTLE_ON_OFF);
            PresetSelectorItemViewModel.a aVarC = new PresetSelectorItemViewModel.a().d(getResources().getString(p.button_gentle_off)).c(null);
            Boolean bool = Boolean.FALSE;
            arrayList.add(aVarC.e(bool).h("").g(bool).i(PresetSelectorItemViewModel.Type.GENTLE_OFF).b(Integer.valueOf(h.selector_preset_button_white)).f(lightState).a());
        }
        if (!listMe.isEmpty()) {
            for (int i11 = 0; i11 < 4; i11++) {
                try {
                    LightState lightState2 = listMe.get(i11);
                    lightState2.setTransitionPeriod(1);
                    lightState2.setRelayState(1);
                    arrayList.add(new PresetSelectorItemViewModel.a().d("").c(Integer.valueOf(ae.a.g(this.f13552k, lightState2))).e(Boolean.TRUE).h(Utils.J(lightState2.getBrightness(), 0) + "%").g(Boolean.FALSE).i(PresetSelectorItemViewModel.Type.PRESET).f(lightState2).b(Integer.valueOf(h.light_preset_pill_button_bgd)).a());
                } catch (ClassCastException | IndexOutOfBoundsException e11) {
                    r.b(f13549p, Log.getStackTraceString(e11));
                }
            }
        }
        return arrayList;
    }

    private void ce() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f13550q;
            if (arguments.containsKey(str)) {
                this.f13552k = this.f21517a.c().z(arguments.getString(str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de(int i11) {
        List<PresetSelectorItemViewModel> items = this.f13551i.getItems();
        if (items.isEmpty()) {
            return;
        }
        try {
            LightPickerActivity.Dh(getActivity(), this.f13552k.getDeviceId(), items.get(i11).d(), true);
        } catch (IndexOutOfBoundsException e11) {
            r.b(f13549p, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe(LightState lightState) {
        if (lightState == null || getPresenter() == null) {
            return;
        }
        getPresenter().Y2(this.f13552k, lightState);
    }

    private boolean je() {
        DeviceContext deviceContext = this.f13552k;
        return deviceContext != null && (DeviceRegistry.SmartPlug.KP405.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KS220M.equals(this.f13552k.getModel()) || DeviceRegistry.SmartPlug.ES20M.equals(this.f13552k.getModel()));
    }

    public static Fragment le(DeviceContext deviceContext) {
        SmartDimmerPresetSelectionFragment smartDimmerPresetSelectionFragment = new SmartDimmerPresetSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f13550q, deviceContext.getDeviceId());
        smartDimmerPresetSelectionFragment.setArguments(bundle);
        return smartDimmerPresetSelectionFragment;
    }

    @NonNull
    private List<LightState> me(SmartDimmerDeviceState smartDimmerDeviceState) {
        if (smartDimmerDeviceState == null) {
            return Collections.emptyList();
        }
        List<LightState> preferredStates = smartDimmerDeviceState.getPreferredStates();
        return preferredStates == null ? new ArrayList() : preferredStates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne(List<PresetSelectorItemViewModel> list) {
        this.f13551i.h(list);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.dimmer.preset.a i1() {
        return new c(zd0.a.s(getContext()), this.f21517a.c());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == LightPickerActivity.A && intent != null) {
            ne(Sd());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        pn.b.u().n(this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ce();
        return layoutInflater.inflate(j.fragment_smart_dimmer_preset, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pn.b.u().s(this);
    }

    public void onEventMainThread(pn.c cVar) {
        onActivityResult(cVar.b(), cVar.c(), cVar.a());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        PresetSelectorView presetSelectorView = (PresetSelectorView) view.findViewById(i.preset_selector_view);
        this.f13551i = presetSelectorView;
        presetSelectorView.getViewTreeObserver().addOnPreDrawListener(new a());
        ne(Sd());
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.preset.b
    public void u() {
        getActivity().finish();
    }
}
