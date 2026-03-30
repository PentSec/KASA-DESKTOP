package com.tplink.hellotp.features.onboarding.successfulsetup;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import u7.j;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SuccessfulSetupFragment extends TPFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f19715q = "SuccessfulSetupFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AddDeviceViewType f19716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.successfulsetup.a f19717g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xk.a f19718i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f19719k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SuccessfulSetupUIResourceResolver f19720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19721p = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SuccessfulSetupFragment.this.f19717g != null) {
                SuccessfulSetupFragment.this.f19717g.p();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SuccessfulSetupFragment.this.f19717g != null) {
                SuccessfulSetupFragment.this.f19717g.q8();
            }
        }
    }

    private void ud() {
        if (getArguments() != null && getArguments().containsKey("EXTRA_ADD_DEVICE_TYPE")) {
            String string = getArguments().getString("EXTRA_ADD_DEVICE_TYPE");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f19716f = AddDeviceViewType.fromValue(string);
            if (getArguments().containsKey("EXTRA_DEVICE_ID")) {
                String string2 = getArguments().getString("EXTRA_DEVICE_ID");
                if (TextUtils.isEmpty(string2)) {
                    return;
                }
                this.f19719k = this.f21517a.c().z(string2);
            }
        }
    }

    public static SuccessfulSetupFragment yd(AddDeviceViewType addDeviceViewType, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ADD_DEVICE_TYPE", addDeviceViewType.getValue());
        bundle.putString("EXTRA_DEVICE_ID", str);
        SuccessfulSetupFragment successfulSetupFragment = new SuccessfulSetupFragment();
        successfulSetupFragment.setArguments(bundle);
        return successfulSetupFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof com.tplink.hellotp.features.onboarding.successfulsetup.a) {
            this.f19717g = (com.tplink.hellotp.features.onboarding.successfulsetup.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ud();
        this.f19720o = (SuccessfulSetupUIResourceResolver) this.f21517a.h().get(SuccessfulSetupUIResourceResolver.class);
        List<DeviceContext> listA = SuccessfulSetupUIResourceResolver.a(getContext());
        return (listA == null || listA.size() != 1) ? layoutInflater.inflate(j.fragment_common_page_multi_layer_full_bleed_button_template, viewGroup, false) : layoutInflater.inflate(j.fragment_common_page_multi_layer_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19718i = new xk.a(view);
        String strI = SuccessfulSetupUIResourceResolver.i(this.f19716f, getResources());
        String strH = SuccessfulSetupUIResourceResolver.h(this.f19716f, getContext());
        String strC = this.f19720o.c(this.f19716f);
        String strB = SuccessfulSetupUIResourceResolver.b();
        String strE = this.f19720o.e(this.f19716f, this.f19719k);
        String strG = SuccessfulSetupUIResourceResolver.g(this.f19716f, getResources());
        String strF = SuccessfulSetupUIResourceResolver.f(this.f19716f, getContext());
        this.f19718i.d(new b.C0802b().f0(strI).c0(strH).F(strB).M(false).W(strC).X(strE).V(strG).L(strF).T(this.f19721p).J(!TextUtils.isEmpty(strF) ? new a() : null).E());
    }
}
