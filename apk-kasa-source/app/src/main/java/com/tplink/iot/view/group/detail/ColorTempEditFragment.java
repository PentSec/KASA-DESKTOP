package com.tplink.iot.view.group.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ColorTempEditFragment extends BaseFragment implements ColorTemperatureView.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorTemperatureView f50257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f50258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f50259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GroupInfo f50261g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private GroupDetailViewModel f50262i;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoG = ColorTempEditFragment.this.f50262i.G(list, ColorTempEditFragment.this.f50260f);
            if (groupInfoG != null) {
                ColorTempEditFragment.this.f50261g = groupInfoG;
                ColorTempEditFragment.this.jd();
            }
        }
    }

    private void Zc() {
        if (getArguments() != null) {
            if (getArguments().containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
                this.f50260f = getArguments().getString(FirebaseAnalytics.Param.GROUP_ID);
            }
            if (getArguments().containsKey("COLOR_TEMP_RANGE")) {
                this.f50259e = (int[]) getArguments().getSerializable("COLOR_TEMP_RANGE");
            }
        }
        int[] iArr = this.f50259e;
        if (iArr == null || iArr.length < 2) {
            this.f50259e = new int[]{2500, 6500};
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ColorTempEditFragment cd(String str, int[] iArr) {
        ColorTempEditFragment colorTempEditFragment = new ColorTempEditFragment();
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.GROUP_ID, str);
        bundle.putSerializable("COLOR_TEMP_RANGE", iArr);
        colorTempEditFragment.setArguments(bundle);
        return colorTempEditFragment;
    }

    private void gd() {
        this.f50262i.H().observe(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jd() {
        GroupInfo groupInfo = this.f50261g;
        if (groupInfo != null) {
            int iH = g80.e.h(groupInfo);
            if (iH == 0) {
                this.f50257c.setSelectedStatus(false);
                return;
            }
            this.f50257c.setColorTemp(iH);
            this.f50258d.setText(iH + "K");
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView.b
    public void f8(int i11) {
        if (this.f50261g != null) {
            this.f50262i.T(this.f50260f, i11);
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView.b
    public void h1(int i11) {
        this.f50258d.setText(String.valueOf(i11) + "K");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.pager_color_temp_edit, viewGroup, false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Zc();
        this.f50262i = (GroupDetailViewModel) ViewModelProviders.of(this).get(GroupDetailViewModel.class);
        gd();
        ColorTemperatureView colorTemperatureView = (ColorTemperatureView) view.findViewById(R.id.color_temperature_view);
        this.f50257c = colorTemperatureView;
        colorTemperatureView.setOnColorTemperatureListener(this);
        ColorTemperatureView colorTemperatureView2 = this.f50257c;
        int[] iArr = this.f50259e;
        colorTemperatureView2.setColorTempRange(iArr[0], iArr[1]);
        this.f50257c.setWidthAndHeight(og0.b.a(getContext(), 80.0d), og0.b.a(getContext(), 272.0d));
        this.f50257c.setSelectRectColor(-1);
        this.f50258d = (TextView) view.findViewById(R.id.color_temp_text);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView.b
    public void L9() {
    }
}
