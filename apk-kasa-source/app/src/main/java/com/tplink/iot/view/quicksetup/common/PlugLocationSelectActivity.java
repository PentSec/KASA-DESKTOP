package com.tplink.iot.view.quicksetup.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.PlugLocationAdapter;
import com.tplink.iot.adapter.quicksetup.SelectLocationBean;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class PlugLocationSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f56220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f56221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EnumDeviceNicknameType f56222c;

    class a implements qp.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f56223a;

        a(ArrayList arrayList) {
            this.f56223a = arrayList;
        }

        @Override // qp.e
        public void c(View view, int i11) {
            PlugLocationSelectActivity.this.f56222c = ((SelectLocationBean) this.f56223a.get(i11)).getLocation();
            if (PlugLocationSelectActivity.this.f56222c == null || PlugLocationSelectActivity.this.f56222c == EnumDeviceNicknameType.CUSTOM) {
                PlugLocationSelectActivity.this.ih();
            }
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56220a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f56221b = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        com.tplink.iot.view.quicksetup.base.j.G(this, PlugLocationCustomActivity.class, this.f56220a, this.f56221b);
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.device_place_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ArrayList arrayList = new ArrayList();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            arrayList.add(new SelectLocationBean(enumDeviceNicknameType));
        }
        this.f56222c = ((SelectLocationBean) arrayList.get(0)).getLocation();
        ((SelectLocationBean) arrayList.get(0)).setSelect(true);
        PlugLocationAdapter plugLocationAdapter = new PlugLocationAdapter(this, arrayList);
        recyclerView.setAdapter(plugLocationAdapter);
        plugLocationAdapter.o(new a(arrayList));
        ((Button) findViewById(R.id.btn_bottom)).setOnClickListener(this);
    }

    private void jh(EnumDeviceNicknameType enumDeviceNicknameType) {
        this.f56221b.setLocation(enumDeviceNicknameType.getName());
        com.tplink.iot.view.quicksetup.base.j.G(this, PlugIconSelectActivity.class, this.f56220a, this.f56221b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_bottom) {
            if (id2 != R.id.img_back) {
                return;
            }
            finish();
        } else {
            EnumDeviceNicknameType enumDeviceNicknameType = this.f56222c;
            if (enumDeviceNicknameType == null || enumDeviceNicknameType == EnumDeviceNicknameType.CUSTOM) {
                ih();
            } else {
                jh(enumDeviceNicknameType);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_plug_location_select);
        hh();
        initView();
    }
}
