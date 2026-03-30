package com.tplink.iot.view.cloudconnect;

import ac0.a;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.viewmodel.cloudconnect.CloudConnectViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.bean.ThingDevice;
import java.util.Iterator;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class CloudConnectSuccessActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f49507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudConnectViewModel f49508b;

    private void gh() {
        setResult(-1);
        finish();
    }

    private void hh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f49507a = intent.getStringExtra("device_id_md5");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih(n<List<ThingDevice>> nVar) {
        List<ThingDevice> listA;
        if (nVar != null) {
            f0.j();
            if (nVar.b() != 0 || (listA = nVar.a()) == null || listA.isEmpty()) {
                return;
            }
            Iterator<ThingDevice> it = listA.iterator();
            while (it.hasNext()) {
                if (a.h(it.next().getThingName()).equals(this.f49507a)) {
                    this.f49508b.D();
                    qb0.a.f("CloudConnectSuccess", "Find IoT Thing");
                    return;
                }
            }
        }
    }

    private void subscribeToViewModel() {
        this.f49508b.t().observe(this, new Observer() { // from class: xu.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                qb0.a.q("CloudConnectSuccess", "AllIoTDeviceListLiveData update");
            }
        });
        this.f49508b.A().observe(this, new Observer() { // from class: xu.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f92904a.ih((n) obj);
            }
        });
    }

    protected void jh() {
        ((Button) findViewById(R.id.btn_done)).setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(R.id.iv_connect_cloud_success);
        if (m.i()) {
            imageView.setImageResource(R.drawable.connect_cloud_success);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        gh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_done || id2 == R.id.img_back) {
            gh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_cloud_connect_success);
        hh();
        this.f49508b = (CloudConnectViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.f49507a)).get(CloudConnectViewModel.class);
        jh();
        subscribeToViewModel();
    }
}
