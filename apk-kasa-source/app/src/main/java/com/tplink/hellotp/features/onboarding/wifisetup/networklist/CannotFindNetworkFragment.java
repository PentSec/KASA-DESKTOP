package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import u7.i;
import u7.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CannotFindNetworkFragment extends DialogFragment implements yk.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f19885e = "CannotFindNetworkFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private yk.c f19886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f19887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f19888c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f19889d = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CannotFindNetworkFragment.this.dismiss();
            if (CannotFindNetworkFragment.this.f19887b != null) {
                CannotFindNetworkFragment.this.f19887b.onRefresh();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CannotFindNetworkFragment.this.dismiss();
            if (CannotFindNetworkFragment.this.f19886a != null) {
                CannotFindNetworkFragment.this.f19886a.P2();
            }
        }
    }

    public interface c {
        void onRefresh();
    }

    private void Pc(View view) {
        TextView textView = (TextView) view.findViewById(i.text_bullet_one_title);
        TextView textView2 = (TextView) view.findViewById(i.text_bullet_one_text);
        TextView textView3 = (TextView) view.findViewById(i.text_bullet_two_title);
        TextView textView4 = (TextView) view.findViewById(i.text_bullet_two_text);
        TextView textView5 = (TextView) view.findViewById(i.text_bullet_three_title);
        TextView textView6 = (TextView) view.findViewById(i.text_bullet_three_text);
        textView.setText(p.check_your_router_title);
        textView2.setText(p.cannot_find_network_sub_text1);
        textView3.setText(p.re_password_required_title);
        textView4.setText(p.cannot_find_network_sub_text2);
        textView5.setText(p.cannot_find_network_sub_title3);
        textView6.setText(getString(p.wifi_setup_unable_to_connect_bullet_three_text, getString(p.wifi_setup_unable_to_connect_bullet_three_text_placeholder)));
    }

    public void Rc(c cVar) {
        this.f19887b = cVar;
    }

    @Override // yk.d
    public void Xb(yk.c cVar) {
        this.f19886a = cVar;
    }

    @Override // yk.d
    public String f() {
        return f19885e;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
        xk.a aVar = new xk.a(viewInflate);
        aVar.d(new b.C0802b().f0(getString(p.cannot_find_network_title)).I(j.common_bullet_points_content).V(getString(p.button_try_again)).L(getString(p.button_exit_setup)).T(this.f19888c).J(this.f19889d).E());
        View viewG = aVar.g();
        if (viewG != null) {
            Pc(viewG);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
