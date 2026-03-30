package com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork.ui.WifiPasswordInputView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AutoJoinNetworkFragment extends AbstractMvpFragment<al.b, al.a> implements al.b, yk.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f19827x = "AutoJoinNetworkFragment";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f19828y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f19829z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private yk.c f19830i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AccessPoint f19831k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WifiPasswordInputView f19832o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ButtonWithProgress f19833p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c f19834q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceContext f19835r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AddDeviceViewType f19836s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f19837v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextWatcher f19838w = new d();

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AutoJoinNetworkFragment autoJoinNetworkFragment = AutoJoinNetworkFragment.this;
            autoJoinNetworkFragment.Yc(((TPFragment) autoJoinNetworkFragment).f21518b);
            AutoJoinNetworkFragment.this.getActivity().onBackPressed();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AutoJoinNetworkFragment.this.f19832o.g()) {
                if (!td0.b.u(AutoJoinNetworkFragment.this.f19836s) && !AutoJoinNetworkFragment.this.f19830i.z9() && !i.u().c().L()) {
                    AutoJoinNetworkFragment.this.f19830i.g5();
                    return;
                }
                AutoJoinNetworkFragment.this.pb(false);
                AutoJoinNetworkFragment.this.f19833p.c(true);
                AutoJoinNetworkFragment.this.f19831k.setPassword(AutoJoinNetworkFragment.this.f19832o.getEtPassword());
                AutoJoinNetworkFragment.this.f19834q.d(AutoJoinNetworkFragment.this.f19835r);
                AutoJoinNetworkFragment.this.getPresenter().e2(AutoJoinNetworkFragment.this.f19835r, AutoJoinNetworkFragment.this.f19831k);
                AutoJoinNetworkFragment autoJoinNetworkFragment = AutoJoinNetworkFragment.this;
                autoJoinNetworkFragment.Yc(((TPFragment) autoJoinNetworkFragment).f21518b);
            }
        }
    }

    static {
        String simpleName = AutoJoinNetworkFragment.class.getSimpleName();
        f19828y = simpleName + ".TAG_PROGRESS_DIALOG";
        f19829z = simpleName + ".EXTRA_ACCESS_POINT";
    }

    private void ne() {
        if (getArguments() == null || !getArguments().containsKey(f19829z)) {
            return;
        }
        this.f19831k = (AccessPoint) getArguments().getSerializable(f19829z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pb(boolean z11) {
        if (z11) {
            ln.b.g((AppCompatActivity) getActivity(), f19828y);
        } else {
            ln.b.b((AppCompatActivity) getActivity(), f19828y);
        }
    }

    public static AutoJoinNetworkFragment pe(Bundle bundle) {
        AutoJoinNetworkFragment autoJoinNetworkFragment = new AutoJoinNetworkFragment();
        autoJoinNetworkFragment.setArguments(bundle);
        return autoJoinNetworkFragment;
    }

    @Override // al.b
    public void Sb(boolean z11) {
        pb(true);
        if (z11) {
            this.f19830i.h4(this.f19831k);
        } else {
            this.f19833p.b();
            Toast.makeText(getContext(), getString(p.request_failed_dialog_message), 1).show();
        }
    }

    @Override // yk.d
    public void Xb(yk.c cVar) {
        this.f19830i = cVar;
    }

    @Override // yk.d
    public String f() {
        return f19827x;
    }

    public void le() {
        ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: me, reason: merged with bridge method [inline-methods] */
    public al.a i1() {
        UserContext userContextO = td0.c.o(zd0.a.t(this.f21517a));
        if (td0.b.J(this.f19835r)) {
            ((UserContextImpl) userContextO).setEmail("kasa@tp-link.net");
        }
        return new al.c(userContextO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof yk.c) {
            yk.c cVar = (yk.c) activity;
            this.f19830i = cVar;
            this.f19835r = cVar.getDeviceContext();
            this.f19836s = this.f19830i.e0();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_auto_join_network, viewGroup, false);
        ne();
        this.f21518b.setOnTouchListener(new a());
        this.f19834q = new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c(zd0.a.t(this.f21517a));
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f19833p.getWindowToken(), 0);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        WifiPasswordInputView wifiPasswordInputView = (WifiPasswordInputView) view.findViewById(u7.i.layout_password_auto_join);
        this.f19832o = wifiPasswordInputView;
        wifiPasswordInputView.setAccessPoint(this.f19831k);
        this.f19832o.setExternalOnClickListener(this.f19837v);
        this.f19832o.f();
        this.f19832o.d(this.f19838w);
        AccessPoint accessPoint = this.f19831k;
        if (accessPoint != null && TextUtils.isEmpty(accessPoint.getPassword())) {
            le();
        }
        TextView textView = (TextView) view.findViewById(u7.i.tv_ssid);
        AccessPoint accessPoint2 = this.f19831k;
        if (accessPoint2 != null) {
            textView.setText(accessPoint2.getSsid());
        }
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(u7.i.button_join);
        this.f19833p = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this.f19837v);
        AccessPoint accessPoint3 = this.f19831k;
        if (accessPoint3 == null || TextUtils.isEmpty(accessPoint3.getPassword())) {
            this.f19833p.setEnabled(false);
        }
        view.findViewById(u7.i.image_nav_back).setOnClickListener(new b());
    }

    class d implements TextWatcher {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoJoinNetworkFragment.this.f19833p.setEnabled(editable.length() > 0);
            AutoJoinNetworkFragment.this.f19832o.e();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
