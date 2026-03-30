package com.tplink.iot.kasadevices.common.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.kasadevicescommon.iotcommon.adapter.KasaIoTSettingAvatarAdapter;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingAvatarViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class IoTSettingAvatarKasaUIActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTSettingAvatarViewModel f42344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ot.a> f42345b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaIoTSettingAvatarAdapter f42346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f42348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Button f42349f;

    private void eh() {
        String string;
        setToolbarTitle(R.string.customize_icon_title);
        TextView textView = (TextView) findViewById(R.id.portrait_desc);
        if (this.f42344a.y()) {
            string = getResources().getString(R.string.customize_icon_message, getString(R.string.smart_sensor_tapo));
            if (this.f42344a.w()) {
                string = getResources().getString(R.string.customize_icon_message, getString(R.string.smart_button));
            }
        } else {
            string = getResources().getString(R.string.customize_icon_message, this.f42344a.t().getDisplayString(getApplicationContext()));
        }
        textView.setText(string);
        Button button = (Button) findViewById(R.id.save_btn);
        this.f42349f = button;
        button.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        this.f42347d = this.f42344a.p();
        boolean z11 = false;
        for (String str : this.f42344a.q()) {
            ot.a aVar = new ot.a(str, false);
            if (!TextUtils.isEmpty(this.f42347d) && this.f42347d.equals(str)) {
                aVar.c(true);
                z11 = true;
            }
            this.f42345b.add(aVar);
        }
        if (!z11) {
            this.f42345b.get(0).c(true);
        }
        KasaIoTSettingAvatarAdapter kasaIoTSettingAvatarAdapter = new KasaIoTSettingAvatarAdapter(this.f42345b, this.f42344a.s(), this.f42344a.r(), this.f42344a.v());
        this.f42346c = kasaIoTSettingAvatarAdapter;
        recyclerView.setAdapter(kasaIoTSettingAvatarAdapter);
    }

    private void fh() {
        this.f42344a.z(this.f42346c.q());
        uo.i.f(this.f42348e, this.f42346c.q());
        Intent intent = new Intent();
        intent.putExtra("switch", this.f42346c.q());
        setResult(122, intent);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.save_btn) {
            fh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_iot_setting_avatar_kasa_style);
        Intent intent = getIntent();
        if (intent != null) {
            this.f42348e = intent.getStringExtra("device_id_md5");
        }
        this.f42344a = (IoTSettingAvatarViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.f42348e)).get(IoTSettingAvatarViewModel.class);
        eh();
    }
}
