package com.tplink.iot.kasadevices.common.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.kasadevices.common.adapter.RoomLocationKasaStyleAdapter;
import com.tplink.iot.viewmodel.iotcommon.IoTDeviceLocationViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TapoIoTSettingLocationSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<RoomInfo> f42416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IoTDeviceLocationViewModel f42417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42420e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RoomLocationKasaStyleAdapter f42421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f42422g;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (bool != null) {
                if (bool.booleanValue()) {
                    TapoIoTSettingLocationSelectActivity.this.finish();
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(TapoIoTSettingLocationSelectActivity.this, R.string.operation_failed_try_again);
                }
            }
        }
    }

    class b implements qp.e {
        b() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (TapoIoTSettingLocationSelectActivity.this.f42416a == null || TapoIoTSettingLocationSelectActivity.this.f42416a.isEmpty() || i11 >= TapoIoTSettingLocationSelectActivity.this.f42416a.size()) {
                TapoIoTSettingLocationSelectActivity.this.lh();
                return;
            }
            TapoIoTSettingLocationSelectActivity.this.f42420e = i11;
            TapoIoTSettingLocationSelectActivity tapoIoTSettingLocationSelectActivity = TapoIoTSettingLocationSelectActivity.this;
            tapoIoTSettingLocationSelectActivity.nh(tapoIoTSettingLocationSelectActivity.jh());
        }
    }

    private void initData() {
        List<RoomInfo> list;
        List<RoomInfo> listY = this.f42417b.y();
        this.f42416a = listY;
        if (listY == null) {
            this.f42416a = new ArrayList();
        }
        String strZ = this.f42417b.z();
        this.f42419d = strZ;
        if (TextUtils.isEmpty(strZ) || (list = this.f42416a) == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f42416a.size(); i11++) {
            if (this.f42419d.equals(this.f42416a.get(i11).getId())) {
                this.f42420e = i11;
                return;
            }
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.f42422g = textView;
        textView.setOnClickListener(this);
        nh(jh());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RoomLocationKasaStyleAdapter roomLocationKasaStyleAdapter = new RoomLocationKasaStyleAdapter(this, this.f42416a, this.f42420e);
        this.f42421f = roomLocationKasaStyleAdapter;
        recyclerView.setAdapter(roomLocationKasaStyleAdapter);
        this.f42421f.q(new b());
        findViewById(R.id.item_add_room).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jh() {
        List<RoomInfo> list;
        try {
            if (this.f42420e < 0 || (list = this.f42416a) == null || list.isEmpty()) {
                return false;
            }
            if (!TextUtils.isEmpty(this.f42419d) && this.f42420e < this.f42416a.size()) {
                if (this.f42419d.equals(this.f42416a.get(this.f42420e).getId())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private void kh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f42418c = intent.getStringExtra("device_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        if (this.f42421f.p() >= 32) {
            oh();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) TapoIoTSettingLocationCustomActivity.class);
        intent.putExtra("device_id", this.f42418c);
        startActivityForResult(intent, 111);
    }

    public static void mh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) TapoIoTSettingLocationSelectActivity.class);
        intent.putExtra("device_id", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh(boolean z11) {
        TextView textView = this.f42422g;
        if (textView != null) {
            textView.setEnabled(z11);
            this.f42422g.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    private void oh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void ph() {
        this.f42417b.B().observe(this, new a());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        List<RoomInfo> list;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 111 && intent != null) {
            String stringExtra = intent.getStringExtra("extra_new_custom_room_id");
            this.f42416a = this.f42417b.y();
            this.f42421f.notifyDataSetChanged();
            if (TextUtils.isEmpty(stringExtra) || (list = this.f42416a) == null || list.isEmpty()) {
                return;
            }
            for (int i13 = 0; i13 < this.f42416a.size(); i13++) {
                if (stringExtra.equals(this.f42416a.get(i13).getId())) {
                    this.f42420e = i13;
                    if (!TextUtils.equals(this.f42419d, stringExtra)) {
                        nh(jh());
                    }
                    this.f42421f.r(this.f42420e);
                    return;
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.text_nav_action) {
            if (view.getId() == R.id.item_add_room) {
                lh();
            }
        } else {
            List<RoomInfo> list = this.f42416a;
            String name = list != null ? list.get(this.f42420e).getName() : null;
            com.tplink.libbaseui.base.utils.f0.w(this);
            uo.i.g(ac0.a.h(this.f42418c), name);
            this.f42417b.D(this.f42418c, name);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        StatusBarUtils.m(this, R.color.grey_97);
        kh();
        IoTDeviceLocationViewModel ioTDeviceLocationViewModel = (IoTDeviceLocationViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, ac0.a.h(this.f42418c))).get(IoTDeviceLocationViewModel.class);
        this.f42417b = ioTDeviceLocationViewModel;
        if (ioTDeviceLocationViewModel.C()) {
            setContentView(R.layout.activity_setting_location_kasa_style);
        } else {
            setContentView(R.layout.activity_tapo_setting_location);
        }
        initData();
        initView();
        ph();
    }
}
