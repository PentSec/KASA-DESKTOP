package com.tplink.iot.view.ipcamera.setting.patrolmode;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityPatrolModeScheduleBinding;
import com.tplink.iot.view.ipcamera.setting.MsgPushCustomTimeActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeScheduleViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.Serializable;
import java.util.Arrays;
import uo.h;

/* JADX INFO: loaded from: classes5.dex */
public class PatrolModeScheduleActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54561a = 111;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PatrolModeScheduleViewModel f54564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PatrolModeViewModel f54565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ActivityPatrolModeScheduleBinding f54566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Toolbar f54567g;

    private void hh() {
        this.f54564d.f61328e.observe(this, new Observer() { // from class: kw.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81637a.ih((Boolean) obj);
            }
        });
        this.f54564d.f61329f.observe(this, new Observer() { // from class: kw.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81638a.jh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih(Boolean bool) {
        if (bool.booleanValue()) {
            this.f54566f.f28665a.b();
        } else {
            this.f54566f.f28665a.a();
        }
    }

    private void initData() {
        this.f54563c = getIntent().getStringExtra("device_id_md5");
        this.f54562b = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f54563c;
        if (str == null) {
            str = "";
        }
        this.f54564d = (PatrolModeScheduleViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(PatrolModeScheduleViewModel.class);
        String str2 = this.f54563c;
        this.f54565e = (PatrolModeViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str2 != null ? str2 : "")).get(PatrolModeViewModel.class);
        this.f54564d.P();
    }

    private void initView() {
        String str = "(" + getString(R.string.mode_edit_next_day) + ")";
        ActivityPatrolModeScheduleBinding activityPatrolModeScheduleBinding = (ActivityPatrolModeScheduleBinding) DataBindingUtil.setContentView(this, R.layout.activity_patrol_mode_schedule);
        this.f54566f = activityPatrolModeScheduleBinding;
        activityPatrolModeScheduleBinding.d(this);
        this.f54566f.e(this.f54564d);
        this.f54566f.f28683z.setText(str);
        Toolbar toolbar = (Toolbar) findViewById(R.id.patrol_mode_schedule_toolbar);
        this.f54567g = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: kw.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81636a.kh(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(View view) {
        finish();
    }

    public static void lh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) PatrolModeScheduleActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void mh(boolean z11, String str) {
        h.z(this.f54563c, this.f54565e.D(), this.f54565e.E(), z11, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.Serializable, java.lang.Boolean[], java.lang.Object[]] */
    private void nh() {
        Intent intent = new Intent(this, (Class<?>) MsgPushCustomTimeActivity.class);
        intent.putExtra("device_id_md5", this.f54563c);
        intent.putExtra("canPastMidnight", true);
        intent.putExtra(RtspHeaders.Values.MODE, "modify");
        intent.putExtra("deletable", false);
        intent.putExtra("startTime", this.f54564d.O());
        intent.putExtra("endTime", this.f54564d.N());
        intent.putExtra("weekday", this.f54564d.f61338v.get());
        intent.putExtra("hideDivider", true);
        intent.putExtra("enableStartTimeEqualEndTime", true);
        int i11 = this.f54564d.f61338v.get();
        ?? r52 = new Boolean[7];
        Arrays.fill((Object[]) r52, Boolean.FALSE);
        char[] charArray = Integer.toBinaryString(i11).toCharArray();
        for (int i12 = 0; i12 < Math.min(7, charArray.length); i12++) {
            r52[i12] = Boolean.valueOf(charArray[i12] == '1');
        }
        intent.putExtra("weekDayArr", (Serializable) r52);
        startActivityForResult(intent, 111);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 111 && i12 == -1 && intent != null) {
            this.f54564d.z0(intent.getIntExtra("startTime", 540), intent.getIntExtra("endTime", PointerIconCompat.TYPE_GRAB), intent.getIntExtra("weekday", BR.liveTagVisible));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.patrol_custom_time /* 2131366906 */:
                mh(true, "Custom time");
                this.f54564d.q0();
                break;
            case R.id.patrol_in_day /* 2131366910 */:
                mh(true, "during the Day");
                this.f54564d.r0();
                break;
            case R.id.patrol_in_night /* 2131366914 */:
                mh(true, "during the Night");
                this.f54564d.s0();
                break;
            case R.id.patrol_mode_schedule_always /* 2131366920 */:
                mh(false, "always on");
                this.f54564d.p0();
                break;
            case R.id.patrol_setting_time /* 2131366939 */:
                nh();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        hh();
    }
}
