package com.tplink.hellotp.features.device.detail.dimmer.smartmode.list;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListFragment;
import com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import on.a;
import u7.i;

/* JADX INFO: compiled from: SmartModeListActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\"\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lon/a;", "", "qh", "Lpf0/j;", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroidx/fragment/app/Fragment;", "fragment", "tag", "L2", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "<init>", "()V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartModeListActivity extends TPActivity implements a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f13645k;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f13647g = new LinkedHashMap();

    static {
        String simpleName = SmartModeListActivity.class.getSimpleName();
        j.g(simpleName, "SmartModeListActivity::class.java.simpleName");
        f13645k = simpleName;
    }

    private final void ph() {
        String strQh = qh();
        SmartModeListFragment.Companion companion = SmartModeListFragment.INSTANCE;
        getSupportFragmentManager().beginTransaction().add(i.content, companion.b(strQh), companion.a()).commit();
    }

    private final String qh() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("EXTRA_KEY_DEVICE_ID")) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(SmartModeListActivity this$0, Fragment fragment, String tag) {
        j.h(this$0, "this$0");
        j.h(fragment, "$fragment");
        j.h(tag, "$tag");
        try {
            FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, tag).addToBackStack(null).commit();
            }
        } catch (IllegalStateException e11) {
            Log.e(f13645k, Log.getStackTraceString(e11));
        }
    }

    @Override // on.a
    public void L2(final Fragment fragment, final String tag) {
        j.h(fragment, "fragment");
        j.h(tag, "tag");
        Runnable runnable = new Runnable() { // from class: qc.a
            @Override // java.lang.Runnable
            public final void run() {
                SmartModeListActivity.rh(this.f87079a, fragment, tag);
            }
        };
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        Fragment fragmentFindFragmentByTag;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == SmartModeGuideActivity.f13777o && (fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(SmartModeListFragment.INSTANCE.a())) != null) {
            fragmentFindFragmentByTag.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        this.handler = new Handler();
        if (bundle == null) {
            ph();
        }
    }
}
