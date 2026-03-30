package com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.SmartRouter;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRGuestWifiPasswordFragment extends TPFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Toolbar f17427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bh.c f17428g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f17429i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AccessPointKeyType f17430k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView.OnEditorActionListener f17431o = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRGuestWifiPasswordFragment.this.f17428g != null) {
                SRGuestWifiPasswordFragment.this.f17428g.m();
            }
        }
    }

    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 == 6) {
                SRGuestWifiPasswordFragment sRGuestWifiPasswordFragment = SRGuestWifiPasswordFragment.this;
                if (sRGuestWifiPasswordFragment.Ed(sRGuestWifiPasswordFragment.f17429i.getText().toString(), SRGuestWifiPasswordFragment.this.f17430k)) {
                    SRGuestWifiPasswordFragment.this.Od();
                    return true;
                }
            }
            return false;
        }
    }

    private void Dd() {
        SmartRouter smartRouter = (SmartRouter) zd0.c.i().b();
        this.f17430k = smartRouter.getGuestAccessPoint2g().getKeyType();
        this.f17429i.setText(smartRouter.getGuestAccessPoint2g().getPassword());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ed(String str, AccessPointKeyType accessPointKeyType) {
        if (accessPointKeyType == AccessPointKeyType.WEP) {
            if (str.length() != 5 && str.length() != 13 && str.length() != 10 && str.length() != 26) {
                Toast.makeText(getActivity(), p.error_incorrect_wep_password_length_4_5_ob3, 1).show();
                return false;
            }
        } else if (accessPointKeyType != AccessPointKeyType.NONE && (str.length() < 8 || str.length() > 64)) {
            Toast.makeText(getActivity(), p.error_incorrect_wpa_password_length_4_4_ob3, 1).show();
            return false;
        }
        return true;
    }

    public static SRGuestWifiPasswordFragment Gd() {
        return new SRGuestWifiPasswordFragment();
    }

    private void Ld(View view) {
        if (((CheckBox) view).isChecked()) {
            this.f17429i.setInputType(BR.moveListener);
        } else {
            this.f17429i.setInputType(BR.location);
        }
        EditText editText = this.f17429i;
        editText.setSelection(editText.getText().length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od() {
        bh.c cVar = this.f17428g;
        if (cVar != null) {
            cVar.k3(this.f17429i.getText().toString());
        }
    }

    private void Sd() {
        Toolbar toolbar = this.f17427f;
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.icon_back);
            this.f17427f.setTitle(p.change_guest_password_title);
            this.f17427f.setNavigationOnClickListener(new a());
        }
    }

    private void initView() {
        this.f17427f = (Toolbar) this.f21518b.findViewById(i.toolbar);
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        this.f17429i = editText;
        editText.setOnEditorActionListener(this.f17431o);
        this.f21518b.findViewById(i.password_show_view).setOnClickListener(this);
        this.f21518b.findViewById(i.next_button).setOnClickListener(this);
        Sd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof bh.c) {
            this.f17428g = (bh.c) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.password_show_view) {
            Ld(view);
        } else if (id2 == i.next_button && Ed(this.f17429i.getText().toString(), this.f17430k)) {
            Od();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_guest_password, viewGroup, false);
        initView();
        Dd();
        return this.f21518b;
    }
}
