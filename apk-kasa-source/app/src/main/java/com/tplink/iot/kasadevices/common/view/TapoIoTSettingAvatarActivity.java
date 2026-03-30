package com.tplink.iot.kasadevices.common.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.databinding.Observable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.kasadevicescommon.iotcommon.adapter.KasaIoTSettingAvatarAdapter;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingAvatarViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TapoIoTSettingAvatarActivity extends BaseActivity implements KasaIoTSettingAvatarAdapter.d, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTSettingAvatarViewModel f42398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ot.a> f42399b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaIoTSettingAvatarAdapter f42400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f42401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f42402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f42403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraLoadingView f42404g;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            if (TapoIoTSettingAvatarActivity.this.f42398a.f58656k.get()) {
                TapoIoTSettingAvatarActivity.this.f42404g.b();
            } else {
                TapoIoTSettingAvatarActivity.this.f42404g.a();
            }
        }
    }

    private void hh() {
        View viewFindViewById = findViewById(R.id.text_nav_action);
        this.f42401d = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f42404g = (CameraLoadingView) findViewById(R.id.live_loading_view);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        this.f42402e = this.f42398a.p();
        boolean z11 = false;
        for (String str : this.f42398a.q()) {
            ot.a aVar = new ot.a(str, false);
            if (!TextUtils.isEmpty(this.f42402e) && this.f42402e.equals(str)) {
                aVar.c(true);
                z11 = true;
            }
            this.f42399b.add(aVar);
        }
        if (!z11) {
            this.f42399b.get(0).c(true);
        }
        KasaIoTSettingAvatarAdapter kasaIoTSettingAvatarAdapter = new KasaIoTSettingAvatarAdapter(this.f42399b, this.f42398a.s(), this.f42398a.r(), this.f42398a.v());
        this.f42400c = kasaIoTSettingAvatarAdapter;
        kasaIoTSettingAvatarAdapter.u(this);
        recyclerView.setAdapter(this.f42400c);
        this.f42401d.setEnabled(!z11);
        this.f42401d.setAlpha(!z11 ? 1.0f : 0.5f);
        this.f42398a.u().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42502a.jh((Integer) obj);
            }
        });
        this.f42398a.f58656k.addOnPropertyChangedCallback(new a());
    }

    private boolean ih() {
        return TextUtils.isEmpty(this.f42402e) || !this.f42402e.equals(this.f42400c.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(Integer num) {
        finish();
    }

    private void kh() {
        this.f42398a.z(this.f42400c.q());
        uo.i.f(this.f42403f, this.f42400c.q());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.text_nav_action) {
            kh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tapo_iot_setting_avatar);
        StatusBarUtils.m(this, R.color.grey_97);
        this.f42403f = getIntent().getStringExtra("device_id_md5");
        this.f42398a = (IoTSettingAvatarViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.f42403f)).get(IoTSettingAvatarViewModel.class);
        hh();
    }

    @Override // com.tplink.iot.kasadevicescommon.iotcommon.adapter.KasaIoTSettingAvatarAdapter.d
    public void x(int i11) {
        boolean zIh = ih();
        this.f42401d.setEnabled(zIh);
        this.f42401d.setAlpha(zIh ? 1.0f : 0.5f);
    }
}
