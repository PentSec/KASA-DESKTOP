package com.tplink.iot.view.iotplug.settings;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iotplug.PlugSettingLocationAdapter;
import com.tplink.iot.adapter.quicksetup.SelectLocationBean;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.viewmodel.iotplug.PlugSettingLocationViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import g80.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PlugSettingLocationActivity extends BaseActivity implements PlugSettingLocationAdapter.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlugSettingLocationViewModel f51598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<SelectLocationBean> f51599b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlugSettingLocationAdapter f51600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f51601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MenuItem f51602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f51604g;

    private boolean eh() {
        return !(this.f51603f < this.f51600c.getItemCount() + (-1) ? this.f51599b.get(this.f51603f).getLocation().getName() : ac0.a.c(this.f51600c.n())).equals(this.f51601d);
    }

    private void fh() {
        setToolbarTitle(R.string.iot_location_title);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        int i11 = 0;
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            this.f51599b.add(new SelectLocationBean(enumDeviceNicknameType));
        }
        PlugSettingLocationAdapter plugSettingLocationAdapter = new PlugSettingLocationAdapter(this.f51599b);
        this.f51600c = plugSettingLocationAdapter;
        plugSettingLocationAdapter.s(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(this.f51600c);
        this.f51603f = -1;
        String strP = this.f51598a.p();
        this.f51601d = strP;
        if (TextUtils.isEmpty(strP)) {
            this.f51603f = 0;
        } else {
            while (true) {
                if (i11 >= this.f51599b.size() - 1) {
                    break;
                }
                if (this.f51599b.get(i11).getLocation().getName().equals(this.f51601d)) {
                    this.f51603f = i11;
                    break;
                }
                i11++;
            }
        }
        if (this.f51603f == -1) {
            this.f51600c.r(r.a(this.f51601d));
            this.f51603f = this.f51600c.getItemCount() - 1;
        }
        this.f51600c.q(this.f51603f);
    }

    private void gh() {
        this.f51598a.q().observe(this, new a());
    }

    @Override // com.tplink.iot.adapter.iotplug.PlugSettingLocationAdapter.c
    public void K7(View.OnClickListener onClickListener, int i11) {
        if (i11 != this.f51600c.getItemCount() - 1) {
            this.f51603f = i11;
            this.f51600c.q(i11);
            this.f51602e.setEnabled(eh());
        } else {
            Intent intent = new Intent(this, (Class<?>) PlugSettingLocationCustomActivity.class);
            if (this.f51603f == this.f51600c.getItemCount() - 1) {
                intent.putExtra("old_custom_location", this.f51600c.n());
            }
            startActivityForResult(intent, 1);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 1 && intent != null) {
            String stringExtra = intent.getStringExtra("custom_location");
            if (!TextUtils.isEmpty(stringExtra)) {
                this.f51603f = this.f51600c.getItemCount() - 1;
                this.f51600c.r(stringExtra);
                this.f51600c.q(this.f51603f);
                this.f51602e.setEnabled(eh());
            }
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_setting_location);
        this.f51604g = getIntent().getStringExtra("device_id_md5");
        this.f51598a = (PlugSettingLocationViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f51604g)).get(PlugSettingLocationViewModel.class);
        fh();
        gh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f51602e = menuItemFindItem;
        menuItemFindItem.setEnabled(eh());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        String strN;
        if (menuItem.getItemId() == R.id.common_save) {
            if (this.f51603f != this.f51600c.getItemCount() - 1) {
                strN = this.f51599b.get(this.f51603f).getLocation().getName();
                this.f51598a.r(strN);
            } else {
                strN = this.f51600c.n();
                this.f51598a.r(ac0.a.c(strN));
            }
            uo.i.g(this.f51604g, strN);
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
        }
    }
}
