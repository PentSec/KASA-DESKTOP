package com.tplink.hellotp.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.shared.ConnectionStatusEnum;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import java.util.Stack;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TPActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f10589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    InfoDialogFragment f10590b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    InfoDialogFragment f10591c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Stack<e> f10592d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f10593e = false;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TPActivity.this.hh();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TPActivity.this.hh();
            InfoDialogFragment infoDialogFragment = TPActivity.this.f10591c;
            if (infoDialogFragment != null) {
                infoDialogFragment.dismiss();
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10596a;

        static {
            int[] iArr = new int[ConnectionStatusEnum.values().length];
            f10596a = iArr;
            try {
                iArr[ConnectionStatusEnum.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10596a[ConnectionStatusEnum.UNAVAILABLE_CLOUD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10596a[ConnectionStatusEnum.UNAVAILABLE_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10596a[ConnectionStatusEnum.CONTEXT_SWITCH_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface d {
        void l6();

        void onWindowFocusChanged(boolean z11);
    }

    protected class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Bundle f10598b;

        public e(String str, Bundle bundle) {
            this.f10597a = str;
            this.f10598b = bundle;
        }

        public Bundle a() {
            return this.f10598b;
        }
    }

    public void eh(Configuration configuration) {
        if (configuration.fontScale > 1.0d) {
            r.g("TPActivity", "fontScale=" + configuration.fontScale);
            r.g("TPActivity", "font too big. scale down...");
            configuration.fontScale = 1.0f;
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            displayMetrics.scaledDensity = configuration.fontScale * displayMetrics.density;
            getBaseContext().getResources().updateConfiguration(configuration, displayMetrics);
        }
    }

    public void fh(String str) {
        if (this.f10593e) {
            r.e(str, "cancelProgressDialog()");
            ln.b.g(this, str);
        }
    }

    protected boolean gh() {
        return this.f10593e;
    }

    public void hh() {
        w00.a.i(this);
    }

    protected void ih(Fragment fragment, String str, Bundle bundle) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (fragment == null) {
            r.e("TPActivity", "fragment is null " + str);
            return;
        }
        if (!this.f10593e) {
            r.e("TPActivity", "Activity not running. Will not show: " + str);
            return;
        }
        this.f10592d.push(new e(str, bundle));
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded()) {
                for (String str2 : bundle.keySet()) {
                    if (bundle.get(str2) instanceof String) {
                        fragment.getArguments().putString(str2, bundle.getString(str2));
                    } else if (bundle.get(str2) instanceof Boolean) {
                        fragment.getArguments().putBoolean(str2, bundle.getBoolean(str2));
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        if (this.f10593e) {
            fragmentTransactionBeginTransaction.replace(u7.i.content, fragment, str).commit();
            getWindow().setSoftInputMode(50);
        }
    }

    protected void jh(Class<? extends TPFragment> cls) throws IllegalAccessException, InstantiationException {
        String simpleName = cls.getSimpleName();
        TPFragment tPFragmentNewInstance = (TPFragment) getSupportFragmentManager().findFragmentByTag(simpleName);
        if (tPFragmentNewInstance == null) {
            try {
                tPFragmentNewInstance = cls.newInstance();
            } catch (Exception unused) {
                r.e("TPActivity", "fragment instance  error " + simpleName);
            }
        }
        if (this.f10593e) {
            getSupportFragmentManager().beginTransaction().replace(u7.i.content, tPFragmentNewInstance, simpleName).commit();
        }
    }

    public void kh(String str, String str2) {
        r.e("TPActivity", "showConnectionFailedDialog");
        if (!this.f10593e) {
            r.e("TPActivity", "Activity not running. Will not show: connection failed dialog");
            return;
        }
        InfoDialogFragment infoDialogFragment = (InfoDialogFragment) getSupportFragmentManager().findFragmentByTag("TPActivity.TAG_SHOW_CONNECTION_ERROR_DIALOG");
        this.f10590b = infoDialogFragment;
        if (infoDialogFragment == null) {
            this.f10590b = new InfoDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
            this.f10590b.setArguments(bundle);
            this.f10590b.setCancelable(false);
            this.f10590b.Jc(new a());
            if (this.f10593e) {
                this.f10590b.show(getSupportFragmentManager(), "TPActivity.TAG_SHOW_CONNECTION_ERROR_DIALOG");
            }
        }
    }

    public void lh() {
        r.e("TPActivity", "showDeviceInUseDialog");
        if (!this.f10593e) {
            r.e("TPActivity", "Activity not running. Will not show device in use dialog");
            return;
        }
        InfoDialogFragment infoDialogFragment = (InfoDialogFragment) getSupportFragmentManager().findFragmentByTag("TPActivity.TAG_DEVICE_IN_USE_DIALOG");
        this.f10591c = infoDialogFragment;
        if (infoDialogFragment == null) {
            this.f10591c = new InfoDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", "このデバイスは使用中です。");
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", "電気用品安全法の定めにより、同時に2箇所以上からこのデバイスを操作することはできません。後程お試しください。");
            this.f10591c.setArguments(bundle);
            this.f10591c.setCancelable(false);
            this.f10591c.Jc(new b());
            if (this.f10593e) {
                this.f10591c.show(getSupportFragmentManager(), "TPActivity.TAG_DEVICE_IN_USE_DIALOG");
            }
        }
    }

    protected void mh(String str, String str2, String str3) {
        r.e(str3, "show dialog - " + str);
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.setCancelable(false);
        infoDialogFragment.show(getSupportFragmentManager(), str3);
    }

    public void nh(String str, String str2) {
        if (this.f10593e) {
            r.e(str2, "showProgressDialog() - Message: " + str);
            ln.b.f(this, str2, str);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10589a = i.u();
        this.f10593e = true;
        this.f10592d = new Stack<>();
        eh(getResources().getConfiguration());
    }

    public void onEventMainThread(cn.e eVar) {
        r.e("TPActivity", "ConnectionStatusEvent: " + eVar.f2087a);
        DeviceContext deviceContextZ = this.f10589a.c().z(eVar.a());
        DeviceState deviceState = deviceContextZ != null ? deviceContextZ.getDeviceState() : null;
        if (deviceState != null && td0.a.a(deviceState) && !zd0.c.i().j()) {
            kh(getString(p.unable_to_connect_to_server_title), getString(p.error_no_internet_connection_1_5_and_5_1_obc1b));
            return;
        }
        int i11 = c.f10596a[eVar.f2087a.ordinal()];
        if (i11 == 1) {
            if (deviceState != null) {
                td0.a.c(deviceState);
                return;
            }
            return;
        }
        if (i11 == 2) {
            if (deviceState != null) {
                if (td0.a.a(deviceState)) {
                    ((DeviceContextImpl) deviceContextZ).setIsRemote(Boolean.FALSE);
                    if (!new com.tplink.hellotp.features.device.d(deviceContextZ).a()) {
                        kh(getString(p.unable_to_connect_to_server_title), getString(p.error_server_connection_failed));
                        return;
                    }
                }
                td0.a.b(deviceState);
                return;
            }
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                return;
            }
            lh();
        } else if (deviceState != null) {
            if (td0.a.a(deviceState)) {
                ((DeviceContextImpl) deviceContextZ).setIsLocal(Boolean.FALSE);
                if (!org.apache.commons.lang.b.d(deviceContextZ.isRemote())) {
                    kh(getString(p.alert_device_unreachable_title), getString(p.alert_device_unreachable_message));
                    return;
                }
            }
            td0.a.b(deviceState);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f10593e = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        an.i.e().f(this, i11, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f10593e = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        this.f10593e = false;
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        ve0.c.b().s(this);
        super.onStop();
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(u7.i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof d)) {
            return;
        }
        ((d) lifecycleOwnerFindFragmentById).l6();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(u7.i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof d)) {
            return;
        }
        ((d) lifecycleOwnerFindFragmentById).onWindowFocusChanged(z11);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }
}
