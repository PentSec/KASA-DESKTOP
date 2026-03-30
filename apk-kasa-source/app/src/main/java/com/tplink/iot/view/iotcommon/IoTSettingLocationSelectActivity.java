package com.tplink.iot.view.iotcommon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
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
import com.tplink.libbaseui.base.utils.f0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class IoTSettingLocationSelectActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<RoomInfo> f51006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IoTDeviceLocationViewModel f51007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f51008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f51009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f51010e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MenuItem f51011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RoomLocationAdapter f51012g;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool != null) {
                if (bool.booleanValue()) {
                    IoTSettingLocationSelectActivity.this.finish();
                } else {
                    f0.A(IoTSettingLocationSelectActivity.this, R.string.operation_failed_try_again);
                }
            }
        }
    }

    class b implements qp.e {
        b() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (IoTSettingLocationSelectActivity.this.f51006a == null || IoTSettingLocationSelectActivity.this.f51006a.isEmpty() || i11 >= IoTSettingLocationSelectActivity.this.f51006a.size()) {
                IoTSettingLocationSelectActivity.this.lh();
                return;
            }
            IoTSettingLocationSelectActivity.this.f51010e = i11;
            if (IoTSettingLocationSelectActivity.this.f51011f != null) {
                IoTSettingLocationSelectActivity.this.f51011f.setEnabled(IoTSettingLocationSelectActivity.this.jh());
            }
        }
    }

    private void initData() {
        List<RoomInfo> list;
        this.f51006a = this.f51007b.y();
        String strZ = this.f51007b.z();
        this.f51009d = strZ;
        if (TextUtils.isEmpty(strZ) || (list = this.f51006a) == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f51006a.size(); i11++) {
            if (this.f51009d.equals(this.f51006a.get(i11).getId())) {
                this.f51010e = i11;
                return;
            }
        }
    }

    private void initView() {
        setToolbarTitle(R.string.setting_location);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(this, this.f51006a, this.f51010e);
        this.f51012g = roomLocationAdapter;
        recyclerView.setAdapter(roomLocationAdapter);
        this.f51012g.q(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jh() {
        try {
            List<RoomInfo> list = this.f51006a;
            if (list == null || list.isEmpty()) {
                return false;
            }
            if (!TextUtils.isEmpty(this.f51009d) && this.f51010e < this.f51006a.size()) {
                if (this.f51009d.equals(this.f51006a.get(this.f51010e).getId())) {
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
            this.f51008c = intent.getStringExtra("device_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        if (ky.b.a(this.f51012g.p())) {
            ky.b.b(this);
            return;
        }
        Intent intent = new Intent(this, (Class<?>) IoTSettingLocationCustomActivity.class);
        intent.putExtra("device_id", this.f51008c);
        startActivityForResult(intent, 111);
    }

    public static void mh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) IoTSettingLocationSelectActivity.class);
        intent.putExtra("device_id", str);
        context.startActivity(intent);
    }

    private void nh() {
        this.f51007b.B().observe(this, new a());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        List<RoomInfo> list;
        MenuItem menuItem;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 111 && intent != null) {
            String stringExtra = intent.getStringExtra("extra_new_custom_room_id");
            this.f51006a = this.f51007b.y();
            this.f51012g.notifyDataSetChanged();
            if (TextUtils.isEmpty(stringExtra) || (list = this.f51006a) == null || list.isEmpty()) {
                return;
            }
            for (int i13 = 0; i13 < this.f51006a.size(); i13++) {
                if (stringExtra.equals(this.f51006a.get(i13).getId())) {
                    this.f51010e = i13;
                    if (!TextUtils.equals(this.f51009d, stringExtra) && (menuItem = this.f51011f) != null) {
                        menuItem.setEnabled(jh());
                    }
                    this.f51012g.r(this.f51010e);
                    return;
                }
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_bulb_setting_location);
        kh();
        this.f51007b = (IoTDeviceLocationViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, ac0.a.h(this.f51008c))).get(IoTDeviceLocationViewModel.class);
        initData();
        initView();
        nh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f51011f = menuItemFindItem;
        menuItemFindItem.setEnabled(jh());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            List<RoomInfo> list = this.f51006a;
            String name = list != null ? list.get(this.f51010e).getName() : null;
            f0.w(this);
            uo.i.g(ac0.a.h(this.f51008c), name);
            this.f51007b.D(this.f51008c, name);
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
