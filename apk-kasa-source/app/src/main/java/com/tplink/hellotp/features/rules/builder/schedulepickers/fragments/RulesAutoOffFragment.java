package com.tplink.hellotp.features.rules.builder.schedulepickers.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.AutoOffDeviceView;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.TimerMinutesPickerView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RulesAutoOffFragment extends TPFragment implements tn.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AutoOffDeviceView f20367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TimerMinutesPickerView f20368g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ButtonWithProgressView f20369i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20370k = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f20371o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    c f20372p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RulesAutoOffFragment rulesAutoOffFragment = RulesAutoOffFragment.this;
            rulesAutoOffFragment.f20370k = rulesAutoOffFragment.f20368g.getMins();
            RulesAutoOffFragment rulesAutoOffFragment2 = RulesAutoOffFragment.this;
            rulesAutoOffFragment2.f20372p.ah(rulesAutoOffFragment2.f20370k);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RulesAutoOffFragment.this.getActivity() == null || !((TPFragment) RulesAutoOffFragment.this).f21519c) {
                return;
            }
            RulesAutoOffFragment.this.getActivity().finish();
        }
    }

    public interface c {
        void ah(int i11);
    }

    private void Cd() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        if (arguments.containsKey("EXTRA_DEVICE_ID")) {
            this.f20371o = arguments.getString("EXTRA_DEVICE_ID");
        }
        if (arguments.containsKey("EXTRA_AUTO_OFF_MIN")) {
            this.f20370k = arguments.getInt("EXTRA_AUTO_OFF_MIN");
        }
    }

    public static RulesAutoOffFragment Dd(String str) {
        RulesAutoOffFragment rulesAutoOffFragment = new RulesAutoOffFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_DEVICE_ID", str);
        rulesAutoOffFragment.setArguments(bundle);
        return rulesAutoOffFragment;
    }

    public static RulesAutoOffFragment Ed(String str, int i11) {
        RulesAutoOffFragment rulesAutoOffFragment = new RulesAutoOffFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_DEVICE_ID", str);
        bundle.putInt("EXTRA_AUTO_OFF_MIN", i11);
        rulesAutoOffFragment.setArguments(bundle);
        return rulesAutoOffFragment;
    }

    private void Gd() {
        Toolbar toolbar = (Toolbar) this.f21518b.findViewById(i.toolbar);
        if (toolbar != null) {
            ((TextView) this.f21518b.findViewById(i.tool_bar_title)).setText(p.set_auto_off_title);
            toolbar.setNavigationIcon(h.close);
            toolbar.setNavigationOnClickListener(new b());
        }
    }

    private void Ld() {
        if (this.f21517a.c().z(this.f20371o) != null) {
            this.f20367f.a(this.f21517a.c().z(this.f20371o));
        }
        this.f20368g.c(this.f20370k);
        this.f20369i.setOnClickListener(new a());
    }

    @Override // tn.a
    public int K() {
        return i.save_button;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof c)) {
            throw new IllegalArgumentException("Activity need to implement IRulesAutoOffFragment");
        }
        this.f20372p = (c) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_device_auto_off, viewGroup, false);
        this.f21518b = viewInflate;
        this.f20367f = (AutoOffDeviceView) viewInflate.findViewById(i.device_view);
        this.f20368g = (TimerMinutesPickerView) this.f21518b.findViewById(i.mins_picker);
        this.f20369i = (ButtonWithProgressView) this.f21518b.findViewById(i.save_button);
        Cd();
        Gd();
        Ld();
        return this.f21518b;
    }
}
