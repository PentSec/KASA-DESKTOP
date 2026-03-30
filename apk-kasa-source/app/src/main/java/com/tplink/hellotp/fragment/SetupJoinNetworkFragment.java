package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.content.Intent;
import android.net.wifi.ScanResult;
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
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import org.json.JSONException;
import u7.i;
import u7.j;
import u7.p;
import x7.f;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class SetupJoinNetworkFragment extends TPFragment implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private APInfo f21455f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WirelessBand f21456g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e f21457i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupJoinNetworkFragment.this.Ad();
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
            SetupJoinNetworkFragment.this.Ad();
            return true;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupJoinNetworkFragment.this.Cd(view);
        }
    }

    class d extends ClickableSpan {
        d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            SetupJoinNetworkFragment.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
        }
    }

    public interface e {
        void v5(APInfo aPInfo, WirelessBand wirelessBand);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ad() {
        if (yd()) {
            Yc(this.f21518b);
            CheckBox checkBox = (CheckBox) this.f21518b.findViewById(i.password_save_checkbox);
            org.json.b bVar = this.f21517a.l().f21718s;
            String string = ((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString();
            if (checkBox.isChecked()) {
                try {
                    if (this.f21456g == WirelessBand.BAND_2G) {
                        bVar.put("KEY_RE_SSID_2G", this.f21455f.getSSID());
                        bVar.put("KEY_RE_PASSPHRASE_2G", string);
                    } else {
                        bVar.put("KEY_RE_SSID_5G", this.f21455f.getSSID());
                        bVar.put("KEY_RE_PASSPHRASE_5G", string);
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                zd0.a.s(getActivity()).G0(this.f21455f.getSSID(), string);
            } else {
                try {
                    if (this.f21456g == WirelessBand.BAND_2G) {
                        bVar.put("KEY_RE_PASSPHRASE_2G", "");
                    } else {
                        bVar.put("KEY_RE_PASSPHRASE_5G", "");
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
            this.f21455f.setPassphrase(string);
            this.f21457i.v5(this.f21455f, this.f21456g);
        }
    }

    private void Dd() {
        ((TPActivity) getActivity()).getSupportActionBar().hide();
        ((Button) this.f21518b.findViewById(i.continue_button)).setOnClickListener(new a());
        ((EditText) this.f21518b.findViewById(i.password_edit)).setOnEditorActionListener(new b());
        ud();
        ((CheckBox) this.f21518b.findViewById(i.password_show_view)).setOnClickListener(new c());
        String string = getString(p.join_network_I_would_like_to_use_a);
        String string2 = getString(p.join_network_different_network);
        String str = String.format(string, string2);
        int iIndexOf = str.indexOf(string2);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new d(), iIndexOf, string2.length() + iIndexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(u7.f.dark_blue)), iIndexOf, string2.length() + iIndexOf, 0);
        TextView textView = (TextView) this.f21518b.findViewById(i.change_network_link);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(getResources().getColor(u7.f.warm_grey_20));
    }

    private void Ed(int i11) {
        new o8.a((TextView) this.f21518b.findViewById(i.error_message), getActivity()).e(i11);
    }

    private void Gd() {
        String strV = l.x().v(getActivity());
        if (TextUtils.isEmpty(strV)) {
            this.f21455f = new APInfo();
            return;
        }
        ScanResult scanResultZ = l.x().z(getActivity(), strV);
        if (scanResultZ == null) {
            this.f21455f = new APInfo();
            return;
        }
        APInfo aPInfoS = l.x().s(scanResultZ);
        this.f21455f = aPInfoS;
        if (TextUtils.isEmpty(aPInfoS.getSSID())) {
            String strW = l.x().w(getActivity());
            if (!TextUtils.isEmpty(strW)) {
                this.f21455f.setSSID(strW);
            }
        }
        ((TextView) this.f21518b.findViewById(i.ssid)).setText(this.f21455f.getSSID());
    }

    private void ud() {
        String strOptString;
        String strOptString2;
        org.json.b bVar = this.f21517a.l().f21718s;
        CheckBox checkBox = (CheckBox) this.f21518b.findViewById(i.password_save_checkbox);
        checkBox.setChecked(false);
        if (bVar != null) {
            if (this.f21456g == WirelessBand.BAND_2G) {
                strOptString = bVar.optString("KEY_RE_SSID_2G", "");
                strOptString2 = bVar.optString("KEY_RE_PASSPHRASE_2G", "");
            } else {
                strOptString = bVar.optString("KEY_RE_SSID_5G", "");
                strOptString2 = bVar.optString("KEY_RE_PASSPHRASE_5G", "");
            }
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                if (strOptString.equals(this.f21455f.getSSID())) {
                    checkBox.setChecked(true);
                    ((EditText) this.f21518b.findViewById(i.password_edit)).setText(strOptString2);
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(zd0.a.t(this.f21517a).R())) {
                ((EditText) this.f21518b.findViewById(i.password_edit)).setText("");
                return;
            }
            String strX = zd0.a.t(this.f21517a).x();
            String strR = zd0.a.t(this.f21517a).R();
            if (TextUtils.isEmpty(strR)) {
                return;
            }
            if (!strX.equals(this.f21455f.getSSID())) {
                ((EditText) this.f21518b.findViewById(i.password_edit)).setText("");
            } else {
                checkBox.setChecked(true);
                ((EditText) this.f21518b.findViewById(i.password_edit)).setText(strR);
            }
        }
    }

    private boolean yd() {
        if (this.f21455f == null) {
            return false;
        }
        String string = ((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString();
        if (this.f21455f.getEncryption() == EncryptionCrypto.WEP) {
            if (string.length() > 27) {
                Ed(p.error_incorrect_wep_password_type_4_6_ob3);
                return false;
            }
            if (string.length() != 5 && string.length() != 13 && string.length() != 10 && string.length() != 26) {
                Ed(p.error_incorrect_wep_password_length_4_5_ob3);
                return false;
            }
        } else if (this.f21455f.getSecurity() != WirelessSecurity.NONE && string.length() < 8) {
            Ed(p.error_incorrect_wpa_password_length_4_4_ob3);
            return false;
        }
        return true;
    }

    public void Cd(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21457i = (e) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_join_network, viewGroup, false);
        Gd();
        Dd();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        r.a("SetupJoinNetworkFragment", "on resume");
        super.onResume();
        Gd();
        ud();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        l.x().g(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        l.x().S(this);
    }

    @Override // x7.f
    public void y3(String str) {
        if (str == "Connected") {
            Gd();
        }
    }

    @Override // x7.f
    public void Rf(String str) {
    }
}
