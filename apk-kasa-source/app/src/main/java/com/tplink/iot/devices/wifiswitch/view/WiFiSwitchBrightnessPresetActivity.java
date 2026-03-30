package com.tplink.iot.devices.wifiswitch.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iotbulb.BrightnessPresetAdapter;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import uo.v;

/* JADX INFO: compiled from: WiFiSwitchBrightnessPresetActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0016\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/WiFiSwitchBrightnessPresetActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/adapter/iotbulb/BrightnessPresetAdapter$f;", "", "presetNum", "", "hh", "Lpf0/j;", "kh", "jh", "", "presetList", "ih", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "itemCount", "db", "onBackPressed", "a", "Ljava/lang/String;", "deviceIdMD5", "Lcom/tplink/iot/adapter/iotbulb/BrightnessPresetAdapter;", "b", "Lcom/tplink/iot/adapter/iotbulb/BrightnessPresetAdapter;", "mAdapter", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "c", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchBrightnessPresetActivity extends BaseActivity implements BrightnessPresetAdapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BrightnessPresetAdapter mAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private WiFiSwitchSettingsViewModel mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f41859d = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public final String hh(int presetNum) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getString(R.string.bulb_settings_brightness_preset));
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%s%d%s%d%s", Arrays.copyOf(new Object[]{"(", Integer.valueOf(presetNum), MqttTopic.TOPIC_LEVEL_SEPARATOR, 5, ")"}, 5));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        sb2.append(str);
        return sb2.toString();
    }

    private final void ih(List<Integer> list) {
        com.google.gson.e eVar = new com.google.gson.e();
        if (!list.isEmpty()) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                eVar.p(Integer.valueOf(it.next().intValue()));
            }
        }
        v.b(this.deviceIdMD5, eVar);
    }

    private final void jh() {
        List<Integer> listQ;
        BrightnessPresetAdapter brightnessPresetAdapter = this.mAdapter;
        if (brightnessPresetAdapter == null || (listQ = brightnessPresetAdapter.q()) == null) {
            return;
        }
        ih(listQ);
        WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel = this.mViewModel;
        if (wiFiSwitchSettingsViewModel != null) {
            wiFiSwitchSettingsViewModel.e1(listQ);
        }
    }

    private final void kh() {
        LiveData<List<Integer>> liveDataB0;
        WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel = this.mViewModel;
        if (wiFiSwitchSettingsViewModel == null || (liveDataB0 = wiFiSwitchSettingsViewModel.B0()) == null) {
            return;
        }
        final yf0.l<List<? extends Integer>, pf0.j> lVar = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchBrightnessPresetActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends Integer> list) {
                invoke2((List<Integer>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Integer> list) {
                BrightnessPresetAdapter brightnessPresetAdapter = this.this$0.mAdapter;
                if (brightnessPresetAdapter != null) {
                    WiFiSwitchBrightnessPresetActivity wiFiSwitchBrightnessPresetActivity = this.this$0;
                    brightnessPresetAdapter.r(list);
                    wiFiSwitchBrightnessPresetActivity.setToolbarTitle(wiFiSwitchBrightnessPresetActivity.hh(brightnessPresetAdapter.p()));
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchBrightnessPresetActivity.lh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.adapter.iotbulb.BrightnessPresetAdapter.f
    public void db(int i11) {
        setToolbarTitle(hh(i11));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        jh();
        super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bulb_brightness_preset);
        this.deviceIdMD5 = getIntent().getStringExtra("device_id_md5");
        this.mViewModel = (WiFiSwitchSettingsViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.deviceIdMD5)).get(WiFiSwitchSettingsViewModel.class);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        BrightnessPresetAdapter brightnessPresetAdapter = new BrightnessPresetAdapter();
        this.mAdapter = brightnessPresetAdapter;
        brightnessPresetAdapter.s(this);
        setToolbarTitle(hh(brightnessPresetAdapter.p()));
        recyclerView.setAdapter(brightnessPresetAdapter);
        kh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "menu");
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == 16908332) {
            jh();
        }
        return super.onOptionsItemSelected(item);
    }
}
