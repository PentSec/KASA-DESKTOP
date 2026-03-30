package com.tplink.hellotp.features.device.detail.light.preset_old;

import ae.f;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.device.b;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorItemViewModel;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorView;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.features.device.detail.light.preset_old.recent.LightRecentSelectionView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import en.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LightPresetSelectionFragment extends AbstractMvpFragment<com.tplink.hellotp.features.device.detail.light.preset_old.b, com.tplink.hellotp.features.device.detail.light.preset_old.a> implements com.tplink.hellotp.features.device.detail.light.preset_old.b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f14365w = "LightPresetSelectionFragment";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f14366x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f14367y;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewFlipper f14368i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PresetSelectorView f14369k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LightRecentSelectionView f14370o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SlidingSelectorTabLayout f14371p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private cd.b f14372q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceContext f14373r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a.d f14374s = new d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a.d f14375v = new e();

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            LightPresetSelectionFragment.this.f14369k.getViewTreeObserver().removeOnPreDrawListener(this);
            LightPresetSelectionFragment.this.f14369k.f(LightPresetSelectionFragment.this.f14374s);
            LightPresetSelectionFragment lightPresetSelectionFragment = LightPresetSelectionFragment.this;
            lightPresetSelectionFragment.Le(lightPresetSelectionFragment.le());
            return true;
        }
    }

    class b implements ViewTreeObserver.OnPreDrawListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            LightPresetSelectionFragment.this.f14370o.getViewTreeObserver().removeOnPreDrawListener(this);
            LightPresetSelectionFragment.this.f14370o.f(LightPresetSelectionFragment.this.f14375v);
            LightPresetSelectionFragment lightPresetSelectionFragment = LightPresetSelectionFragment.this;
            lightPresetSelectionFragment.Ve(lightPresetSelectionFragment.je());
            return true;
        }
    }

    class d implements a.d {
        d() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            if (view.getId() == i.edit_selector) {
                LightPresetSelectionFragment.this.ve(i11);
                return;
            }
            try {
                LightPresetSelectionFragment.this.xe(LightPresetSelectionFragment.this.f14369k.getItems().get(i11).d());
            } catch (IndexOutOfBoundsException e11) {
                r.b(LightPresetSelectionFragment.f14365w, Log.getStackTraceString(e11));
            }
        }
    }

    class e implements a.d {
        e() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            try {
                LightPresetSelectionFragment.this.xe(LightPresetSelectionFragment.this.f14370o.getItems().get(i11).d());
            } catch (IndexOutOfBoundsException e11) {
                r.b(LightPresetSelectionFragment.f14365w, Log.getStackTraceString(e11));
            }
        }
    }

    static {
        String simpleName = LightPresetSelectionFragment.class.getSimpleName();
        f14366x = simpleName + "_EXTRA_KEY_DEVICE_ID";
        f14367y = simpleName + "_SYNC_LOCATION_DIALOG";
    }

    private void De(View view) {
        SlidingSelectorTabLayout slidingSelectorTabLayout = (SlidingSelectorTabLayout) view.findViewById(i.layout_sliding_selector_tab);
        this.f14371p = slidingSelectorTabLayout;
        CustomizableTabLayout.e eVarW = slidingSelectorTabLayout.w();
        eVarW.n(getString(p.presets_and_recents_presets));
        this.f14371p.b(eVarW);
        CustomizableTabLayout.e eVarW2 = this.f14371p.w();
        eVarW2.n(getString(p.presets_and_recents_recents));
        this.f14371p.b(eVarW2);
        this.f14371p.a(new c());
    }

    private boolean Fe() {
        b.C0246b c0246bRe = re();
        return (c0246bRe instanceof b.f) || (c0246bRe instanceof b.d);
    }

    public static Fragment Ke(DeviceContext deviceContext) {
        LightPresetSelectionFragment lightPresetSelectionFragment = new LightPresetSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f14366x, deviceContext.getDeviceId());
        lightPresetSelectionFragment.setArguments(bundle);
        return lightPresetSelectionFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Le(List<PresetSelectorItemViewModel> list) {
        this.f14369k.h(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ve(List<PresetSelectorItemViewModel> list) {
        this.f14370o.i(list, this.f14373r);
    }

    private boolean Ye(LightState lightState) {
        return !vm.i.c(this.f21517a.i().a().g()) && f.h(lightState);
    }

    private void Ze() {
        if (getActivity() == null || getActivity().getSupportFragmentManager() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        String str = f14367y;
        if (((SyncLocationDialogFragment) supportFragmentManager.findFragmentByTag(str)) == null) {
            SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(p.location_required_text_circadian)).jd(getActivity(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<PresetSelectorItemViewModel> je() {
        ArrayList arrayList = new ArrayList();
        List<LightState> listB = this.f14372q.b(this.f14373r);
        if (!listB.isEmpty()) {
            for (LightState lightState : listB) {
                if (lightState.getMode() == null) {
                    lightState.setMode(LightMode.NORMAL);
                }
                if (lightState.getRelayState() == null) {
                    lightState.setRelayState(1);
                }
                int iG = ae.a.g(this.f14373r, lightState);
                String str = Utils.J(lightState.getBrightness(), 0) + "%";
                PresetSelectorItemViewModel.a aVarC = new PresetSelectorItemViewModel.a().d("").c(Integer.valueOf(iG));
                Boolean bool = Boolean.FALSE;
                arrayList.add(aVarC.e(bool).h(str).g(bool).i(PresetSelectorItemViewModel.Type.PRESET).f(lightState).b(Integer.valueOf(h.light_preset_pill_button_bgd)).a());
            }
        }
        if (!arrayList.isEmpty() && arrayList.size() < 5) {
            int size = 5 - arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                PresetSelectorItemViewModel.a aVarC2 = new PresetSelectorItemViewModel.a().d("").c(Integer.valueOf(getResources().getColor(u7.f.white)));
                Boolean bool2 = Boolean.FALSE;
                arrayList.add(aVarC2.e(bool2).h("").g(bool2).i(PresetSelectorItemViewModel.Type.EMPTY).f(null).b(Integer.valueOf(h.light_preset_pill_button_bgd)).a());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<PresetSelectorItemViewModel> le() {
        ArrayList arrayList = new ArrayList();
        if (Fe()) {
            LightState lightStateMe = me();
            lightStateMe.setMode(LightMode.CIRCADIAN);
            PresetSelectorItemViewModel.a aVarC = new PresetSelectorItemViewModel.a().d(getResources().getString(p.picker_white_auto_white)).c(null);
            Boolean bool = Boolean.FALSE;
            arrayList.add(aVarC.e(bool).h("").g(bool).i(PresetSelectorItemViewModel.Type.AUTO_WHITE).f(lightStateMe).b(Integer.valueOf(h.button_auto_white)).a());
        }
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f14373r, LightDeviceState.class);
        List<LightState> listEmptyList = lightDeviceState == null ? Collections.emptyList() : lightDeviceState.getPreferredState();
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            for (int i11 = 0; i11 < 4; i11++) {
                try {
                    LightState lightState = listEmptyList.get(i11);
                    if (lightState.getMode() == null) {
                        lightState.setMode(LightMode.NORMAL);
                    }
                    if (lightState.getRelayState() == null) {
                        lightState.setRelayState(1);
                    }
                    arrayList.add(new PresetSelectorItemViewModel.a().d("").c(Integer.valueOf(ae.a.g(this.f14373r, lightState))).e(Boolean.TRUE).h(Utils.J(lightState.getBrightness(), 0) + "%").g(Boolean.FALSE).i(PresetSelectorItemViewModel.Type.PRESET).f(lightState).b(Integer.valueOf(h.light_preset_pill_button_bgd)).a());
                } catch (ClassCastException | IndexOutOfBoundsException e11) {
                    r.b(f14365w, Log.getStackTraceString(e11));
                }
            }
        }
        return arrayList;
    }

    private LightState me() {
        LightState lightState = new LightState();
        lightState.setMode(LightMode.NORMAL);
        lightState.setRelayState(1);
        lightState.setBrightness(1);
        return lightState;
    }

    private void pe() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f14366x;
            if (arguments.containsKey(str)) {
                this.f14373r = this.f21517a.c().z(arguments.getString(str));
            }
        }
    }

    @Nullable
    private b.C0246b re() {
        com.tplink.hellotp.features.device.b bVar = new com.tplink.hellotp.features.device.b();
        bVar.c();
        return bVar.a(this.f14373r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve(int i11) {
        List<PresetSelectorItemViewModel> items = this.f14369k.getItems();
        if (items.isEmpty()) {
            return;
        }
        try {
            LightPickerActivity.Dh(getActivity(), this.f14373r.getDeviceId(), items.get(i11).d(), true);
        } catch (IndexOutOfBoundsException e11) {
            r.b(f14365w, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe(LightState lightState) {
        if (Ye(lightState)) {
            Ze();
        } else if (getPresenter() != null) {
            getPresenter().K3(this.f14373r, lightState);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ne, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.light.preset_old.a i1() {
        return new com.tplink.hellotp.features.device.detail.light.preset_old.c(td0.c.o(zd0.a.s(getContext())), this.f21517a.c());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        Fragment fragmentFindFragmentByTag;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == LightPickerActivity.A && intent != null) {
            Le(le());
        } else {
            if (i12 != -1 || i11 != SyncLocationDialogFragment.f12206p || getFragmentManager() == null || (fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag(f14367y)) == null) {
                return;
            }
            fragmentFindFragmentByTag.onActivityResult(i11, i12, intent);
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
        this.f14372q = (cd.b) this.f21517a.h().get(cd.b.class);
        pe();
        return layoutInflater.inflate(j.fragment_light_preset, viewGroup, false);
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
        this.f14368i = (ViewFlipper) view.findViewById(i.tab_switcher);
        PresetSelectorView presetSelectorView = (PresetSelectorView) view.findViewById(i.preset_selector_view);
        this.f14369k = presetSelectorView;
        presetSelectorView.getViewTreeObserver().addOnPreDrawListener(new a());
        LightRecentSelectionView lightRecentSelectionView = (LightRecentSelectionView) view.findViewById(i.recents_selector_view);
        this.f14370o = lightRecentSelectionView;
        lightRecentSelectionView.getViewTreeObserver().addOnPreDrawListener(new b());
        De(view);
        Le(le());
        Ve(je());
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset_old.b
    public void u() {
        getActivity().finish();
    }

    class c implements CustomizableTabLayout.c {
        c() {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void G6(CustomizableTabLayout.e eVar) {
            if (eVar.d() == 0) {
                LightPresetSelectionFragment.this.f14368i.setDisplayedChild(0);
            } else if (eVar.d() == 1) {
                LightPresetSelectionFragment.this.f14368i.setDisplayedChild(1);
            } else {
                LightPresetSelectionFragment.this.f14368i.setDisplayedChild(0);
            }
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void U9(CustomizableTabLayout.e eVar) {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void n7(CustomizableTabLayout.e eVar) {
        }
    }
}
