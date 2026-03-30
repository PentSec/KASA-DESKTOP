package com.tplink.hellotp.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f21350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21351g;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f21351g = getArguments().getString("ARG_STATUS");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_progress, viewGroup, false);
        this.f21350f = viewInflate;
        ((TextView) viewInflate.findViewById(i.status)).setText(this.f21351g);
        return this.f21350f;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21350f = null;
    }
}
