package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class WifiDisabledFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f21532f;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            WifiDisabledFragment.this.ud(z11);
            WifiDisabledFragment.this.yd(z11);
        }
    }

    public interface b {
        void a(boolean z11);
    }

    private void Ad() {
        SwitchCompat switchCompat = (SwitchCompat) this.f21518b.findViewById(i.wifi_switch);
        switchCompat.setChecked(false);
        switchCompat.setOnCheckedChangeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud(boolean z11) {
        this.f21517a.q().n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21532f = (b) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_wifi_disabled, viewGroup, false);
        this.f21518b = viewInflate;
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21532f = null;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ad();
    }

    public void yd(boolean z11) {
        this.f21532f.a(z11);
    }
}
