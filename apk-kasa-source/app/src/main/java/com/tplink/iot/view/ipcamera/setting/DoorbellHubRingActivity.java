package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDoorbellHubRingBinding;
import com.tplink.iot.view.ipcamera.setting.ScheduleView;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.CommonSchedule;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellHubRingActivity extends BaseActivity implements View.OnClickListener, ScheduleView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f53358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityDoorbellHubRingBinding f53359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DoorBellRingViewModel f53360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ScheduleView f53361e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53362a;

        static {
            int[] iArr = new int[CommonSchedule.values().length];
            f53362a = iArr;
            try {
                iArr[CommonSchedule.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53362a[CommonSchedule.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f53357a = intent.getStringExtra("device_id_md5");
            this.f53358b = intent.getIntExtra("detection_home_mode", 3);
        }
        String str = this.f53357a;
        if (str == null) {
            str = "";
        }
        DoorBellRingViewModel doorBellRingViewModel = (DoorBellRingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DoorBellRingViewModel.class);
        this.f53360d = doorBellRingViewModel;
        doorBellRingViewModel.C0();
    }

    private void initView() {
        ActivityDoorbellHubRingBinding activityDoorbellHubRingBinding = (ActivityDoorbellHubRingBinding) DataBindingUtil.setContentView(this, R.layout.activity_doorbell_hub_ring);
        this.f53359c = activityDoorbellHubRingBinding;
        ScheduleView scheduleView = activityDoorbellHubRingBinding.f26603q;
        this.f53361e = scheduleView;
        scheduleView.setScheduleListener(this);
        this.f53359c.f26602p.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.i4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54415a.oh(view);
            }
        });
        this.f53359c.d(this);
    }

    private void jh() {
        this.f53360d.f60008k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.e4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54193a.kh((Boolean) obj);
            }
        });
        this.f53360d.f60003d.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.f4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54208a.lh((Boolean) obj);
            }
        });
        this.f53360d.f60002c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.g4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54343a.mh((Boolean) obj);
            }
        });
        this.f53360d.f60013s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.h4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54356a.nh((CommonSchedule) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Boolean bool) {
        this.f53359c.f26600k.setVisibility(org.apache.commons.lang.b.d(bool) ? 0 : 4);
        this.f53359c.f26594c.setChecked(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53359c.f26601o.b();
        } else {
            this.f53359c.f26601o.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(CommonSchedule commonSchedule) {
        int i11 = a.f53362a[commonSchedule.ordinal()];
        if (i11 == 1) {
            this.f53361e.b();
        } else {
            if (i11 != 2) {
                return;
            }
            this.f53361e.c(r10.d.H0().e0(this.f53357a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(View view) {
        finish();
    }

    public static void ph(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) DoorbellHubRingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // com.tplink.iot.view.ipcamera.setting.ScheduleView.b
    public void A9() {
        this.f53360d.D1();
    }

    @Override // com.tplink.iot.view.ipcamera.setting.ScheduleView.b
    public void Xa() {
        Intent intent = new Intent(this, (Class<?>) MsgPushCustomTimeActivity.class);
        intent.putExtra("device_id_md5", this.f53357a);
        intent.putExtra("startTime", this.f53361e.getStartTime());
        intent.putExtra("endTime", this.f53361e.getEndTime());
        intent.putExtra("weekday", this.f53361e.getScheduleDays());
        intent.putExtra("hideDivider", true);
        startActivityForResult(intent, 111);
    }

    @Override // com.tplink.iot.view.ipcamera.setting.ScheduleView.b
    public void a3() {
        this.f53360d.E1();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 111 && i12 == -1 && intent != null) {
            this.f53360d.M1(intent.getIntExtra("startTime", 540), intent.getIntExtra("endTime", PointerIconCompat.TYPE_GRAB), intent.getIntExtra("weekday", BR.liveTagVisible));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.doorbell_hub_ring_setting /* 2131363750 */:
                DoorbellHubRingSettingActivity.vh(this, this.f53357a, this.f53358b);
                break;
            case R.id.doorbell_hub_ring_switch /* 2131363751 */:
                if (g80.i.h(this.f53360d.f60008k)) {
                    this.f53359c.f26594c.setChecked(false);
                }
                this.f53360d.v0();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        jh();
    }

    @Override // com.tplink.iot.view.ipcamera.setting.ScheduleView.b
    public void bc() {
    }

    @Override // com.tplink.iot.view.ipcamera.setting.ScheduleView.b
    public void zc() {
    }
}
