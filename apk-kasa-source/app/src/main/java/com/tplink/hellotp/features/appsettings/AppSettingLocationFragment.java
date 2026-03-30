package com.tplink.hellotp.features.appsettings;

import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.authentication.model.Location;
import ha.c;
import u7.j;
import u7.p;
import vm.i;

/* JADX INFO: loaded from: classes3.dex */
public class AppSettingLocationFragment extends AbstractMvpFragment<ha.b, ha.a> implements ha.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f12132i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f12133k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ButtonWithProgressView f12134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View.OnClickListener f12135p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView.OnEditorActionListener f12136q = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strA = i.a(AppSettingLocationFragment.this.f12132i.getText().toString().trim());
            String strTrim = AppSettingLocationFragment.this.f12133k.getText().toString().trim();
            int iL0 = ((ha.a) ((AbstractMvpFragment) AppSettingLocationFragment.this).f22611g).l0(strA, strTrim);
            if (iL0 != 0) {
                AppSettingLocationFragment.this.Cd(iL0);
                return;
            }
            AppSettingLocationFragment appSettingLocationFragment = AppSettingLocationFragment.this;
            appSettingLocationFragment.Yc(((TPFragment) appSettingLocationFragment).f21518b);
            AppSettingLocationFragment.this.f12134o.c();
            Log.i("lat", strA);
            ((ha.a) ((AbstractMvpFragment) AppSettingLocationFragment.this).f22611g).w7(strA, strTrim);
        }
    }

    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            int iL0 = ((ha.a) ((AbstractMvpFragment) AppSettingLocationFragment.this).f22611g).l0(AppSettingLocationFragment.this.f12132i.getText().toString().trim(), AppSettingLocationFragment.this.f12133k.getText().toString().trim());
            if (iL0 != 0) {
                AppSettingLocationFragment.this.Cd(iL0);
                return true;
            }
            AppSettingLocationFragment appSettingLocationFragment = AppSettingLocationFragment.this;
            appSettingLocationFragment.Yc(((TPFragment) appSettingLocationFragment).f21518b);
            AppSettingLocationFragment.this.f12134o.c();
            ((ha.a) ((AbstractMvpFragment) AppSettingLocationFragment.this).f22611g).w7(AppSettingLocationFragment.this.f12132i.getText().toString().trim(), AppSettingLocationFragment.this.f12133k.getText().toString().trim());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd(int i11) {
        if (i11 == 1002) {
            showMessage(i11 + "");
        }
        switch (i11) {
            case 5000:
                showMessage(i11 + "");
                break;
            case PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED /* 5001 */:
                showMessage(i11 + "");
                break;
            case PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED /* 5002 */:
                showMessage(i11 + "");
                break;
        }
    }

    private String ne(String str) {
        String strTrim = str.trim();
        Integer numValueOf = -1;
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(strTrim));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (numValueOf.intValue() == -1) {
            return strTrim;
        }
        int iIntValue = numValueOf.intValue();
        if (iIntValue == 1001) {
            return getString(p.error_location_login_required);
        }
        if (iIntValue == 1002) {
            return getString(p.error_location_login_provide_valid_location);
        }
        switch (iIntValue) {
        }
        return strTrim;
    }

    private void pe(View view) {
        view.findViewById(u7.i.auto_detect_panel).setVisibility(8);
        this.f12132i = (EditText) view.findViewById(u7.i.lat_edit);
        EditText editText = (EditText) view.findViewById(u7.i.long_edit);
        this.f12133k = editText;
        editText.setOnEditorActionListener(this.f12136q);
        Location locationU1 = ((ha.a) this.f22611g).u1();
        if (locationU1 != null && locationU1.getLatitude() != null && locationU1.getLongitude() != null) {
            Log.i("lat", String.valueOf(locationU1.getLatitude()));
            this.f12132i.setText(i.e(String.valueOf(locationU1.getLatitude())));
            this.f12133k.setText(String.valueOf(locationU1.getLongitude()));
        }
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) view.findViewById(u7.i.button_save);
        this.f12134o = buttonWithProgressView;
        buttonWithProgressView.setButtonText(getString(p.location_save_button_uppercase));
        this.f12134o.setOnClickListener(this.f12135p);
    }

    @Override // ha.b
    public void Kg() {
        Log.i("AppsettingLocationFrag", "set All device finished");
        this.f12134o.a();
        getActivity().onBackPressed();
    }

    @Override // ha.b
    public void dd(int i11) {
        if (i11 > 1) {
            Toast.makeText(getActivity(), getString(p.location_devices_update_failed, String.valueOf(i11)), 0).show();
        } else {
            Toast.makeText(getActivity(), getString(p.location_device_update_failed, String.valueOf(i11)), 0).show();
        }
    }

    @Override // ha.b
    public void j() {
        Log.i("AppsettingLocationFrag", "OnNext setLocation to saved devices");
        ((ha.a) this.f22611g).j8(getActivity(), this.f21517a.c().getSavedDevices());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: me, reason: merged with bridge method [inline-methods] */
    public ha.a i1() {
        return new c(this.f21517a.d(), this.f21517a.i().a());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_appsetting_location, viewGroup, false);
        this.f21518b = viewInflate;
        viewInflate.findViewById(u7.i.button_save);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        pe(view);
    }

    @Override // ha.b
    public void showMessage(String str) {
        Toast.makeText(getActivity(), ne(str), 0).show();
    }

    @Override // ha.b
    public void v(boolean z11) {
        if (z11) {
            this.f12134o.c();
        } else {
            this.f12134o.a();
        }
    }
}
