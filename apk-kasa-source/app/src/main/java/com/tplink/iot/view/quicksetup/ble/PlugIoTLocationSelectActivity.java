package com.tplink.iot.view.quicksetup.ble;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.PlugIconSelectActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import java.util.List;
import ky.b;
import qp.e;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class PlugIoTLocationSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f55756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f55757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<RoomInfo> f55759d;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (PlugIoTLocationSelectActivity.this.f55759d == null || PlugIoTLocationSelectActivity.this.f55759d.isEmpty()) {
                return;
            }
            if (i11 < PlugIoTLocationSelectActivity.this.f55759d.size()) {
                PlugIoTLocationSelectActivity plugIoTLocationSelectActivity = PlugIoTLocationSelectActivity.this;
                plugIoTLocationSelectActivity.f55758c = ((RoomInfo) plugIoTLocationSelectActivity.f55759d.get(i11)).getName();
            } else if (i11 == PlugIoTLocationSelectActivity.this.f55759d.size()) {
                PlugIoTLocationSelectActivity.this.ih();
            }
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55756a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f55757b = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        List<RoomInfo> list = this.f55759d;
        if (list == null || !b.a(list.size())) {
            j.G(this, PlugIoTLocationCustomActivity.class, this.f55756a, this.f55757b);
        } else {
            b.b(this);
        }
    }

    private void initData() {
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        List<RoomInfo> rooms = tPIoTClientManager.i1() != null ? tPIoTClientManager.i1().getRooms() : null;
        this.f55759d = rooms;
        if (rooms == null || rooms.isEmpty()) {
            return;
        }
        this.f55758c = this.f55759d.get(0).getName();
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.device_place_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        initData();
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(this, this.f55759d, 0);
        recyclerView.setAdapter(roomLocationAdapter);
        roomLocationAdapter.q(new a());
        ((Button) findViewById(R.id.btn_bottom)).setOnClickListener(this);
    }

    private void jh(String str) {
        this.f55757b.setLocation(str);
        j.G(this, PlugIconSelectActivity.class, this.f55756a, this.f55757b);
        kh(str);
    }

    private void kh(String str) {
        QuickSetupInfoBean quickSetupInfoBean = this.f55756a;
        if (quickSetupInfoBean != null) {
            s.m(quickSetupInfoBean.getDeviceType(), this.f55756a.getDeviceModel(), this.f55756a.getDeviceIdMD5(), str, false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            jh(this.f55758c);
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_plug_location_select);
        hh();
        initView();
    }
}
