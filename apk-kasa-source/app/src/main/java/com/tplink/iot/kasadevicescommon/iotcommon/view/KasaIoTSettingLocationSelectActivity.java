package com.tplink.iot.kasadevicescommon.iotcommon.view;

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
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.viewmodel.iotcommon.IoTDeviceLocationViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaIoTSettingLocationSelectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<RoomInfo> f45443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IoTDeviceLocationViewModel f45444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45447e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RoomLocationAdapter f45448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f45449g;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool != null) {
                if (bool.booleanValue()) {
                    KasaIoTSettingLocationSelectActivity.this.finish();
                } else {
                    f0.A(KasaIoTSettingLocationSelectActivity.this, R.string.operation_failed_try_again);
                }
            }
        }
    }

    class b implements qp.e {
        b() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (KasaIoTSettingLocationSelectActivity.this.f45443a == null || KasaIoTSettingLocationSelectActivity.this.f45443a.isEmpty() || i11 >= KasaIoTSettingLocationSelectActivity.this.f45443a.size()) {
                KasaIoTSettingLocationSelectActivity.this.lh();
                return;
            }
            KasaIoTSettingLocationSelectActivity.this.f45447e = i11;
            KasaIoTSettingLocationSelectActivity kasaIoTSettingLocationSelectActivity = KasaIoTSettingLocationSelectActivity.this;
            kasaIoTSettingLocationSelectActivity.nh(kasaIoTSettingLocationSelectActivity.jh());
        }
    }

    private void initData() {
        List<RoomInfo> list;
        this.f45443a = this.f45444b.y();
        String strZ = this.f45444b.z();
        this.f45446d = strZ;
        if (TextUtils.isEmpty(strZ) || (list = this.f45443a) == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f45443a.size(); i11++) {
            if (this.f45446d.equals(this.f45443a.get(i11).getId())) {
                this.f45447e = i11;
                return;
            }
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.f45449g = textView;
        textView.setOnClickListener(this);
        nh(jh());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(this, this.f45443a, this.f45447e);
        this.f45448f = roomLocationAdapter;
        recyclerView.setAdapter(roomLocationAdapter);
        this.f45448f.q(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jh() {
        try {
            List<RoomInfo> list = this.f45443a;
            if (list == null || list.isEmpty()) {
                return false;
            }
            if (!TextUtils.isEmpty(this.f45446d) && this.f45447e < this.f45443a.size()) {
                if (this.f45446d.equals(this.f45443a.get(this.f45447e).getId())) {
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
            this.f45445c = intent.getStringExtra("device_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        if (this.f45448f.p() >= 32) {
            oh();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) KasaIoTSettingLocationCustomActivity.class);
        intent.putExtra("device_id", this.f45445c);
        startActivityForResult(intent, 111);
    }

    public static void mh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) KasaIoTSettingLocationSelectActivity.class);
        intent.putExtra("device_id", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh(boolean z11) {
        TextView textView = this.f45449g;
        if (textView != null) {
            textView.setEnabled(z11);
            this.f45449g.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    private void oh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void ph() {
        this.f45444b.B().observe(this, new a());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        List<RoomInfo> list;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 111 && intent != null) {
            String stringExtra = intent.getStringExtra("extra_new_custom_room_id");
            this.f45443a = this.f45444b.y();
            this.f45448f.notifyDataSetChanged();
            if (TextUtils.isEmpty(stringExtra) || (list = this.f45443a) == null || list.isEmpty()) {
                return;
            }
            for (int i13 = 0; i13 < this.f45443a.size(); i13++) {
                if (stringExtra.equals(this.f45443a.get(i13).getId())) {
                    this.f45447e = i13;
                    if (!TextUtils.equals(this.f45446d, stringExtra)) {
                        nh(jh());
                    }
                    this.f45448f.r(this.f45447e);
                    return;
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.text_nav_action) {
            List<RoomInfo> list = this.f45443a;
            String name = list != null ? list.get(this.f45447e).getName() : null;
            f0.w(this);
            uo.i.g(ac0.a.h(this.f45445c), name);
            this.f45444b.D(this.f45445c, name);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_kasa_setting_location);
        kh();
        this.f45444b = (IoTDeviceLocationViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, ac0.a.h(this.f45445c))).get(IoTDeviceLocationViewModel.class);
        initData();
        initView();
        ph();
    }
}
