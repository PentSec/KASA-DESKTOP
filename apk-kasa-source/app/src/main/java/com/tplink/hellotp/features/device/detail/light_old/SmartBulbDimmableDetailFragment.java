package com.tplink.hellotp.features.device.detail.light_old;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.smarthome.model.PortraitManager;
import dd.g;
import dd.h;
import dd.i;
import dd.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbDimmableDetailFragment extends AbstractSmartBulbDetailFragment<i, h> implements i {
    public static final String W = "SmartBulbDimmableDetailFragment";
    private ImageView Q;

    public static SmartBulbDimmableDetailFragment Fe(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        SmartBulbDimmableDetailFragment smartBulbDimmableDetailFragment = new SmartBulbDimmableDetailFragment();
        smartBulbDimmableDetailFragment.setArguments(bundle);
        return smartBulbDimmableDetailFragment;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: De, reason: merged with bridge method [inline-methods] */
    public h i1() {
        return new j(this.f14413x, new g(getActivity()), new DeviceImageResolver(PortraitManager.D(getActivity()), getResources(), getActivity()));
    }

    @Override // dd.i
    public void U3(Drawable drawable) {
        this.Q.setActivated(true);
        this.Q.setImageDrawable(drawable);
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment
    protected int je() {
        return u7.j.fragment_lb_dimmable_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.Q = (ImageView) viewOnCreateView.findViewById(u7.i.device_icon_detail);
        return viewOnCreateView;
    }
}
