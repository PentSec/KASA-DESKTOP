package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.setup.b;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import u7.j;
import x7.i;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class SmartRouterManualConnectFragment extends TPFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f21029i = "SmartRouterManualConnectFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21030f = f21029i + ".TAG_ROUTER_ALREADY_CONFIGURED_DIALOG";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f21031g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartRouterManualConnectFragment.this.f21031g != null) {
                if (SmartRouterManualConnectFragment.this.Ad()) {
                    SmartRouterManualConnectFragment.this.f21031g.onConnected();
                } else {
                    SmartRouterManualConnectFragment.this.Cd();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ad() {
        if (this.f21517a == null) {
            return false;
        }
        l lVarX = l.x();
        if (TextUtils.isEmpty(lVarX.w(getActivity()))) {
            return false;
        }
        String strW = lVarX.w(getActivity());
        return strW.startsWith("TP-LINK_") && (strW.length() == 12 || strW.length() == 15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        SRAlreadyConfiguredDialog sRAlreadyConfiguredDialog = (SRAlreadyConfiguredDialog) childFragmentManager.findFragmentByTag(this.f21030f);
        if (sRAlreadyConfiguredDialog == null) {
            sRAlreadyConfiguredDialog = new SRAlreadyConfiguredDialog();
            sRAlreadyConfiguredDialog.setCancelable(false);
        }
        try {
            sRAlreadyConfiguredDialog.show(childFragmentManager, this.f21030f);
        } catch (Exception e11) {
            r.c(f21029i, "failed to show dialog", e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = i.u();
        if (!(activity instanceof b)) {
            throw new IllegalArgumentException("Must implement IManualConnectListener");
        }
        this.f21031g = (b) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_manaul_connect, viewGroup, false);
        this.f21518b = viewInflate;
        viewInflate.findViewById(u7.i.connected_button).setOnClickListener(new a());
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f21031g == null || !Ad()) {
            return;
        }
        this.f21031g.onConnected();
    }
}
