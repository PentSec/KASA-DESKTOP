package com.tplink.hellotp.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SetupProgressFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21496g;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_progress, viewGroup, false);
        if (!TextUtils.isEmpty(this.f21495f)) {
            ((TextView) this.f21518b.findViewById(i.connecting_title)).setText(this.f21495f);
        }
        if (!TextUtils.isEmpty(this.f21496g)) {
            ((TextView) this.f21518b.findViewById(i.connecting_text)).setText(this.f21496g);
        }
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        r.a("SetupProgressFragment", "on resume");
        super.onResume();
    }

    public void td(String str) {
        this.f21496g = str;
    }

    public void ud(String str) {
        this.f21495f = str;
    }
}
