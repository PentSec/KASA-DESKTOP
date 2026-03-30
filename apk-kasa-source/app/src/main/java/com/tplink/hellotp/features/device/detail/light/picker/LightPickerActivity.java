package com.tplink.hellotp.features.device.detail.light.picker;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.google.gson.JsonSyntaxException;
import com.tplink.hellotp.features.device.b;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPickerFragment;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.color.ColorLightPickerFragment;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.color.ColorLightPreselectPickerFragment;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.whitelight.WhiteLightOnlyPickerFragment;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.whitelight.WhiteLightOnlyPreselectPickerFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LightPickerActivity extends AbstractMvpActivity<com.tplink.hellotp.features.device.detail.light.picker.b, com.tplink.hellotp.features.device.detail.light.picker.a> implements com.tplink.hellotp.features.device.detail.light.picker.b {
    public static final int A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f13947s = "LightPickerActivity";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f13948v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f13949w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f13950x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f13951y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f13952z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AlertStyleDialogFragment f13953k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f13954o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f13955p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13956q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f13957r = false;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            LightPickerActivity.super.finish();
        }
    }

    public interface b {
        LightState la();
    }

    static {
        String simpleName = LightPickerActivity.class.getSimpleName();
        f13948v = simpleName + "_TAG_PROGRESS_FRAGMENT";
        f13949w = simpleName + "_EXTRA_KEY_DEVICE_ID";
        f13950x = simpleName + "_EXTRA_KEY_PERFORM_API_CALL";
        f13951y = simpleName + "_EXTRA_KEY_SETTING_PRESET";
        f13952z = simpleName + "_EXTRA_KEY_LIGHT_STATE";
        A = pn.a.a();
    }

    @Nullable
    private Pair<Fragment, String> Ah(LightState lightState) {
        if (this.f13954o == null) {
            return null;
        }
        b.C0246b c0246bYh = yh();
        if (c0246bYh instanceof b.d) {
            return this.f13956q ? new Pair<>(ColorLightPickerFragment.ve(this.f13954o.getDeviceId()), ColorLightPickerFragment.L) : new Pair<>(ColorLightPreselectPickerFragment.je(this.f13954o.getDeviceId(), lightState), ColorLightPreselectPickerFragment.f14156x);
        }
        if (c0246bYh instanceof b.f) {
            return this.f13956q ? new Pair<>(WhiteLightOnlyPickerFragment.fe(this.f13954o.getDeviceId()), WhiteLightOnlyPickerFragment.f14174x) : new Pair<>(WhiteLightOnlyPreselectPickerFragment.Cd(this.f13954o.getDeviceId(), lightState), WhiteLightOnlyPreselectPickerFragment.f14194p);
        }
        if ((c0246bYh instanceof b.e) || (c0246bYh instanceof b.g)) {
            return new Pair<>(BrightnessPickerFragment.Ld(this.f13954o.getDeviceId(), lightState, this.f13956q), BrightnessPickerFragment.f14104v);
        }
        return null;
    }

    private void Bh() {
        LightState lightStateZh = zh();
        if (lightStateZh != null) {
            String strA0 = Utils.A0(lightStateZh);
            Intent intent = new Intent();
            intent.putExtra(f13952z, strA0);
            setResult(-1, intent);
        }
    }

    public static void Ch(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LightPickerActivity.class);
        intent.putExtra(f13949w, str);
        intent.putExtra(f13950x, true);
        activity.startActivity(intent);
    }

    public static void Dh(Activity activity, String str, LightState lightState, boolean z11) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LightPickerActivity.class);
        intent.putExtra(f13949w, str);
        intent.putExtra(f13950x, false);
        intent.putExtra(f13951y, z11);
        if (lightState != null) {
            intent.putExtra(f13952z, Utils.A0(lightState));
        }
        activity.startActivityForResult(intent, A);
    }

    private void vh() {
        if (getIntent() != null) {
            Intent intent = getIntent();
            String str = f13949w;
            if (intent.hasExtra(str)) {
                this.f13954o = this.f10589a.c().z(getIntent().getStringExtra(str));
            }
        }
        if (getIntent() != null) {
            Intent intent2 = getIntent();
            String str2 = f13950x;
            if (intent2.hasExtra(str2)) {
                this.f13956q = getIntent().getBooleanExtra(str2, false);
            }
        }
        if (getIntent() != null) {
            Intent intent3 = getIntent();
            String str3 = f13951y;
            if (intent3.hasExtra(str3)) {
                this.f13957r = getIntent().getBooleanExtra(str3, false);
            }
        }
    }

    @Nullable
    private static LightState wh(Intent intent) {
        if (intent == null) {
            return null;
        }
        String str = f13952z;
        if (!intent.hasExtra(str)) {
            return null;
        }
        try {
            return (LightState) Utils.C(intent.getStringExtra(str), LightState.class);
        } catch (JsonSyntaxException e11) {
            r.b(f13947s, Log.getStackTraceString(e11));
            return null;
        }
    }

    public static LightState xh(Intent intent) {
        return wh(intent);
    }

    @Nullable
    private b.C0246b yh() {
        com.tplink.hellotp.features.device.b bVar = new com.tplink.hellotp.features.device.b();
        bVar.c();
        return bVar.a(this.f13954o);
    }

    @Nullable
    private LightState zh() {
        b bVar = this.f13955p;
        if (bVar == null || bVar.la() == null) {
            return null;
        }
        LightState lightStateLa = this.f13955p.la();
        LightState lightStateWh = wh(getIntent());
        if (lightStateWh != null) {
            lightStateLa.setIndex(lightStateWh.getIndex());
        }
        return lightStateLa;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.b
    public void Hd() {
        Bh();
        super.finish();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.b
    public void Mf(boolean z11) {
        if (z11) {
            nh(getString(p.toast_waiting), f13948v);
        } else {
            fh(f13948v);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (!this.f13957r) {
            Hd();
            return;
        }
        LightState lightStateZh = zh();
        if (lightStateZh != null) {
            Mf(true);
            getPresenter().B(this.f13954o, lightStateZh);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.b
    public void l(IOTResponse iOTResponse) {
        if (this.f13953k == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(this);
            String string = getResources().getString(p.alert_communication_lost_title);
            String string2 = getResources().getString(p.alert_communication_lost_message);
            builderTc.setPositiveButton(p.button_ok_uppercase, new a());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            this.f13953k = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (this.f13953k.isVisible() || this.f13953k.isAdded()) {
            return;
        }
        this.f13953k.sd(this, f13947s);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        pn.b.u().v(new pn.c(i11, i12, intent));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        vh();
        Pair<Fragment, String> pairAh = Ah(wh(getIntent()));
        if (pairAh == null) {
            return;
        }
        LifecycleOwner lifecycleOwner = pairAh.first;
        if (lifecycleOwner instanceof b) {
            this.f13955p = (b) lifecycleOwner;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, pairAh.first, pairAh.second).commit();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: uh, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.light.picker.a i1() {
        return new c(td0.c.o(zd0.a.s(getApplicationContext())), this.f10589a.c());
    }
}
