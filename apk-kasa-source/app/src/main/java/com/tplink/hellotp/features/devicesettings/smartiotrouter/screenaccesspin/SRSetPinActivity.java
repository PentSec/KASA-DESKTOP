package com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Stack;
import u7.d;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRSetPinActivity extends AbstractMvpActivity<com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.b, com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.a> implements com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.b, ch.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f17473r = "SRSetPinActivity";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f17474s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f17475v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f17476w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f17477k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f17478o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f17479p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Runnable f17480q = new b();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SRSetPinActivity.this.xh().td();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SRSetPinActivity.this.Bh();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SRSetPinActivity.this.finish();
        }
    }

    static {
        String simpleName = SRSetPinActivity.class.getSimpleName();
        f17474s = simpleName + "SetPinFragment";
        f17475v = simpleName + "ConfirmPinFragment";
        f17476w = simpleName + "ARG_DEVICE_ID";
    }

    private void Ah() {
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(h.icon_back);
        getSupportActionBar().setTitle(p.device_settings_screen_access_pin);
        vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh() {
        try {
            if (this.f10593e) {
                ConfirmPinFragment confirmPinFragmentXh = xh();
                Stack<TPActivity.e> stack = this.f10592d;
                String str = f17475v;
                stack.push(new TPActivity.e(str, null));
                getSupportFragmentManager().beginTransaction().setCustomAnimations(d.enter_from_right, d.exit_to_left).replace(i.content, confirmPinFragmentXh, str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f17473r, Log.getStackTraceString(e11));
        }
    }

    public static void Dh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SRSetPinActivity.class);
        intent.putExtra(f17476w, str);
        context.startActivity(intent);
    }

    private void vh() {
        SetPinFragment setPinFragment = new SetPinFragment();
        String str = f17474s;
        this.f10592d.push(new TPActivity.e(str, null));
        getSupportFragmentManager().beginTransaction().add(i.content, setPinFragment, str).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConfirmPinFragment xh() {
        ConfirmPinFragment confirmPinFragment = (ConfirmPinFragment) getSupportFragmentManager().findFragmentByTag(f17475v);
        return confirmPinFragment == null ? new ConfirmPinFragment() : confirmPinFragment;
    }

    private void yh() {
        if (getIntent() != null) {
            Intent intent = getIntent();
            String str = f17476w;
            if (intent.hasExtra(str)) {
                this.f17478o = this.f10589a.c().z(getIntent().getStringExtra(str));
            }
        }
    }

    private SetPinFragment zh() {
        SetPinFragment setPinFragment = (SetPinFragment) getSupportFragmentManager().findFragmentByTag(f17474s);
        return setPinFragment == null ? new SetPinFragment() : setPinFragment;
    }

    public void Ch(String str, Bundle bundle) {
        r.e(f17473r, "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals(f17474s) ? zh() : str.equals(f17475v) ? xh() : null, str, bundle);
    }

    @Override // ch.a
    public void N4(String str) {
        if (this.f10592d.peek().f10597a.equals(f17474s)) {
            this.f17477k = str;
            Handler handler = new Handler();
            this.f17479p = handler;
            handler.postDelayed(this.f17480q, 1000L);
            return;
        }
        if (this.f17477k.equals(str)) {
            getPresenter().a8(str);
        } else {
            this.f17479p.postDelayed(new a(), 500L);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.b
    public void Oe() {
        r.a(f17473r, "Pin confirmed success. Go back to DeviceSetting");
        Toast.makeText(this, getString(p.network_setting_changed_message1), 1).show();
        if (this.f17479p == null) {
            this.f17479p = new Handler();
        }
        this.f17479p.postDelayed(new c(), 3000L);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String str = f17473r;
        r.e(str, "onBackPressed");
        if (this.f10592d.isEmpty()) {
            finish();
            return;
        }
        if (this.f10592d.size() <= 1) {
            finish();
            return;
        }
        r.e(str, "popping page stack: " + this.f10592d.peek().f10597a);
        this.f10592d.pop();
        TPActivity.e eVarPop = this.f10592d.pop();
        Ch(eVarPop.f10597a, eVarPop.a());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        Ah();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: wh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.a i1() {
        yh();
        return new com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.c(new b.C0358b().g(this.f17478o).j(td0.c.o(zd0.a.r())).i(Boolean.TRUE).f());
    }
}
