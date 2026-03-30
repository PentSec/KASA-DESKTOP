package com.tplink.hellotp.features.appsettings;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.appsettings.linkieon.LinkieOnSettingActivity;
import com.tplink.hellotp.features.appsettings.linkieon.LinkieOnSettingViewModel;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.service.SendVerificationEmailService;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import gh.b;
import u7.i;
import u7.j;
import u7.k;
import u7.l;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SettingsFragment extends TPFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f12155s = "SettingFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w7.a f12156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AlertStyleDialogFragment f12157g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f12158i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinearLayout f12159k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f12160o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private gh.a f12161p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Toolbar f12162q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LinkieOnSettingViewModel f12163r;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingsFragment.this.getActivity().finish();
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            SettingsFragment settingsFragment;
            int i11;
            gh.a aVar = SettingsFragment.this.f12161p;
            if (bool.booleanValue()) {
                settingsFragment = SettingsFragment.this;
                i11 = p.status_on;
            } else {
                settingsFragment = SettingsFragment.this;
                i11 = p.status_off;
            }
            aVar.x(settingsFragment.getString(i11));
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingsFragment.this.Sd();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingsFragment.this.Od();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingsFragment.this.ce();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingsFragment.this.Wd();
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingsFragment.this.Gd();
        }
    }

    class h implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentActivity f12171a;

        h(FragmentActivity fragmentActivity) {
            this.f12171a = fragmentActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            SettingsFragment.this.de(this.f12171a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd() {
        startActivity(new Intent(getActivity(), (Class<?>) LinkieOnSettingActivity.class));
        getActivity().overridePendingTransition(u7.d.translate_between_interface_right_in, u7.d.translate_between_interface_left_out);
    }

    private boolean Ld() {
        return w10.c.h0() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od() {
        this.f12156f.vc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd() {
        r.e(f12155s, "go to location and time settings");
        zd0.a aVarT = zd0.a.t(this.f21517a);
        if (!aVarT.c0() || aVarT.k0()) {
            this.f12156f.Pf();
        } else {
            me();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        r.e(f12155s, "go to notifications");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        this.f12156f.ta();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de(FragmentActivity fragmentActivity) {
        SendVerificationEmailService.a(fragmentActivity, zd0.a.t(this.f21517a).E());
        le(fragmentActivity);
    }

    private void fe() {
        this.f12162q.setNavigationOnClickListener(new a());
        this.f12162q.setTitle(p.common_settings);
        this.f12162q.setNavigationIcon(l.back);
    }

    private void le(FragmentActivity fragmentActivity) {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getActivity().getString(p.alert_verfication_email_title), getActivity().getString(p.cloud_verification_resend_dialog_message), AlertStyleDialogFragment.Tc(fragmentActivity));
        this.f12157g = alertStyleDialogFragmentGd;
        alertStyleDialogFragmentGd.sd(fragmentActivity, f12155s);
    }

    private void me() {
        if (this.f21519c) {
            FragmentActivity activity = getActivity();
            String string = getActivity().getString(p.alert_unverified_email_remote_control_title);
            String string2 = getActivity().getString(p.alert_unverified_email_set_timezone_location);
            AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
            builderLc.setPositiveButton(p.button_resend_email_uppercase, new h(activity));
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderLc);
            this.f12157g = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.sd(activity, f12155s);
        }
    }

    private void ne() {
        LinkieOnSettingViewModel linkieOnSettingViewModel = this.f12163r;
        if (linkieOnSettingViewModel != null) {
            linkieOnSettingViewModel.v().observe(getViewLifecycleOwner(), new b());
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.text_settings);
    }

    public void je(View view) {
        setHasOptionsMenu(true);
        new gh.a(view.findViewById(i.view_location_time)).a(new b.C0502b().o(getString(p.app_settings_location_and_time)).p(new c()).n());
        new gh.a(view.findViewById(i.view_email_preference)).a(new b.C0502b().o(getString(p.email_preferences_setting_title)).p(new d()).n());
        new gh.a(view.findViewById(i.view_privacy_preference)).a(new b.C0502b().o(getString(p.privacy_title)).p(new e()).n());
        new gh.a(view.findViewById(i.view_notifications)).a(new b.C0502b().o(getString(p.enable_notification_titile)).p(new f()).n());
        View viewFindViewById = view.findViewById(i.view_linkie_on);
        this.f12160o = viewFindViewById;
        gh.a aVar = new gh.a(viewFindViewById);
        this.f12161p = aVar;
        aVar.a(new b.C0502b().o(getString(p.title_linkie_on)).p(new g()).n());
        this.f12158i = (LinearLayout) view.findViewById(i.layout_email_preference);
        this.f12159k = (LinearLayout) view.findViewById(i.layout_notifications);
        zd0.a aVarS = zd0.a.s(getActivity());
        if (aVarS.c0() && aVarS.k0()) {
            this.f12158i.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof w7.a)) {
            throw new IllegalArgumentException("Activity must implement HomeActivityListener");
        }
        this.f12156f = (w7.a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(k.menu_empty, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_settings, viewGroup, false);
        this.f21518b = viewInflate;
        this.f12162q = (Toolbar) viewInflate.findViewById(i.toolbar);
        LinkieOnSettingViewModel linkieOnSettingViewModel = (LinkieOnSettingViewModel) ViewModelProviders.of(this).get(LinkieOnSettingViewModel.class);
        this.f12163r = linkieOnSettingViewModel;
        linkieOnSettingViewModel.t();
        fe();
        ne();
        je(this.f21518b);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f12161p.x(getString(Ld() ? p.status_on : p.status_off));
    }
}
