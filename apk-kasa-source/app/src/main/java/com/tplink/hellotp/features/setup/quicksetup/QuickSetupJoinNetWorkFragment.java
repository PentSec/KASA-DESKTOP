package com.tplink.hellotp.features.setup.quicksetup;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import gm.g;
import gm.h;
import gm.i;
import gm.j;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class QuickSetupJoinNetWorkFragment extends AbstractMvpFragment<i, h> implements i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f20902i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private zd0.c f20903k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPScanResult f20904o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g f20905p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickSetupJoinNetWorkFragment.this.Od();
        }
    }

    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return false;
            }
            QuickSetupJoinNetWorkFragment.this.Od();
            return true;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickSetupJoinNetWorkFragment.this.Sd(view);
        }
    }

    class d extends ClickableSpan {
        d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            QuickSetupJoinNetWorkFragment.this.f20905p.h();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
        }
    }

    private boolean Ed() {
        if (this.f20904o == null) {
            return false;
        }
        String string = ((EditText) this.f21518b.findViewById(u7.i.password_edit)).getText().toString();
        if (this.f20904o.getKeyType() == 1) {
            if (string.length() != 5 && string.length() != 13 && string.length() != 10 && string.length() != 26) {
                Toast.makeText(getActivity(), p.error_incorrect_wep_password_length_4_5_ob3, 1).show();
                return false;
            }
        } else if (this.f20904o.getKeyType() != 0 && string.length() < 8) {
            Toast.makeText(getActivity(), p.error_incorrect_wpa_password_length_4_4_ob3, 1).show();
            return false;
        }
        return true;
    }

    private void Ld() {
        this.f20903k = zd0.c.i();
        if (getArguments() != null) {
            this.f20904o = (TPScanResult) getArguments().getSerializable("QuickSetupJoinNetWorkFragment.ARGS_SCAN_RESULT");
        }
        if (getActivity() instanceof g) {
            this.f20902i = ((g) getActivity()).getDeviceContext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od() {
        TPScanResult tPScanResult = this.f20904o;
        String ssid = tPScanResult != null ? tPScanResult.getSSID() : "";
        zd0.a aVarS = zd0.a.s(getActivity());
        View view = this.f21518b;
        int i11 = u7.i.password_edit;
        aVarS.G0(ssid, ((EditText) view.findViewById(i11)).getText().toString());
        if (Ed()) {
            Yc(this.f21518b);
            getPresenter().U(this.f20904o, ((EditText) this.f21518b.findViewById(i11)).getText().toString());
            qd(getString(p.setting_your_network), "QuickSetupJoinNetWorkFragment.TAG_PROGRESS_DIALOG");
            DeviceContext deviceContext = this.f20902i;
            if (deviceContext == null || deviceContext.getDeviceState() == null) {
                return;
            }
            this.f20902i.getDeviceState().setIgnoreConnectionUnavailableTracking(Boolean.TRUE);
        }
    }

    private void Wd() {
        ((Button) this.f21518b.findViewById(u7.i.continue_button)).setOnClickListener(new a());
        if (this.f20904o != null) {
            ((TextView) this.f21518b.findViewById(u7.i.ssid)).setText(this.f20904o.getSSID());
        }
        EditText editText = (EditText) this.f21518b.findViewById(u7.i.password_edit);
        editText.setOnEditorActionListener(new b());
        String strR = zd0.a.s(getActivity()).R();
        String strX = zd0.a.s(getActivity()).x();
        if (!TextUtils.isEmpty(strR) && this.f20904o != null && !TextUtils.isEmpty(strX) && this.f20904o.getSSID().equals(strX)) {
            editText.setText(strR);
        }
        ((CheckBox) this.f21518b.findViewById(u7.i.password_show_view)).setOnClickListener(new c());
        ((CheckBox) this.f21518b.findViewById(u7.i.password_save_checkbox)).setChecked(true);
        TPScanResult tPScanResult = this.f20904o;
        if (tPScanResult == null || tPScanResult.getKeyType() != 0) {
            this.f21518b.findViewById(u7.i.password_layout).setVisibility(0);
            this.f21518b.findViewById(u7.i.save_password_view).setVisibility(0);
        } else {
            this.f21518b.findViewById(u7.i.password_layout).setVisibility(8);
            this.f21518b.findViewById(u7.i.save_password_view).setVisibility(8);
        }
        String string = getString(p.join_network_I_would_like_to_use_a);
        String string2 = getString(p.join_network_different_network);
        String str = String.format(string, string2);
        int iIndexOf = str.indexOf(string2);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new d(), iIndexOf, string2.length() + iIndexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(f.dark_blue)), iIndexOf, string2.length() + iIndexOf, 0);
        TextView textView = (TextView) this.f21518b.findViewById(u7.i.change_network_link);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(getResources().getColor(f.warm_grey_20));
        DeviceContext deviceContext = this.f20902i;
        if (deviceContext != null && deviceContext.getDeviceType().equalsIgnoreCase(DeviceRegistry.IOT_CAMERA)) {
            ((TextView) this.f21518b.findViewById(u7.i.tv_tip2)).setText(getString(p.move_your_router_highlight, DeviceType.IP_CAMERA.getDisplayString(getContext())));
        }
        getActivity().getWindow().setSoftInputMode(16);
    }

    @Override // gm.i
    public void G8() {
        Rc("QuickSetupJoinNetWorkFragment.TAG_PROGRESS_DIALOG");
        this.f20905p.a(this.f20904o, ((EditText) this.f21518b.findViewById(u7.i.password_edit)).getText().toString());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public h i1() {
        return new j(zd0.a.r(), this.f20905p.getDeviceContext());
    }

    public void Sd(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(u7.i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof g)) {
            throw new IllegalArgumentException("must implement QuickSetupInterface");
        }
        this.f20905p = (g) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(u7.j.fragment_sp_setup_join_network, viewGroup, false);
        Ld();
        Wd();
        return this.f21518b;
    }
}
