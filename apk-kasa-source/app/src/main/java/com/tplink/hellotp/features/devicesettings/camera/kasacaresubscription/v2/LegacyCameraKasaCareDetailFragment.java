package com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v2;

import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.w;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import mf.a;
import mf.b;
import mf.c;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyCameraKasaCareDetailFragment extends AbstractMvpFragment<b, a> implements b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f16366r = "LegacyCameraKasaCareDetailFragment";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f16367s = LegacyCameraKasaCareDetailFragment.class.getSimpleName() + "_EXTRA_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f16368i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f16369k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f16370o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private DeviceContext f16371p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceImageResolver f16372q;

    private void Dd() {
        String string = getArguments().getString(f16367s, "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f16371p = this.f21517a.c().z(string);
    }

    private String Ed(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        int iA = w.a(getActivity(), kasaCareSubscriptionPlan.getLocKey());
        return getString(p.loc_kasacare_plan_description, iA != 0 ? getString(iA) : kasaCareSubscriptionPlan.getDefaultTitle());
    }

    private void Gd(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        this.f16369k.setText(Ed(kasaCareSubscriptionPlan));
    }

    private void Ld(DeviceContext deviceContext) {
        StateListDrawable stateListDrawableA = this.f16372q.a(deviceContext);
        if (stateListDrawableA == null) {
            return;
        }
        this.f16370o.setImageDrawable(stateListDrawableA);
        this.f16370o.setActivated(true);
    }

    private void Od(DeviceContext deviceContext) {
        this.f16368i.setText(deviceContext.getDeviceAlias());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new c((h) this.f21517a.h().get(h.class));
    }

    @Override // mf.b
    public void b(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        Snackbar.make(getView(), str, -1);
    }

    @Override // mf.b
    public void eg(KasaCareSubscriptionPlan kasaCareSubscriptionPlan) {
        if (kasaCareSubscriptionPlan == null) {
            return;
        }
        Gd(kasaCareSubscriptionPlan);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_device_kasa_care_detail, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Dd();
        if (getContext() == null) {
            return;
        }
        this.f16372q = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getActivity());
        this.f16368i = (TextView) view.findViewById(i.device_name_view);
        this.f16369k = (TextView) view.findViewById(i.plan_view);
        this.f16370o = (ImageView) view.findViewById(i.device_icon);
        DeviceContext deviceContext = this.f16371p;
        if (deviceContext != null) {
            Ld(deviceContext);
            Od(this.f16371p);
            getPresenter().D6(this.f16371p);
        }
    }
}
