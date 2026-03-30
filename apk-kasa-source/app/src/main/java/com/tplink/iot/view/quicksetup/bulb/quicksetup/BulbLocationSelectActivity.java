package com.tplink.iot.view.quicksetup.bulb.quicksetup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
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
public class BulbLocationSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f56072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f56073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f56074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<RoomInfo> f56075d;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (BulbLocationSelectActivity.this.f56075d == null || BulbLocationSelectActivity.this.f56075d.isEmpty()) {
                return;
            }
            if (i11 < BulbLocationSelectActivity.this.f56075d.size()) {
                BulbLocationSelectActivity bulbLocationSelectActivity = BulbLocationSelectActivity.this;
                bulbLocationSelectActivity.f56074c = ((RoomInfo) bulbLocationSelectActivity.f56075d.get(i11)).getName();
            } else if (i11 == BulbLocationSelectActivity.this.f56075d.size()) {
                BulbLocationSelectActivity.this.ih();
            }
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56072a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f56073b = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        List<RoomInfo> list = this.f56075d;
        if (list == null || !b.a(list.size())) {
            ix.a.b(this, BulbLocationCustomActivity.class, this.f56072a, this.f56073b);
        } else {
            b.b(this);
        }
    }

    private void initData() {
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        List<RoomInfo> rooms = tPIoTClientManager.i1() != null ? tPIoTClientManager.i1().getRooms() : null;
        this.f56075d = rooms;
        if (rooms == null || rooms.isEmpty()) {
            return;
        }
        this.f56074c = this.f56075d.get(0).getName();
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.device_place_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        initData();
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(this, this.f56075d, 0);
        recyclerView.setAdapter(roomLocationAdapter);
        roomLocationAdapter.q(new a());
        ((Button) findViewById(R.id.btn_bottom)).setOnClickListener(this);
    }

    private void jh(String str) {
        this.f56073b.setLocation(str);
        ix.a.b(this, BulbIconSelectActivity.class, this.f56072a, this.f56073b);
        s.m(this.f56072a.getDeviceType(), this.f56072a.getDeviceModel(), this.f56072a.getDeviceIdMD5(), str, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            jh(this.f56074c);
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
