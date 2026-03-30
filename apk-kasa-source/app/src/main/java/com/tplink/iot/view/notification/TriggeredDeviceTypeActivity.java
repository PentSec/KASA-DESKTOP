package com.tplink.iot.view.notification;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.adapter.notification.MotionDetectionAdapter;
import com.tplink.iot.model.notification.DeviceNotificationBean;
import com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import java.util.List;
import uo.q;

/* JADX INFO: loaded from: classes5.dex */
public class TriggeredDeviceTypeActivity extends BaseActivity implements MotionDetectionAdapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MotionDetectionAdapter f55520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MessagePushViewModel f55521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55523d;

    @BindView
    RecyclerView mMotionDetectionDeviceRV;

    @BindView
    TextView mNoMotionDeviceTv;

    @BindView
    TextView mToolbarTitle;

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            if (list == null || list.size() == 0) {
                TriggeredDeviceTypeActivity.this.mMotionDetectionDeviceRV.setVisibility(8);
                TriggeredDeviceTypeActivity.this.mNoMotionDeviceTv.setVisibility(0);
                return;
            }
            List<DeviceNotificationBean> listZ = TriggeredDeviceTypeActivity.this.f55521b.Z(TriggeredDeviceTypeActivity.this.f55521b.A(list, TriggeredDeviceTypeActivity.this.f55522c));
            if (listZ == null || listZ.size() <= 0) {
                TriggeredDeviceTypeActivity.this.mMotionDetectionDeviceRV.setVisibility(8);
                TriggeredDeviceTypeActivity.this.mNoMotionDeviceTv.setVisibility(0);
            } else {
                TriggeredDeviceTypeActivity.this.mNoMotionDeviceTv.setVisibility(8);
                TriggeredDeviceTypeActivity.this.mMotionDetectionDeviceRV.setVisibility(0);
                TriggeredDeviceTypeActivity.this.f55520a.n(listZ);
            }
        }
    }

    private boolean hh() {
        return NotificationManagerCompat.from(this).areNotificationsEnabled();
    }

    private void ih() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f55522c = intent.getIntExtra("device_type", 0);
            this.f55523d = intent.getStringExtra("device_type_name");
        }
    }

    private void initView() {
        String str = this.f55523d;
        if (str != null) {
            this.mToolbarTitle.setText(str);
        }
        this.mMotionDetectionDeviceRV.addItemDecoration(new HomeSpaceItemDecoration(this));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.mMotionDetectionDeviceRV.setLayoutManager(linearLayoutManager);
        MotionDetectionAdapter motionDetectionAdapter = new MotionDetectionAdapter(this);
        this.f55520a = motionDetectionAdapter;
        this.mMotionDetectionDeviceRV.setAdapter(motionDetectionAdapter);
        this.f55520a.o(this);
    }

    private void jh() {
        NotificationCloseDialog notificationCloseDialog = new NotificationCloseDialog();
        notificationCloseDialog.Tc(new b());
        notificationCloseDialog.show(getSupportFragmentManager(), "");
    }

    private void subscribeToViewModel() {
        this.f55521b.y().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_triggered_device_type);
        ButterKnife.a(this);
        this.f55521b = (MessagePushViewModel) ViewModelProviders.of(this).get(MessagePushViewModel.class);
        ih();
        initView();
        subscribeToViewModel();
    }

    @Override // com.tplink.iot.adapter.notification.MotionDetectionAdapter.b
    public boolean ya(CompoundButton compoundButton, String str, boolean z11, boolean z12) {
        if (str == null) {
            return false;
        }
        if (!z11 || hh()) {
            this.f55521b.V(str, EnumMsgSubscribeType.CAMERA_MOTION, z11, z12);
            q.t(z11, "DeviceTriggered");
            return true;
        }
        compoundButton.setChecked(false);
        jh();
        return false;
    }

    class b implements NotificationCloseDialog.a {
        b() {
        }

        @Override // com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog.a
        public void b() {
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", TriggeredDeviceTypeActivity.this.getPackageName());
                intent.putExtra(NotificationCompat.EXTRA_CHANNEL_ID, TriggeredDeviceTypeActivity.this.getApplicationInfo().uid);
                intent.putExtra("app_package", TriggeredDeviceTypeActivity.this.getPackageName());
                intent.putExtra("app_uid", TriggeredDeviceTypeActivity.this.getApplicationInfo().uid);
                if ("MI 6".equals(Build.MODEL)) {
                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", TriggeredDeviceTypeActivity.this.getPackageName(), null));
                }
                TriggeredDeviceTypeActivity.this.startActivity(intent);
            } catch (Exception e11) {
                e11.printStackTrace();
                Intent intent2 = new Intent();
                intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts("package", TriggeredDeviceTypeActivity.this.getPackageName(), null));
                TriggeredDeviceTypeActivity.this.startActivity(intent2);
            }
        }

        @Override // com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog.a
        public void a() {
        }
    }
}
