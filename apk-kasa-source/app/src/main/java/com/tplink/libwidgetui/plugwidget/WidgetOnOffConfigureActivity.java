package com.tplink.libwidgetui.plugwidget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.appwidget.onoff.OnOffAppWidgetProvider;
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
public class WidgetOnOffConfigureActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f71527g = "WidgetOnOffConfigureActivity";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f71528a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f71529b = OnOffAppWidgetProvider.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f71530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f71531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ImageView f71532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Button f71533f;

    class a implements DeviceWidgetRecyclerviewAdapter.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f71534a;

        a(List list) {
            this.f71534a = list;
        }

        @Override // com.tplink.libwidgetui.common.DeviceWidgetRecyclerviewAdapter.b
        public void a(View view, int i11, boolean z11) {
            qb0.a.d(WidgetOnOffConfigureActivity.f71527g, "finalDevices getDeviceName click" + ((BaseALIoTDevice) this.f71534a.get(i11)).getDeviceName());
            e.r(WidgetOnOffConfigureActivity.this.getApplicationContext(), WidgetOnOffConfigureActivity.this.f71528a, ((BaseALIoTDevice) this.f71534a.get(i11)).getDeviceId());
            qb0.a.d(WidgetOnOffConfigureActivity.f71527g, "finalDevices getDeviceIdMD5 click" + ((BaseALIoTDevice) this.f71534a.get(i11)).getDeviceIdMD5());
            WidgetOnOffConfigureActivity.this.f71533f.setEnabled(z11);
        }
    }

    private void fh() {
        OnOffAppWidgetProvider.J(getApplicationContext(), this.f71528a);
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", this.f71528a);
        setResult(-1, intent);
        finish();
    }

    public static Intent gh(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) WidgetOnOffConfigureActivity.class);
        intent.putExtra("appWidgetId", i11);
        intent.setAction("android.appwidget.action.APPWIDGET_CONFIGURE");
        intent.setFlags(268435456);
        intent.setData(Uri.parse(intent.toUri(1)));
        return intent;
    }

    private void hh(List<BaseALIoTDevice> list) {
        RecyclerView recyclerView = (RecyclerView) findViewById(d.tapo_device_widget_choose_recyclerview);
        List<BaseALIoTDevice> listD = hd0.a.d(list);
        if (listD.size() == 0) {
            qb0.a.d(f71527g, "devices == null");
            setContentView(m.i() ? zc0.e.kasa_widget_nodevices_page : zc0.e.tapo_widget_nodevices_page);
            TextView textView = (TextView) findViewById(d.widget_nodevice_finish_button);
            this.f71531d = textView;
            textView.setOnClickListener(this);
            return;
        }
        qb0.a.d(f71527g, "devices size  " + list.size());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f71528a = extras.getInt("appWidgetId", 0);
        }
        recyclerView.addItemDecoration(new DividerItemDecoration(this, 1, c.widgetui_list_divider_with_margin_20));
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        DeviceWidgetRecyclerviewAdapter deviceWidgetRecyclerviewAdapter = new DeviceWidgetRecyclerviewAdapter(this, listD, new a(listD));
        List<SimpleSectionedRecyclerViewAdapter.c> listB = hd0.a.b(listD, getApplicationContext());
        SimpleSectionedRecyclerViewAdapter.c[] cVarArr = new SimpleSectionedRecyclerViewAdapter.c[listB.size()];
        SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = new SimpleSectionedRecyclerViewAdapter(this, zc0.e.widget_common_picker_header_item, d.header, deviceWidgetRecyclerviewAdapter);
        simpleSectionedRecyclerViewAdapter.r((SimpleSectionedRecyclerViewAdapter.c[]) listB.toArray(cVarArr));
        recyclerView.setAdapter(simpleSectionedRecyclerViewAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f71530c) {
            qb0.a.d(f71527g, "login in");
            b.f(view.getContext());
            finish();
        } else if (view == this.f71532e) {
            finish();
        } else if (view == this.f71533f) {
            fh();
        } else if (view == this.f71531d) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!j80.b.b()) {
            setContentView(m.i() ? zc0.e.kasa_widget_needsignin_page : zc0.e.tapo_widget_needsignin_page);
            TextView textView = (TextView) findViewById(d.widget_login_page_go_to_tapo);
            this.f71530c = textView;
            textView.setOnClickListener(this);
            return;
        }
        List<BaseALIoTDevice> listB = b.b();
        setContentView(m.i() ? zc0.e.kasa_device_widget_choose : zc0.e.tapo_device_widget_choose);
        ImageView imageView = (ImageView) findViewById(d.tapo_device_widget_choose_back);
        this.f71532e = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(d.finish_configure_button);
        this.f71533f = button;
        button.setOnClickListener(this);
        this.f71533f.setEnabled(false);
        hh(listB);
    }
}
