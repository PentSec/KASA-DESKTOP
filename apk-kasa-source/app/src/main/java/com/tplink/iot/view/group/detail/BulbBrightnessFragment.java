package com.tplink.iot.view.group.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BulbBrightnessFragment extends BaseFragment implements LightBulbView.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SimpleTextSwitcher f50246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LightBulbView f50247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private GroupInfo f50249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GroupDetailViewModel f50250g;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoG = BulbBrightnessFragment.this.f50250g.G(list, BulbBrightnessFragment.this.f50248e);
            if (groupInfoG != null) {
                BulbBrightnessFragment.this.f50249f = groupInfoG;
                BulbBrightnessFragment.this.jd();
            }
        }
    }

    private void Zc(View view) {
        LightBgAnimView lightBgAnimView = (LightBgAnimView) view.findViewById(R.id.color_bulb_bg_anim_view);
        this.f50246c = (SimpleTextSwitcher) view.findViewById(R.id.brightness_watcher);
        LightBulbView lightBulbView = (LightBulbView) view.findViewById(R.id.bulb_view);
        this.f50247d = lightBulbView;
        lightBulbView.l(lightBgAnimView, null, this.f50246c);
        this.f50247d.setOnBulbOperationListener(this);
        this.f50247d.q(false);
    }

    public static BulbBrightnessFragment cd(String str) {
        BulbBrightnessFragment bulbBrightnessFragment = new BulbBrightnessFragment();
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.GROUP_ID, str);
        bulbBrightnessFragment.setArguments(bundle);
        return bulbBrightnessFragment;
    }

    private void gd() {
        this.f50250g.H().observe(getViewLifecycleOwner(), new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jd() {
        GroupInfo groupInfo = this.f50249f;
        if (groupInfo != null) {
            this.f50247d.setStatusAndBrightness(true, g80.e.b(this.f50249f), g80.e.e(groupInfo, true));
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void b5(int i11) {
        this.f50246c.a(true, i11, false);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.pager_group_bulb_brightness, viewGroup, false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        LightBulbView lightBulbView = this.f50247d;
        if (lightBulbView != null) {
            lightBulbView.o();
        }
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f50248e = getArguments().getString(FirebaseAnalytics.Param.GROUP_ID);
        this.f50250g = (GroupDetailViewModel) ViewModelProviders.of(this).get(GroupDetailViewModel.class);
        gd();
        Zc(view);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void wc(int i11, boolean z11) {
        this.f50250g.R(this.f50248e, i11);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void R7(boolean z11) {
    }
}
