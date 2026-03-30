package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDevicesFragment;
import com.tplink.hellotp.util.r;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: PreconfiguredDevicesActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lon/a;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesFragment$b;", "Lpf0/j;", "qh", "", "rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "L2", "D7", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "<init>", "()V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreconfiguredDevicesActivity extends TPActivity implements on.a, PreconfiguredDevicesFragment.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f14769k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f14770o;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f14772g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDevicesActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreconfiguredDevicesActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesActivity$a;", "", "Landroid/app/Activity;", "activity", "", "showFilteredDevices", "Lpf0/j;", "b", "", "EXTRA_KEY_SHOW_FILTERED_DEVICES", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return PreconfiguredDevicesActivity.f14770o;
        }

        public final void b(Activity activity, boolean z11) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) PreconfiguredDevicesActivity.class);
            intent.putExtra(a(), z11);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = PreconfiguredDevicesActivity.class.getSimpleName();
        j.g(simpleName, "PreconfiguredDevicesActi…ty::class.java.simpleName");
        f14769k = simpleName;
        f14770o = simpleName + ".EXTRA_KEY_SHOW_FILTERED_DEVICES";
    }

    private final void qh() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f14770o, rh());
        PreconfiguredDevicesFragment.Companion companion = PreconfiguredDevicesFragment.INSTANCE;
        getSupportFragmentManager().beginTransaction().add(i.content, companion.b(bundle), companion.a()).commit();
    }

    private final boolean rh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return true;
        }
        String str = f14770o;
        if (extras.containsKey(str)) {
            return extras.getBoolean(str);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(PreconfiguredDevicesActivity this$0, Fragment fragment, String str) {
        j.h(this$0, "this$0");
        j.h(fragment, "$fragment");
        try {
            FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(null).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f14769k, r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDevicesFragment.b
    public void D7() {
        WhatDiscoveredDeviceActivity.oh(this);
    }

    @Override // on.a
    public void L2(final Fragment fragment, final String str) {
        j.h(fragment, "fragment");
        Runnable runnable = new Runnable() { // from class: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.a
            @Override // java.lang.Runnable
            public final void run() {
                PreconfiguredDevicesActivity.sh(this.f14814a, fragment, str);
            }
        };
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        if (bundle == null) {
            qh();
        }
    }
}
