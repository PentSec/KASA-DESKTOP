package com.tplink.iot.view.group.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.adapter.iotbulb.BrightnessPresetAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes5.dex */
public class GroupBulbBrightnessPresetActivity extends BaseActivity implements BrightnessPresetAdapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f50277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BrightnessPresetAdapter f50278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GroupSettingViewModel f50279c;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoH = GroupBulbBrightnessPresetActivity.this.f50279c.H(list, GroupBulbBrightnessPresetActivity.this.f50277a);
            if (groupInfoH != null) {
                GroupBulbBrightnessPresetActivity.this.f50278b.r(g80.e.c(groupInfoH));
                GroupBulbBrightnessPresetActivity groupBulbBrightnessPresetActivity = GroupBulbBrightnessPresetActivity.this;
                groupBulbBrightnessPresetActivity.setToolbarTitle(groupBulbBrightnessPresetActivity.ih(groupBulbBrightnessPresetActivity.f50278b.p()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ih(int i11) {
        return getString(R.string.bulb_settings_brightness_preset) + String.format("%s%d%s%d%s", "(", Integer.valueOf(i11), MqttTopic.TOPIC_LEVEL_SEPARATOR, 5, ")");
    }

    public static void jh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) GroupBulbBrightnessPresetActivity.class);
        intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str);
        context.startActivity(intent);
    }

    private void kh() {
        this.f50279c.W(this.f50277a, this.f50278b.q());
    }

    private void lh() {
        this.f50279c.I().observe(this, new a());
    }

    @Override // com.tplink.iot.adapter.iotbulb.BrightnessPresetAdapter.f
    public void db(int i11) {
        setToolbarTitle(ih(i11));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        kh();
        super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_bulb_brightness_preset);
        this.f50277a = getIntent().getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        this.f50279c = (GroupSettingViewModel) ViewModelProviders.of(this).get(GroupSettingViewModel.class);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        BrightnessPresetAdapter brightnessPresetAdapter = new BrightnessPresetAdapter();
        this.f50278b = brightnessPresetAdapter;
        brightnessPresetAdapter.s(this);
        setToolbarTitle(ih(this.f50278b.p()));
        recyclerView.setAdapter(this.f50278b);
        lh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            kh();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
