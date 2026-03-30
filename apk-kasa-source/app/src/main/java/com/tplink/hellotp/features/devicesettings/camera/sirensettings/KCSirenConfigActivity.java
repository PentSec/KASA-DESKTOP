package com.tplink.hellotp.features.devicesettings.camera.sirensettings;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.libbaseui.base.core.r;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class KCSirenConfigActivity extends TPActivity implements r.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f16727g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16726f = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FragmentManager.OnBackStackChangedListener f16728i = new a();

    class a implements FragmentManager.OnBackStackChangedListener {
        a() {
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            int backStackEntryCount = KCSirenConfigActivity.this.getSupportFragmentManager().getBackStackEntryCount();
            boolean z11 = KCSirenConfigActivity.this.f16726f > backStackEntryCount;
            KCSirenConfigActivity.this.f16726f = backStackEntryCount;
            LifecycleOwner lifecycleOwnerSh = KCSirenConfigActivity.this.sh();
            if (lifecycleOwnerSh == null || !z11) {
                return;
            }
            try {
                if (lifecycleOwnerSh instanceof on.b) {
                    ((on.b) lifecycleOwnerSh).X();
                }
            } catch (ClassCastException unused) {
            }
        }
    }

    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Fragment sh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.getBackStackEntryCount() > 0) {
            return supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(supportFragmentManager.getBackStackEntryCount() - 1).getName());
        }
        return null;
    }

    private boolean th() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean uh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        L2(KCSirenConfigFragment.Sd(str, null), KCSirenConfigFragment.Z);
    }

    public static void wh(Activity activity, DeviceContext deviceContext) {
        Intent intent = new Intent(activity, (Class<?>) KCSirenConfigActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        activity.startActivity(intent);
    }

    @Override // android.app.Activity
    public void finish() {
        if (uh()) {
            return;
        }
        super.finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (th()) {
            return;
        }
        if (uh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        getSupportFragmentManager().addOnBackStackChangedListener(this.f16728i);
        final String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        r rVar = new r(this);
        this.f16727g = rVar;
        rVar.post(new Runnable() { // from class: com.tplink.hellotp.features.devicesettings.camera.sirensettings.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f16746a.vh(stringExtra);
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        r rVar = this.f16727g;
        if (rVar != null) {
            rVar.removeCallbacksAndMessages(null);
            this.f16727g = null;
        }
    }

    @Override // com.tplink.libbaseui.base.core.r.a
    public void handleMessage(Message message) {
    }
}
