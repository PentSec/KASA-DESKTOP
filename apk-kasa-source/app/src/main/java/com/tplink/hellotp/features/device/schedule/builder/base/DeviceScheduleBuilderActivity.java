package com.tplink.hellotp.features.device.schedule.builder.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import me.b;
import pn.c;
import pn.d;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceScheduleBuilderActivity extends TPActivity implements on.a, ScheduleTimePickerFragment.g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f15500q = "DeviceScheduleBuilderActivity";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f15501r = pn.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f15502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Schedule f15503g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Action f15504i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f15505k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f15506o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private FragmentManager.OnBackStackChangedListener f15507p = new a();

    class a implements FragmentManager.OnBackStackChangedListener {
        a() {
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            int backStackEntryCount = DeviceScheduleBuilderActivity.this.getSupportFragmentManager().getBackStackEntryCount();
            r.a(DeviceScheduleBuilderActivity.f15500q, "BackStack count lastKnown = " + DeviceScheduleBuilderActivity.this.f15506o + " latest = " + backStackEntryCount);
            DeviceScheduleBuilderActivity.this.f15506o = backStackEntryCount;
            DeviceScheduleBuilderActivity.this.yh();
        }
    }

    public static void Ah(Activity activity, DeviceContext deviceContext, Schedule schedule, Action action, Integer num) {
        activity.startActivityForResult(uh(activity, deviceContext, schedule, action, num), f15501r);
    }

    private void sh() {
        if (getIntent() != null) {
            i iVarU = i.u();
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(stringExtra)) {
                this.f15502f = iVarU.c().z(stringExtra);
            }
            if (getIntent().hasExtra("EXTRA_KEY_SCHEDULE_RULE")) {
                this.f15503g = (Schedule) getIntent().getSerializableExtra("EXTRA_KEY_SCHEDULE_RULE");
            }
            if (getIntent().hasExtra("EXTRA_KEY_RULE_ACTION")) {
                this.f15504i = Action.fromValue(getIntent().getIntExtra("EXTRA_KEY_RULE_ACTION", -1));
            }
            if (getIntent().hasExtra("EXTRA_KEY_FW_VERSION")) {
                this.f15505k = Integer.valueOf(getIntent().getIntExtra("EXTRA_KEY_FW_VERSION", 1));
            }
        }
    }

    public static Intent th(Activity activity, DeviceContext deviceContext, Action action, Integer num) {
        return uh(activity, deviceContext, null, action, num);
    }

    public static Intent uh(Activity activity, DeviceContext deviceContext, Schedule schedule, Action action, Integer num) {
        Intent intent = new Intent(activity, (Class<?>) DeviceScheduleBuilderActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (schedule != null) {
            intent.putExtra("EXTRA_KEY_SCHEDULE_RULE", schedule);
        }
        if (num != null) {
            intent.putExtra("EXTRA_KEY_FW_VERSION", num);
        }
        intent.putExtra("EXTRA_KEY_RULE_ACTION", action.getValue());
        return intent;
    }

    private void vh() {
        getSupportFragmentManager().addOnBackStackChangedListener(this.f15507p);
        sh();
        DeviceContext deviceContext = this.f15502f;
        Fragment fragmentC = deviceContext != null ? com.tplink.hellotp.features.device.schedule.builder.base.a.c(deviceContext, this.f15503g, this.f15504i, this.f15505k) : null;
        if (fragmentC == null) {
            return;
        }
        L2(fragmentC, b.f82814j4);
    }

    private boolean wh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(u7.i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof d)) {
            return false;
        }
        return ((d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean xh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            for (int i11 = 0; i11 < backStackEntryCount; i11++) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(i11).getName());
                if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.getView() != null) {
                    if (i11 != backStackEntryCount - 1) {
                        fragmentFindFragmentByTag.getView().setImportantForAccessibility(4);
                    } else {
                        fragmentFindFragmentByTag.getView().setImportantForAccessibility(2);
                    }
                }
            }
        }
    }

    public static void zh(Activity activity, DeviceContext deviceContext, Action action, Integer num) {
        Ah(activity, deviceContext, null, action, num);
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(u7.i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.smarthome.ScheduleTimePickerFragment.g
    public void b2(String str, long j11) {
        try {
            b bVar = (b) getSupportFragmentManager().findFragmentByTag(b.f82814j4);
            if (bVar != null) {
                bVar.O(str, j11);
            }
        } catch (ClassCastException e11) {
            r.b(f15500q, Log.getStackTraceString(e11));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (xh()) {
            return;
        }
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        pn.b.u().v(new c(i11, i12, intent));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (wh()) {
            return;
        }
        if (xh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        vh();
    }
}
