package com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.SmartRouter;
import com.tplink.hellotp.ui.e;
import com.tplink.hellotp.ui.g;
import com.tplinkra.iot.devices.router.impl.PasswordChangeFrequency;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRGuestWifiUpdatePeriodFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Toolbar f17452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bh.c f17453g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f17454i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PasswordChangeFrequency f17455k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17456o = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRGuestWifiUpdatePeriodFragment.this.f17453g != null) {
                SRGuestWifiUpdatePeriodFragment.this.f17453g.m();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRGuestWifiUpdatePeriodFragment.this.f17453g != null) {
                SRGuestWifiUpdatePeriodFragment.this.f17453g.n3(SRGuestWifiUpdatePeriodFragment.this.f17455k);
            }
        }
    }

    class c extends e {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int iC = SRGuestWifiUpdatePeriodFragment.this.f17454i.c();
            if (iC == i.radio_daily) {
                SRGuestWifiUpdatePeriodFragment.this.f17455k = PasswordChangeFrequency.DAILY;
            } else if (iC == i.radio_weekly) {
                SRGuestWifiUpdatePeriodFragment.this.f17455k = PasswordChangeFrequency.WEEKLY;
            } else if (iC == i.radio_monthly) {
                SRGuestWifiUpdatePeriodFragment.this.f17455k = PasswordChangeFrequency.MONTHLY;
            } else {
                SRGuestWifiUpdatePeriodFragment.this.f17455k = PasswordChangeFrequency.DAILY;
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17460a;

        static {
            int[] iArr = new int[PasswordChangeFrequency.values().length];
            f17460a = iArr;
            try {
                iArr[PasswordChangeFrequency.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17460a[PasswordChangeFrequency.WEEKLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17460a[PasswordChangeFrequency.MONTHLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private int Cd(PasswordChangeFrequency passwordChangeFrequency) {
        int i11 = d.f17460a[passwordChangeFrequency.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i.radio_daily : i.radio_monthly : i.radio_weekly : i.radio_daily;
    }

    private void Dd() {
        this.f17454i.f(this.f21518b.findViewById(i.radioGroup), Cd(((SmartRouter) zd0.c.i().b()).getGuestAccessPoint2g().getPasswordChangeFrequency()));
    }

    public static SRGuestWifiUpdatePeriodFragment Ed() {
        return new SRGuestWifiUpdatePeriodFragment();
    }

    private void Gd() {
        Toolbar toolbar = this.f17452f;
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.icon_back);
            this.f17452f.setTitle(p.update_period_title);
            this.f17452f.setNavigationOnClickListener(new a());
        }
    }

    private void initView() {
        g gVar = new g(this.f21518b, i.radio_daily, i.radio_weekly, i.radio_monthly);
        this.f17454i = gVar;
        gVar.d(this.f17456o);
        this.f21518b.findViewById(i.next_button).setOnClickListener(new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof bh.c) {
            this.f17453g = (bh.c) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_guest_password_update_period, viewGroup, false);
        this.f21518b = viewInflate;
        this.f17452f = (Toolbar) viewInflate.findViewById(i.toolbar);
        initView();
        Dd();
        Gd();
        return this.f21518b;
    }
}
