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
import com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BulbColorEditFragment extends BaseFragment implements TPCircleColorView.b, TPCircleColorView.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPCircleColorView f50252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GroupInfo f50254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private GroupDetailViewModel f50255f;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoG = BulbColorEditFragment.this.f50255f.G(list, BulbColorEditFragment.this.f50253d);
            if (groupInfoG != null) {
                BulbColorEditFragment.this.f50254e = groupInfoG;
                BulbColorEditFragment.this.jd();
            }
        }
    }

    private void Zc() {
        if (getArguments() == null || !getArguments().containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
            return;
        }
        this.f50253d = getArguments().getString(FirebaseAnalytics.Param.GROUP_ID);
    }

    public static BulbColorEditFragment cd(String str) {
        BulbColorEditFragment bulbColorEditFragment = new BulbColorEditFragment();
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.GROUP_ID, str);
        bulbColorEditFragment.setArguments(bundle);
        return bulbColorEditFragment;
    }

    private void gd() {
        this.f50255f.H().observe(getViewLifecycleOwner(), new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jd() {
        GroupInfo groupInfo = this.f50254e;
        if (groupInfo != null) {
            int iM = g80.e.m(groupInfo);
            int iN = g80.e.n(this.f50254e);
            if (iM == 0 && iN == 0) {
                this.f50252c.setSelectedStatus(false);
            } else {
                this.f50252c.setColor(iM, iN);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.c
    public void m8(int i11, int i12) {
        this.f50255f.S(this.f50253d, new LightStateBean(i11, i12, 0, g80.e.b(this.f50254e)));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.pager_edit_bulb_color, viewGroup, false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Zc();
        this.f50255f = (GroupDetailViewModel) ViewModelProviders.of(this).get(GroupDetailViewModel.class);
        gd();
        TPCircleColorView tPCircleColorView = (TPCircleColorView) view.findViewById(R.id.color_picker_view);
        this.f50252c = tPCircleColorView;
        tPCircleColorView.setOnColorListener(this);
        this.f50252c.setOnColorSampleListener(this);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void H8(int i11) {
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void o3() {
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void u5(int i11, boolean z11) {
    }
}
