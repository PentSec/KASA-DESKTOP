package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class NoHubChildFoundFragment extends TPFragment implements gj.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f18910k = "NoHubChildFoundFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gj.b f18911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f18912g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f18913i = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoHubChildFoundFragment.this.f18911f != null) {
                NoHubChildFoundFragment.this.f18911f.a0();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoHubChildFoundFragment.this.f18911f != null) {
                NoHubChildFoundFragment.this.f18911f.p();
            }
        }
    }

    public static NoHubChildFoundFragment ud(Bundle bundle) {
        NoHubChildFoundFragment noHubChildFoundFragment = new NoHubChildFoundFragment();
        noHubChildFoundFragment.setArguments(bundle);
        return noHubChildFoundFragment;
    }

    @Override // gj.c
    public String f() {
        return f18910k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof gj.b) {
            this.f18911f = (gj.b) activity;
        }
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
        aVar.d(new b.C0802b().f0(getString(p.kc300_no_camera_found_title)).I(j.common_bullet_points_content).V(getString(p.button_try_again)).L(getString(p.button_exit_setup)).T(this.f18912g).J(this.f18913i).E());
        View viewG = aVar.g();
        if (viewG != null) {
            TextView textView = (TextView) viewG.findViewById(i.text_bullet_one_title);
            TextView textView2 = (TextView) viewG.findViewById(i.text_bullet_two_title);
            TextView textView3 = (TextView) viewG.findViewById(i.text_bullet_three_title);
            TextView textView4 = (TextView) viewG.findViewById(i.text_bullet_one_text);
            TextView textView5 = (TextView) viewG.findViewById(i.text_bullet_two_text);
            TextView textView6 = (TextView) viewG.findViewById(i.text_bullet_three_text);
            textView.setText(getString(p.kc300_no_camera_found_sub_title_1));
            textView4.setText(getString(p.kc300_no_camera_found_sub_msg_1));
            textView2.setText(getString(p.kc300_no_camera_found_sub_title_2));
            textView5.setText(getString(p.kc300_no_camera_found_sub_msg_2));
            textView3.setText(getString(p.kc300_no_camera_found_sub_title_3));
            textView6.setText(getString(p.kc300_no_camera_found_sub_msg_3));
            ImageView imageView = (ImageView) viewG.findViewById(i.image_bullet_one_icon);
            ImageView imageView2 = (ImageView) viewG.findViewById(i.image_bullet_two_icon);
            ImageView imageView3 = (ImageView) viewG.findViewById(i.image_bullet_three_icon);
            int i11 = h.ic_circle_bullet;
            imageView.setImageResource(i11);
            imageView2.setImageResource(i11);
            imageView3.setImageResource(i11);
        }
    }

    @Override // gj.c
    public void P6(gj.b bVar) {
    }
}
