package com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsLocationSelectBinding;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import java.util.List;
import qp.e;
import s7.b;
import uo.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApQsLocationSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutKasaOnboardingQsLocationSelectBinding f44544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupInfoBundle f44545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f44546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f44547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<RoomInfo> f44548e;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (KasaSoftApQsLocationSelectActivity.this.f44548e == null || KasaSoftApQsLocationSelectActivity.this.f44548e.isEmpty()) {
                return;
            }
            if (i11 < KasaSoftApQsLocationSelectActivity.this.f44548e.size()) {
                KasaSoftApQsLocationSelectActivity kasaSoftApQsLocationSelectActivity = KasaSoftApQsLocationSelectActivity.this;
                kasaSoftApQsLocationSelectActivity.f44547d = ((RoomInfo) kasaSoftApQsLocationSelectActivity.f44548e.get(i11)).getName();
            } else if (i11 == KasaSoftApQsLocationSelectActivity.this.f44548e.size()) {
                KasaSoftApQsLocationSelectActivity.this.ih();
            }
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44545b = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f44546c = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        ix.a.b(this, KasaSoftApQsLocationCustomActivity.class, this.f44545b, this.f44546c);
    }

    private void initData() {
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class);
        List<RoomInfo> rooms = tPIoTClientManager.i1() != null ? tPIoTClientManager.i1().getRooms() : null;
        this.f44548e = rooms;
        if (rooms == null || rooms.isEmpty()) {
            return;
        }
        this.f44547d = this.f44548e.get(0).getName();
    }

    private void initView() {
        this.f44544a.d(this);
        RecyclerView recyclerView = this.f44544a.f37394e;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        initData();
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(this, this.f44548e, 0);
        recyclerView.setAdapter(roomLocationAdapter);
        roomLocationAdapter.q(new a());
    }

    private void jh(String str) {
        this.f44546c.setLocation(str);
        ix.a.b(this, KasaSoftApQsAvatarActivity.class, this.f44545b, this.f44546c);
        s.m(this.f44545b.getDeviceType(), this.f44545b.getDeviceModel(), this.f44545b.getDeviceIdMD5(), str, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_with_progress) {
            jh(this.f44547d);
        } else {
            if (id2 != R.id.image_nav_back) {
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
        this.f44544a = (LayoutKasaOnboardingQsLocationSelectBinding) DataBindingUtil.setContentView(this, R.layout.layout_kasa_onboarding_qs_location_select);
        hh();
        initView();
    }
}
