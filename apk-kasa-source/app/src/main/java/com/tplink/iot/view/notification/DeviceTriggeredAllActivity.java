package com.tplink.iot.view.notification;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.notification.TriggeredDeviceTypeListAdapter;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceTriggeredAllActivity extends BaseActivity implements TriggeredDeviceTypeListAdapter.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MessagePushViewModel f55499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f55500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView f55501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TriggeredDeviceTypeListAdapter f55502d;

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            if (list == null || list.size() == 0) {
                DeviceTriggeredAllActivity.this.f55501c.setVisibility(8);
                DeviceTriggeredAllActivity.this.f55500b.setVisibility(0);
            } else {
                DeviceTriggeredAllActivity.this.f55500b.setVisibility(8);
                DeviceTriggeredAllActivity.this.f55501c.setVisibility(0);
                DeviceTriggeredAllActivity.this.f55502d.s(list);
            }
        }
    }

    private void hh() {
        setToolbarTitle(R.string.notification_device_status);
        this.f55500b = (TextView) findViewById(R.id.tv_no_device);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.f55501c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        TriggeredDeviceTypeListAdapter triggeredDeviceTypeListAdapter = new TriggeredDeviceTypeListAdapter(this);
        this.f55502d = triggeredDeviceTypeListAdapter;
        this.f55501c.setAdapter(triggeredDeviceTypeListAdapter);
        this.f55502d.t(this);
    }

    private void ih() {
        this.f55499a.y().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_device_triggered_all);
        this.f55499a = (MessagePushViewModel) ViewModelProviders.of(this).get(MessagePushViewModel.class);
        hh();
        ih();
    }

    @Override // com.tplink.iot.adapter.notification.TriggeredDeviceTypeListAdapter.c
    public void v8(int i11, String str) {
        Intent intent = new Intent(this, (Class<?>) TriggeredDeviceTypeActivity.class);
        intent.putExtra("device_type", i11);
        intent.putExtra("device_type_name", str);
        startActivity(intent);
    }
}
