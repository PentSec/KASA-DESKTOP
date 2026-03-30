package com.tplink.iot.view.group.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.DiffuseView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PowerControlFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f50384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f50385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f50386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f50387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f50388g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f50389i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f50390k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DiffuseView f50391o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f50392p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f50393q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f50394r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private GroupDetailViewModel f50395s;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoG = PowerControlFragment.this.f50395s.G(list, PowerControlFragment.this.f50393q);
            if (groupInfoG != null) {
                PowerControlFragment.this.f50392p = g80.e.x(groupInfoG);
                PowerControlFragment.this.gd();
            }
        }
    }

    private void Zc(View view) {
        this.f50384c = (ImageView) view.findViewById(R.id.iv_bg);
        this.f50385d = (ImageView) view.findViewById(R.id.iv_switch);
        this.f50388g = (TextView) view.findViewById(R.id.tv_on_off_remind);
        View viewFindViewById = view.findViewById(R.id.on_tap_area);
        this.f50389i = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(R.id.off_tap_area);
        this.f50390k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f50386e = (TextView) view.findViewById(R.id.text_on);
        this.f50387f = (TextView) view.findViewById(R.id.text_off);
        DiffuseView diffuseView = (DiffuseView) view.findViewById(R.id.diffuse_view);
        this.f50391o = diffuseView;
        diffuseView.setIsAutoStop(true);
        this.f50391o.setDiffuseWidth(2);
        this.f50391o.setNormalFadeMode(false);
    }

    public static PowerControlFragment cd(String str) {
        PowerControlFragment powerControlFragment = new PowerControlFragment();
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.GROUP_ID, str);
        powerControlFragment.setArguments(bundle);
        return powerControlFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd() {
        this.f50385d.setImageResource(R.mipmap.ic_group_power);
        this.f50386e.setTextColor(getResources().getColor(R.color.common_iot_light_black));
        this.f50387f.setTextColor(getResources().getColor(R.color.common_iot_light_black));
        this.f50388g.setText(R.string.tap_turn_on_off);
    }

    private void jd() {
        if (this.f50392p) {
            this.f50386e.setTextColor(getResources().getColor(R.color.common_iot_light_black));
            this.f50387f.setTextColor(getResources().getColor(R.color.text_gray_mode));
        } else {
            this.f50386e.setTextColor(getResources().getColor(R.color.text_gray_mode));
            this.f50387f.setTextColor(getResources().getColor(R.color.common_iot_light_black));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int id2 = view.getId();
        if (id2 == R.id.off_tap_area) {
            if (jCurrentTimeMillis - this.f50394r < 500) {
                return;
            }
            this.f50394r = jCurrentTimeMillis;
            h0.a(getContext(), 200L);
            this.f50385d.setImageResource(R.mipmap.ic_group_off);
            if (this.f50391o.b()) {
                this.f50391o.d();
            }
            this.f50388g.setText(R.string.tap_turn_on);
            this.f50392p = false;
            jd();
            this.f50395s.Y(this.f50393q, this.f50392p);
            return;
        }
        if (id2 == R.id.on_tap_area && jCurrentTimeMillis - this.f50394r >= 500) {
            this.f50394r = jCurrentTimeMillis;
            h0.a(getContext(), 200L);
            this.f50385d.setImageResource(R.mipmap.ic_group_on);
            if (this.f50391o.b()) {
                this.f50391o.d();
            }
            this.f50391o.c();
            this.f50388g.setText(R.string.tap_turn_off);
            this.f50392p = true;
            jd();
            this.f50395s.Y(this.f50393q, this.f50392p);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.pager_group_turn_on_off, viewGroup, false);
        GroupDetailViewModel groupDetailViewModel = (GroupDetailViewModel) ViewModelProviders.of(this).get(GroupDetailViewModel.class);
        this.f50395s = groupDetailViewModel;
        groupDetailViewModel.H().observe(this, new a());
        this.f50393q = getArguments().getString(FirebaseAnalytics.Param.GROUP_ID);
        Zc(viewInflate);
        return viewInflate;
    }
}
