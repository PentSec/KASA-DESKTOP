package com.tplink.iot.kasadevices.kasaswitch.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SortPresetsActivity extends BaseActivity implements BrightnessPresetKasaStyleAdapter.j, BrightnessPresetKasaStyleAdapter.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BrightnessPresetKasaStyleAdapter f42921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemTouchHelper f42922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WiFiSwitchSettingsViewModel f42923c;

    class a implements Observer<List<Integer>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Integer> list) {
            SortPresetsActivity.this.f42921a.u(list);
        }
    }

    private void fh() {
        this.f42923c.B0().observe(this, new a());
    }

    private void gh() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        this.f42923c.e1(this.f42921a.s());
        finish();
    }

    private void initView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = new BrightnessPresetKasaStyleAdapter();
        this.f42921a = brightnessPresetKasaStyleAdapter;
        brightnessPresetKasaStyleAdapter.w(this);
        this.f42921a.x(this);
        this.f42921a.v(1);
        recyclerView.setAdapter(this.f42921a);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelperCallback2(this.f42921a));
        this.f42922b = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter.j
    public void Z9(BrightnessPresetKasaStyleAdapter.ItemViewHolder itemViewHolder) {
        this.f42922b.startDrag(itemViewHolder);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_switch_brightness_preset_kasa_style);
        this.f42923c = (WiFiSwitchSettingsViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, getIntent().getStringExtra("device_id_md5"))).get(WiFiSwitchSettingsViewModel.class);
        setToolbarTitle(R.string.bulb_settings_brightness_preset);
        initView();
        fh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_done, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_done) {
            gh();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter.i
    public void y1(int i11) {
        this.f42923c.e1(this.f42921a.s());
    }
}
