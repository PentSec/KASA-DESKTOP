package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.physicalinstallationmainflow;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import e9.c;
import u7.j;
import zj.b;

/* JADX INFO: loaded from: classes3.dex */
public class PhysicalInstallationMainFragment extends TPFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f19232q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f19233r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f19234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19235g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ck.a f19236i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f19237k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f19238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19239p = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PhysicalInstallationMainFragment.this.getActivity() == null) {
                return;
            }
            PhysicalInstallationMainFragment.this.getActivity().onBackPressed();
        }
    }

    static {
        String simpleName = PhysicalInstallationMainFragment.class.getSimpleName();
        f19232q = simpleName + "EXTRA_FRAGMENT_TAG";
        f19233r = simpleName + "EXTRA_DEVICE_ID";
    }

    private int Ad(String str) {
        DeviceContext deviceContext;
        return (!LegacyPhysicalInstallationActivity.A.equals(str) || DeviceRegistry.IPCamera.KC420WS.equals(this.f19237k.getModel())) ? (LegacyPhysicalInstallationActivity.f19207x.equals(str) && (deviceContext = this.f19237k) != null && "KC200(EU)".equals(deviceContext.getDeviceModel()) && this.f19238o) ? j.fragment_common_page_with_svg_dual_buttons_template : j.fragment_common_page_with_svg_template : j.fragment_common_page_with_animation_template;
    }

    @Nullable
    private xk.b td(String str) {
        if (this.f19236i == null) {
            this.f19236i = new ck.a(this.f19234f, this.f19239p, getResources(), getContext());
        }
        return this.f19236i.h(this.f19237k, str, this.f19238o);
    }

    private void ud() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f19232q;
            if (arguments.containsKey(str)) {
                Bundle arguments2 = getArguments();
                String str2 = f19233r;
                if (arguments2.containsKey(str2)) {
                    this.f19235g = getArguments().getString(str);
                    String string = getArguments().getString(str2);
                    if (TextUtils.a(string)) {
                        return;
                    }
                    this.f19237k = this.f21517a.c().z(string);
                }
            }
        }
    }

    public static PhysicalInstallationMainFragment yd(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f19232q, str);
        bundle.putString(f19233r, str2);
        PhysicalInstallationMainFragment physicalInstallationMainFragment = new PhysicalInstallationMainFragment();
        physicalInstallationMainFragment.setArguments(bundle);
        return physicalInstallationMainFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f19234f = (b) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ud();
        this.f19238o = c.d(getActivity()).c();
        return layoutInflater.inflate(Ad(this.f19235g), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (TextUtils.a(this.f19235g)) {
            return;
        }
        xk.a aVar = new xk.a(view);
        xk.b bVarTd = td(this.f19235g);
        if (bVarTd == null) {
            return;
        }
        aVar.d(bVarTd);
    }
}
