package com.tplink.libwidgetui.switchwidget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.appwidget.switches.FanAppWidgetProvider;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libwidgetui.common.DeviceWidgetRecyclerviewAdapter;
import com.tplink.libwidgetui.common.DividerItemDecoration;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;
import ed0.b;
import ed0.e;
import java.util.ArrayList;
import java.util.List;
import zc0.c;
import zc0.d;
import zc0.g;

/* JADX INFO: loaded from: classes6.dex */
public class SwitchFanWidgetConfigureActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f71551g = "SwitchFanWidgetConfigureActivity";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71552a = FanAppWidgetProvider.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f71553b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f71554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f71555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ImageView f71556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Button f71557f;

    class a implements DeviceWidgetRecyclerviewAdapter.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f71558a;

        a(List list) {
            this.f71558a = list;
        }

        @Override // com.tplink.libwidgetui.common.DeviceWidgetRecyclerviewAdapter.b
        public void a(View view, int i11, boolean z11) {
            qb0.a.d(SwitchFanWidgetConfigureActivity.f71551g, "finalDevices getDeviceName click" + ((BaseALIoTDevice) this.f71558a.get(i11)).getDeviceName());
            e.q(SwitchFanWidgetConfigureActivity.this.getApplicationContext(), SwitchFanWidgetConfigureActivity.this.f71553b, ((BaseALIoTDevice) this.f71558a.get(i11)).getDeviceId());
            qb0.a.d(SwitchFanWidgetConfigureActivity.f71551g, "finalDevices getDeviceIdMD5 click" + ((BaseALIoTDevice) this.f71558a.get(i11)).getDeviceIdMD5());
            SwitchFanWidgetConfigureActivity.this.f71557f.setEnabled(z11);
        }
    }

    private void b() {
        FanAppWidgetProvider.I(getApplicationContext(), this.f71553b);
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", this.f71553b);
        setResult(-1, intent);
        finish();
    }

    public static Intent c(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) SwitchFanWidgetConfigureActivity.class);
        intent.putExtra("appWidgetId", i11);
        intent.setAction("android.appwidget.action.APPWIDGET_CONFIGURE");
        intent.setFlags(268435456);
        intent.setData(Uri.parse(intent.toUri(1)));
        return intent;
    }

    private void d(List<BaseALIoTDevice> list) {
        RecyclerView recyclerView = (RecyclerView) findViewById(d.tapo_device_widget_choose_recyclerview);
        List<BaseALIoTDevice> listA = kd0.a.f80774a.a(list);
        if (listA.size() == 0) {
            qb0.a.d(f71551g, "devices == null");
            setContentView(m.i() ? zc0.e.kasa_widget_nodevices_page : zc0.e.tapo_widget_nodevices_page);
            TextView textView = (TextView) findViewById(d.widget_nodevice_finish_button);
            this.f71555d = textView;
            textView.setOnClickListener(this);
            return;
        }
        qb0.a.d(f71551g, "devices size  " + listA.size());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f71553b = extras.getInt("appWidgetId", 0);
        }
        recyclerView.addItemDecoration(new DividerItemDecoration(this, 1, c.widgetui_list_divider_with_margin_20));
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        DeviceWidgetRecyclerviewAdapter deviceWidgetRecyclerviewAdapter = new DeviceWidgetRecyclerviewAdapter(this, listA, new a(listA));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(0, getString(g.iot_switches)));
        SimpleSectionedRecyclerViewAdapter.c[] cVarArr = new SimpleSectionedRecyclerViewAdapter.c[arrayList.size()];
        SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = new SimpleSectionedRecyclerViewAdapter(this, zc0.e.widget_common_picker_header_item, d.header, deviceWidgetRecyclerviewAdapter);
        simpleSectionedRecyclerViewAdapter.r((SimpleSectionedRecyclerViewAdapter.c[]) arrayList.toArray(cVarArr));
        recyclerView.setAdapter(simpleSectionedRecyclerViewAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f71554c) {
            b.f(view.getContext());
            qb0.a.d(f71551g, "login in");
            finish();
        } else if (view == this.f71556e) {
            finish();
        } else if (view == this.f71557f) {
            b();
        } else if (view == this.f71555d) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!j80.b.b()) {
            setContentView(m.i() ? zc0.e.kasa_widget_needsignin_page : zc0.e.tapo_widget_needsignin_page);
            TextView textView = (TextView) findViewById(d.widget_login_page_go_to_tapo);
            this.f71554c = textView;
            textView.setOnClickListener(this);
            return;
        }
        List<BaseALIoTDevice> listB = b.b();
        setContentView(m.i() ? zc0.e.kasa_device_widget_choose : zc0.e.tapo_device_widget_choose);
        ImageView imageView = (ImageView) findViewById(d.tapo_device_widget_choose_back);
        this.f71556e = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(d.finish_configure_button);
        this.f71557f = button;
        button.setOnClickListener(this);
        this.f71557f.setEnabled(false);
        d(listB);
    }
}
