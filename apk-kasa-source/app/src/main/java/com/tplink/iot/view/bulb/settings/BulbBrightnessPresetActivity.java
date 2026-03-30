package com.tplink.iot.view.bulb.settings;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.e;
import com.tplink.iot.adapter.iotbulb.BrightnessPresetAdapter;
import com.tplink.iot.viewmodel.iotbulb.BulbSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.Iterator;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import uo.c;

/* JADX INFO: loaded from: classes5.dex */
public class BulbBrightnessPresetActivity extends BaseActivity implements BrightnessPresetAdapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f49454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BrightnessPresetAdapter f49455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BulbSettingViewModel f49456c;

    class a implements Observer<List<Integer>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
            BulbBrightnessPresetActivity.this.f49455b.r(list);
            BulbBrightnessPresetActivity bulbBrightnessPresetActivity = BulbBrightnessPresetActivity.this;
            bulbBrightnessPresetActivity.setToolbarTitle(bulbBrightnessPresetActivity.gh(bulbBrightnessPresetActivity.f49455b.p()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gh(int i11) {
        return getString(R.string.bulb_settings_brightness_preset) + String.format("%s%d%s%d%s", "(", Integer.valueOf(i11), MqttTopic.TOPIC_LEVEL_SEPARATOR, 5, ")");
    }

    private void hh() {
        e eVar = new e();
        List<Integer> listQ = this.f49455b.q();
        if (listQ != null && !listQ.isEmpty()) {
            Iterator<Integer> it = listQ.iterator();
            while (it.hasNext()) {
                eVar.p(it.next());
            }
        }
        c.a(this.f49454a, eVar);
    }

    private void ih() {
        hh();
        this.f49456c.L(this.f49455b.q());
    }

    private void jh() {
        this.f49456c.z().observe(this, new a());
    }

    @Override // com.tplink.iot.adapter.iotbulb.BrightnessPresetAdapter.f
    public void db(int i11) {
        setToolbarTitle(gh(i11));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ih();
        super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bulb_brightness_preset);
        this.f49454a = getIntent().getStringExtra("device_id_md5");
        this.f49456c = (BulbSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49454a)).get(BulbSettingViewModel.class);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        BrightnessPresetAdapter brightnessPresetAdapter = new BrightnessPresetAdapter();
        this.f49455b = brightnessPresetAdapter;
        brightnessPresetAdapter.s(this);
        setToolbarTitle(gh(this.f49455b.p()));
        recyclerView.setAdapter(this.f49455b);
        jh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            ih();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
