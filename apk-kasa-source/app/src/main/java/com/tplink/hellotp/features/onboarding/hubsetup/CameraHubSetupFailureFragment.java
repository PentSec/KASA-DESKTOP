package com.tplink.hellotp.features.onboarding.hubsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubSetupFailureFragment extends TPFragment implements fj.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f18843k = "CameraHubSetupFailureFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private fj.a f18844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f18845g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f18846i = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraHubSetupFailureFragment.this.f18844f != null) {
                CameraHubSetupFailureFragment.this.f18844f.ab();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraHubSetupFailureFragment.this.f18844f != null) {
                CameraHubSetupFailureFragment.this.f18844f.p();
            }
        }
    }

    public static CameraHubSetupFailureFragment ud() {
        Bundle bundle = new Bundle();
        CameraHubSetupFailureFragment cameraHubSetupFailureFragment = new CameraHubSetupFailureFragment();
        cameraHubSetupFailureFragment.setArguments(bundle);
        return cameraHubSetupFailureFragment;
    }

    @Override // fj.b
    public void Ic(fj.a aVar) {
        this.f18844f = aVar;
    }

    @Override // fj.b
    public String f() {
        return f18843k;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        aVar.d(new b.C0802b().f0(getString(p.kh300_setup_fail_title)).I(j.common_bullet_points_content).V(getString(p.button_try_again)).L(getString(p.button_exit_setup)).T(this.f18845g).J(this.f18846i).E());
        View viewG = aVar.g();
        if (viewG != null) {
            TextView textView = (TextView) viewG.findViewById(i.text_bullet_one_title);
            TextView textView2 = (TextView) viewG.findViewById(i.text_bullet_two_title);
            TextView textView3 = (TextView) viewG.findViewById(i.text_bullet_three_title);
            TextView textView4 = (TextView) viewG.findViewById(i.text_bullet_one_text);
            TextView textView5 = (TextView) viewG.findViewById(i.text_bullet_two_text);
            TextView textView6 = (TextView) viewG.findViewById(i.text_bullet_three_text);
            textView.setText(getString(p.kh300_no_hub_found_sub_title_1));
            textView4.setText(getString(p.kh300_no_hub_found_sub_msg_1));
            textView2.setText(getString(p.kh300_setup_fail_internet_connection_title));
            textView5.setText(getString(p.kh300_setup_fail_internet_connection_msg));
            textView3.setText(getString(p.kh300_no_hub_found_sub_title_3));
            textView6.setText(getString(p.kh300_no_hub_found_sub_msg_3));
        }
    }
}
