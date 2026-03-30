package com.tplink.hellotp.features.setup.smartre;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.adapter.SmartFragmentPagerAdapter;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import me.relex.circleindicator.CircleIndicator;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetupWifiInfoFragment extends TPFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartREQuickSetupActivity f21038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Button f21039g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewPager f21040i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WifiInfoPagerAdapter f21041k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WifiInfoDetailFragment f21043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WifiInfoDetailFragment f21044q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f21042o = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView.OnEditorActionListener f21045r = new e();

    public class WifiInfoPagerAdapter extends SmartFragmentPagerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21046b;

        public WifiInfoPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
            this.f21046b = 2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f21046b;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i11) {
            if (i11 != 1) {
                SetupWifiInfoFragment setupWifiInfoFragment = SetupWifiInfoFragment.this;
                setupWifiInfoFragment.f21043p = WifiInfoDetailFragment.le(false, setupWifiInfoFragment.de(), SetupWifiInfoFragment.this.le());
                SetupWifiInfoFragment.this.f21043p.re(SetupWifiInfoFragment.this.f21045r);
                return SetupWifiInfoFragment.this.f21043p;
            }
            SetupWifiInfoFragment setupWifiInfoFragment2 = SetupWifiInfoFragment.this;
            setupWifiInfoFragment2.f21044q = WifiInfoDetailFragment.le(true, setupWifiInfoFragment2.fe(), SetupWifiInfoFragment.this.me());
            SetupWifiInfoFragment.this.f21044q.re(SetupWifiInfoFragment.this.f21045r);
            return SetupWifiInfoFragment.this.f21044q;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i11) {
            return "Page " + i11;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public float getPageWidth(int i11) {
            return 0.99f;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccessPoint f21049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AccessPoint f21050b;

        b(AccessPoint accessPoint, AccessPoint accessPoint2) {
            this.f21049a = accessPoint;
            this.f21050b = accessPoint2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SetupWifiInfoFragment.this.f21038f.Uh(this.f21049a);
            SetupWifiInfoFragment.this.f21038f.Uh(this.f21050b);
            ((com.tplink.hellotp.features.setup.smartre.a) SetupWifiInfoFragment.this.f21038f.getPresenter()).o0(this.f21049a, this.f21050b);
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            SetupWifiInfoFragment.this.f21042o = true;
            SetupWifiInfoFragment.this.Sd(1);
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            SetupWifiInfoFragment.this.f21042o = true;
            SetupWifiInfoFragment.this.pe();
        }
    }

    class e implements TextView.OnEditorActionListener {
        e() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return false;
            }
            SetupWifiInfoFragment.this.pe();
            return true;
        }
    }

    private boolean Ld(WifiInfoDetailFragment wifiInfoDetailFragment) {
        if (!TextUtils.isEmpty(wifiInfoDetailFragment.Od().getText().toString())) {
            return true;
        }
        Toast.makeText(getActivity(), p.err_msg_empty_netowrk_name, 1).show();
        if (wifiInfoDetailFragment == this.f21043p) {
            this.f21040i.setCurrentItem(0, true);
        } else {
            this.f21040i.setCurrentItem(1, true);
        }
        return false;
    }

    private boolean Od(WifiInfoDetailFragment wifiInfoDetailFragment) {
        boolean z11;
        String string = wifiInfoDetailFragment.Sd().getText().toString();
        AccessPoint accessPointDe = wifiInfoDetailFragment.de();
        if (accessPointDe.getKeyType() == AccessPointKeyType.WEP) {
            if (string.length() > 27 || string.length() == 5 || string.length() == 13 || string.length() == 10 || string.length() == 26) {
                if (string.length() >= 28) {
                    Toast.makeText(getActivity(), p.error_incorrect_wep_password_type_4_6_ob3, 1).show();
                }
                z11 = true;
            } else {
                Toast.makeText(getActivity(), p.error_incorrect_wep_password_length_4_5_ob3, 1).show();
            }
            z11 = false;
        } else {
            if (accessPointDe.getKeyType() != AccessPointKeyType.NONE && string.length() < 8) {
                Toast.makeText(getActivity(), p.error_incorrect_wpa_password_length_4_4_ob3, 1).show();
                z11 = false;
            }
            z11 = true;
        }
        if (z11) {
            wifiInfoDetailFragment.yd();
        } else {
            if (wifiInfoDetailFragment == this.f21043p) {
                this.f21040i.setCurrentItem(0, true);
            } else {
                this.f21040i.setCurrentItem(1, true);
            }
            wifiInfoDetailFragment.Sd().requestFocus();
            ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(wifiInfoDetailFragment.Sd(), 1);
            wifiInfoDetailFragment.ve();
        }
        return z11;
    }

    private boolean ne() {
        return this.f21042o || this.f21044q.fe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void pe() {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.setup.smartre.SetupWifiInfoFragment.pe():void");
    }

    private void ve() {
        this.f21040i = (ViewPager) this.f21518b.findViewById(i.pager);
        CircleIndicator circleIndicator = (CircleIndicator) this.f21518b.findViewById(i.indicator);
        int iO = circleIndicator.o(3.0f);
        circleIndicator.k(iO, iO, iO, 0, 0, h.circle_indicator_selected, h.circle_indicator_unselected);
        WifiInfoPagerAdapter wifiInfoPagerAdapter = new WifiInfoPagerAdapter(getChildFragmentManager());
        this.f21041k = wifiInfoPagerAdapter;
        this.f21040i.setAdapter(wifiInfoPagerAdapter);
        circleIndicator.setViewPager(this.f21040i);
        this.f21040i.setCurrentItem(0);
        if (je()) {
            this.f21040i.setCurrentItem(1, true);
        }
        this.f21040i.setClipToPadding(false);
        this.f21040i.setPageMargin(circleIndicator.o(16.0f));
        this.f21040i.addOnPageChangeListener(new a());
        Button button = (Button) this.f21518b.findViewById(i.btn_save_device);
        this.f21039g = button;
        button.setOnClickListener(this);
        getActivity().getWindow().setSoftInputMode(18);
    }

    private void xe() {
        r.e("SetupWifiInfoFragment", "show remind 5G setup dialog fragment");
        if (getFragmentManager() == null) {
            return;
        }
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(getActivity());
        builderLc.setPositiveButton(p.remind_5g_btn_extend, new c());
        builderLc.setNegativeButton(p.remind_5g_btn_not_setup, new d());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) getFragmentManager().findFragmentByTag("SetupWifiInfoFragment.TAG_REMIND_FIVE_G_DIALOG");
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.remind_5g_setup_title), "", builderLc);
        }
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        if (alertStyleDialogFragmentGd.isAdded()) {
            try {
                getFragmentManager().beginTransaction().remove(alertStyleDialogFragmentGd).commitNow();
            } catch (IllegalStateException e11) {
                r.b("SetupWifiInfoFragment.TAG_REMIND_FIVE_G_DIALOG", r.d(e11));
                return;
            }
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "SetupWifiInfoFragment.TAG_REMIND_FIVE_G_DIALOG");
    }

    public void Sd(int i11) {
        this.f21040i.setCurrentItem(i11, true);
        ((WifiInfoDetailFragment) this.f21041k.a(i11)).Ed();
    }

    public WifiInfoDetailFragment Wd() {
        return (WifiInfoDetailFragment) this.f21041k.a(0);
    }

    public WifiInfoDetailFragment ce() {
        return (WifiInfoDetailFragment) this.f21041k.a(1);
    }

    public boolean de() {
        if (getArguments() != null) {
            return getArguments().getBoolean("SetupWifiInfoFragmentis5G.ARG_IS_2G_MANUAL");
        }
        return false;
    }

    public boolean fe() {
        if (getArguments() != null) {
            return getArguments().getBoolean("SetupWifiInfoFragmentis5G.ARG_IS_5G_MANUAL");
        }
        return false;
    }

    public boolean je() {
        if (getArguments() != null) {
            return getArguments().getBoolean("SetupWifiInfoFragmentis5G.ARG_IS_From_5G");
        }
        return false;
    }

    public AccessPoint le() {
        if (getArguments() != null) {
            return (AccessPoint) getArguments().getSerializable("SetupWifiInfoFragment.ARG_SELECTED_2G_NETWORK");
        }
        return null;
    }

    public AccessPoint me() {
        if (getArguments() != null) {
            return (AccessPoint) getArguments().getSerializable("SetupWifiInfoFragment.ARG_SELECTED_5G_NETWORK");
        }
        return null;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof SmartREQuickSetupActivity)) {
            throw new IllegalArgumentException("must be SmartREQuickSetupActivity");
        }
        this.f21038f = (SmartREQuickSetupActivity) activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.btn_save_device) {
            pe();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_wifi_info, viewGroup, false);
        ve();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Yc(this.f21518b);
    }

    public void re(AccessPoint accessPoint, AccessPoint accessPoint2, boolean z11, boolean z12) {
        Yc(this.f21518b);
        if (accessPoint != null && z11) {
            zd0.a.s(getActivity()).G0(accessPoint.getSsid(), accessPoint.getPassword());
        }
        if (accessPoint2 == null || !z12) {
            return;
        }
        zd0.a.s(getActivity()).H0(accessPoint2.getSsid(), accessPoint2.getPassword());
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (i11 == 1) {
                SetupWifiInfoFragment.this.f21042o = true;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
