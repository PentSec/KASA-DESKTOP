package com.tplink.libwidgetui.bulbwidget;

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
import com.tplink.hellotp.appwidget.preset.PresetAppWidgetProvider;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libwidgetui.common.DeviceWidgetRecyclerviewAdapter;
import com.tplink.libwidgetui.common.DividerItemDecoration;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;
import ed0.b;
import ed0.e;
import java.util.List;
import zc0.c;
import zc0.d;

/* JADX INFO: loaded from: classes6.dex */
public class BulbWidgetConfigureActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f71417g = "BulbWidgetConfigureActivity";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71418a = PresetAppWidgetProvider.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f71419b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f71420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f71421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ImageView f71422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Button f71423f;

    class a implements DeviceWidgetRecyclerviewAdapter.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f71424a;

        a(List list) {
            this.f71424a = list;
        }

        @Override // com.tplink.libwidgetui.common.DeviceWidgetRecyclerviewAdapter.b
        public void a(View view, int i11, boolean z11) {
            qb0.a.d(BulbWidgetConfigureActivity.f71417g, "finalDevices getDeviceName click" + ((BaseALIoTDevice) this.f71424a.get(i11)).getDeviceName());
            e.s(BulbWidgetConfigureActivity.this.getApplicationContext(), BulbWidgetConfigureActivity.this.f71419b, ((BaseALIoTDevice) this.f71424a.get(i11)).getDeviceId());
            qb0.a.d(BulbWidgetConfigureActivity.f71417g, "finalDevices getDeviceIdMD5 click" + ((BaseALIoTDevice) this.f71424a.get(i11)).getDeviceIdMD5());
            BulbWidgetConfigureActivity.this.f71423f.setEnabled(z11);
        }
    }

    private void b() {
        PresetAppWidgetProvider.Z(getApplicationContext(), this.f71419b);
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", this.f71419b);
        setResult(-1, intent);
        finish();
    }

    public static Intent c(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) BulbWidgetConfigureActivity.class);
        intent.putExtra("appWidgetId", i11);
        intent.setAction("android.appwidget.action.APPWIDGET_CONFIGURE");
        intent.setFlags(268435456);
        intent.setData(Uri.parse(intent.toUri(1)));
        return intent;
    }

    private void d(List<BaseALIoTDevice> list) {
        RecyclerView recyclerView = (RecyclerView) findViewById(d.tapo_device_widget_choose_recyclerview);
        List<BaseALIoTDevice> listT = ad0.a.t(list);
        if (listT.size() == 0) {
            qb0.a.d(f71417g, "devices == null");
            setContentView(m.i() ? zc0.e.kasa_widget_nodevices_page : zc0.e.tapo_widget_nodevices_page);
            TextView textView = (TextView) findViewById(d.widget_nodevice_finish_button);
            this.f71421d = textView;
            textView.setOnClickListener(this);
            return;
        }
        qb0.a.d(f71417g, "devices size  " + listT.size());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f71419b = extras.getInt("appWidgetId", 0);
        }
        recyclerView.addItemDecoration(new DividerItemDecoration(this, 1, c.widgetui_list_divider_with_margin_20));
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        DeviceWidgetRecyclerviewAdapter deviceWidgetRecyclerviewAdapter = new DeviceWidgetRecyclerviewAdapter(this, listT, new a(listT));
        List<SimpleSectionedRecyclerViewAdapter.c> listM = ad0.a.m(listT, getApplicationContext());
        SimpleSectionedRecyclerViewAdapter.c[] cVarArr = new SimpleSectionedRecyclerViewAdapter.c[listM.size()];
        SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = new SimpleSectionedRecyclerViewAdapter(this, zc0.e.widget_common_picker_header_item, d.header, deviceWidgetRecyclerviewAdapter);
        simpleSectionedRecyclerViewAdapter.r((SimpleSectionedRecyclerViewAdapter.c[]) listM.toArray(cVarArr));
        recyclerView.setAdapter(simpleSectionedRecyclerViewAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f71420c) {
            b.f(view.getContext());
            qb0.a.d(f71417g, "login in");
            finish();
        } else if (view == this.f71422e) {
            finish();
        } else if (view == this.f71423f) {
            b();
        } else if (view == this.f71421d) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!j80.b.b()) {
            setContentView(m.i() ? zc0.e.kasa_widget_needsignin_page : zc0.e.tapo_widget_needsignin_page);
            TextView textView = (TextView) findViewById(d.widget_login_page_go_to_tapo);
            this.f71420c = textView;
            textView.setOnClickListener(this);
            return;
        }
        List<BaseALIoTDevice> listB = b.b();
        setContentView(m.i() ? zc0.e.kasa_device_widget_choose : zc0.e.tapo_device_widget_choose);
        ImageView imageView = (ImageView) findViewById(d.tapo_device_widget_choose_back);
        this.f71422e = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(d.finish_configure_button);
        this.f71423f = button;
        button.setOnClickListener(this);
        this.f71423f.setEnabled(false);
        d(listB);
    }
}
