package com.tplink.hellotp.features.device.detail.light;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.domain.device.common.c;
import com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment;
import com.tplink.hellotp.features.device.detail.light.common.e;
import com.tplink.hellotp.features.device.detail.light.common.f;
import com.tplink.hellotp.features.device.e;
import com.tplink.hellotp.features.lightingeffects.LightingEffectsActivity;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import td0.b;
import u7.i;

/* JADX INFO: compiled from: SmartBulbDetailFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/SmartBulbDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/light/common/AbstractLightCommonDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/light/common/f;", "Lcom/tplink/hellotp/features/device/detail/light/common/e;", "Lpf0/j;", "Xf", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "le", "v", "onClick", "Lcom/tplink/hellotp/features/device/detail/light/a;", "Wf", "<init>", "()V", "b1", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartBulbDetailFragment extends AbstractLightCommonDetailFragment<f, e<f>> {

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Map<Integer, View> f13885p0 = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.SmartBulbDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartBulbDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/SmartBulbDetailFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/detail/light/SmartBulbDetailFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SmartBulbDetailFragment a(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            SmartBulbDetailFragment smartBulbDetailFragment = new SmartBulbDetailFragment();
            smartBulbDetailFragment.setArguments(bundle);
            return smartBulbDetailFragment;
        }

        private Companion() {
        }
    }

    private final void Xf() {
        if (b.m(this.f12739i, "traits.devices.LightStripLightingEffects")) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(i.button_presets);
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(i.button_lighting_effects);
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setVisibility(0);
            return;
        }
        if (ae.f.l(this.f12739i)) {
            LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(i.button_presets);
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(i.button_lighting_effects);
            if (linearLayout4 == null) {
                return;
            }
            linearLayout4.setVisibility(0);
            return;
        }
        LinearLayout linearLayout5 = (LinearLayout) _$_findCachedViewById(i.button_presets);
        if (linearLayout5 != null) {
            linearLayout5.setVisibility(0);
        }
        LinearLayout linearLayout6 = (LinearLayout) _$_findCachedViewById(i.button_lighting_effects);
        if (linearLayout6 == null) {
            return;
        }
        linearLayout6.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wf, reason: merged with bridge method [inline-methods] */
    public a i1() {
        e.Companion companion = com.tplink.hellotp.features.device.e.INSTANCE;
        DeviceContext deviceContext = this.f12739i;
        j.g(deviceContext, "deviceContext");
        return new a(zd0.a.s(getContext()), this.f21517a.c(), companion.a(deviceContext), (com.tplink.hellotp.domain.device.light.b) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.b.class), (com.tplink.hellotp.domain.device.light.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.a.class), (c) this.f21517a.h().get(c.class));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment
    public void _$_clearFindViewByIdCache() {
        this.f13885p0.clear();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f13885p0;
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
        return b.m(this.f12739i, "traits.devices.LightStripLightingEffects") ? u7.j.fragment_smart_light_strip_detail : u7.j.fragment_smart_bulb_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.button_lighting_effects;
        if (numValueOf == null || numValueOf.intValue() != i11) {
            super.onClick(view);
            return;
        }
        LightingEffectsActivity.Companion companion = LightingEffectsActivity.INSTANCE;
        FragmentActivity activity = getActivity();
        j.f(activity, "null cannot be cast to non-null type android.app.Activity");
        DeviceContext deviceContext = this.f12739i;
        j.g(deviceContext, "deviceContext");
        companion.b(activity, deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragment, com.tplink.hellotp.features.device.detail.base.AbstractDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Xf();
        view.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(i.button_lighting_effects);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
    }
}
