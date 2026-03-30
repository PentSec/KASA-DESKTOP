package com.tplink.hellotp.fragment;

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
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import u7.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetupSelectNetworkFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21497f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21498g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f21499i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private APInfo f21500k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WirelessBand f21501o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private e f21502p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupSelectNetworkFragment.this.Cd();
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
            SetupSelectNetworkFragment.this.Cd();
            return true;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupSelectNetworkFragment.this.Dd(view);
        }
    }

    class d extends ClickableSpan {
        d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            SetupSelectNetworkFragment.this.f21502p.J7();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
        }
    }

    public interface e {
        void J7();

        void Sd(APInfo aPInfo, WirelessBand wirelessBand);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        if (yd()) {
            Yc(this.f21518b);
            this.f21500k.setPassphrase(((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString());
            this.f21502p.Sd(this.f21500k, this.f21501o);
        }
    }

    private void Wd() {
        String str;
        String strOptString;
        String strOptString2;
        if (!TextUtils.isEmpty(this.f21497f)) {
            ((TextView) this.f21518b.findViewById(i.title)).setText(this.f21497f);
        }
        if (!TextUtils.isEmpty(this.f21498g)) {
            ((TextView) this.f21518b.findViewById(i.desc)).setText(this.f21498g);
        }
        if (!TextUtils.isEmpty(this.f21499i)) {
            ((TextView) this.f21518b.findViewById(i.warning)).setText(this.f21499i);
        }
        ((Button) this.f21518b.findViewById(i.continue_button)).setOnClickListener(new a());
        APInfo aPInfo = this.f21500k;
        if (aPInfo != null && !TextUtils.isEmpty(aPInfo.getSSID())) {
            ((TextView) this.f21518b.findViewById(i.ssid)).setText(this.f21500k.getSSID());
        }
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        editText.setOnEditorActionListener(new b());
        org.json.b currentDevice = this.f21517a.l().getCurrentDevice();
        CheckBox checkBox = (CheckBox) this.f21518b.findViewById(i.password_save_checkbox);
        checkBox.setChecked(true);
        String str2 = "";
        if (currentDevice != null) {
            if (this.f21501o == WirelessBand.BAND_2G) {
                strOptString = currentDevice.optString("KEY_RE_SSID_2G", "");
                strOptString2 = currentDevice.optString("KEY_RE_PASSPHRASE_2G", "");
            } else {
                strOptString = currentDevice.optString("KEY_RE_SSID_5G", "");
                strOptString2 = currentDevice.optString("KEY_RE_PASSPHRASE_5G", "");
            }
            str = strOptString2;
            str2 = strOptString;
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && str2.equals(this.f21500k.getSSID())) {
            editText.setText(str);
            checkBox.setChecked(true);
        }
        ((CheckBox) this.f21518b.findViewById(i.password_show_view)).setOnClickListener(new c());
        String string = getString(p.join_network_I_would_like_to_use_a);
        String string2 = getString(p.join_network_different_network);
        String str3 = String.format(string, string2);
        int iIndexOf = str3.indexOf(string2);
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new d(), iIndexOf, string2.length() + iIndexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(f.dark_blue)), iIndexOf, string2.length() + iIndexOf, 0);
        TextView textView = (TextView) this.f21518b.findViewById(i.change_network_link);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(getResources().getColor(f.warm_grey_20));
        getActivity().getWindow().setSoftInputMode(16);
    }

    private void ce(int i11) {
        Toast.makeText(getActivity(), i11, 0).show();
    }

    private boolean yd() {
        if (this.f21500k == null) {
            return false;
        }
        String string = ((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString();
        Ad();
        if (this.f21500k.getEncryption() == EncryptionCrypto.WEP) {
            if (string.length() > 27) {
                ce(p.error_incorrect_wep_password_type_4_6_ob3);
                return false;
            }
            if (string.length() != 5 && string.length() != 13 && string.length() != 10 && string.length() != 26) {
                ce(p.error_incorrect_wep_password_length_4_5_ob3);
                return false;
            }
        } else if (this.f21500k.getSecurity() != WirelessSecurity.NONE && (string.length() < 8 || string.length() > 64)) {
            ce(p.error_incorrect_wpa_password_length_4_4_ob3);
            return false;
        }
        return true;
    }

    public void Dd(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    public void Ed(WirelessBand wirelessBand) {
        this.f21501o = wirelessBand;
    }

    public void Gd(String str) {
        this.f21498g = str;
    }

    public void Ld(APInfo aPInfo) {
        this.f21500k = aPInfo;
    }

    public void Od(String str) {
        this.f21497f = str;
    }

    public void Sd(String str) {
        this.f21499i = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21502p = (e) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_select_network, viewGroup, false);
        Wd();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        r.a("SetupSelectNetworkFragment", "on resume");
        super.onResume();
    }

    private void Ad() {
    }
}
