package com.tplink.iot.view.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityStoreManageBinding;
import com.tplink.iot.databinding.DialogFormatProcessBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class StoreManageActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityStoreManageBinding f53672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StoreManageViewModel f53673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f53674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private UniversalDialog f53675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UniversalDialog f53676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UniversalDialog f53677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f53678g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f53679i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.a f53680k = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private UniversalDialog f53681o;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                StoreManageActivity storeManageActivity = StoreManageActivity.this;
                com.tplink.iot.Utils.iot.d.g(storeManageActivity, storeManageActivity.f53673b.W());
            } else {
                StoreManageActivity.this.f53673b.S();
                StoreManageActivity.this.Mh();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            StoreManageActivity.this.f53673b.i0().o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.qb
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54621a.c((Boolean) obj);
                }
            }).L0();
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            if (aVar == null || !x40.c.a(aVar.a())) {
                return;
            }
            if (StoreManageActivity.this.f53681o == null) {
                StoreManageActivity.this.f53681o = new UniversalDialog.a().r(StoreManageActivity.this.getString(R.string.new_sd_card_identified_text)).v(StoreManageActivity.this.getString(R.string.initialize)).t(StoreManageActivity.this.getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.pb
                    @Override // com.tplink.iot.widget.UniversalDialog.d
                    public final void a() {
                        this.f54568a.d();
                    }
                }).s(null).m();
            }
            StoreManageActivity.this.f53681o.show(StoreManageActivity.this.getSupportFragmentManager(), "");
        }
    }

    class b implements df0.g<Boolean> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                StoreManageActivity storeManageActivity = StoreManageActivity.this;
                com.tplink.iot.Utils.iot.d.g(storeManageActivity, storeManageActivity.f53673b.W());
            } else {
                StoreManageActivity.this.f53673b.S();
                StoreManageActivity.this.Mh();
            }
        }
    }

    public static class c extends DialogFragment {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DialogFormatProcessBinding f53684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private StoreManageViewModel f53685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f53686c = false;

        class a implements Observer<Integer> {
            a() {
            }

            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Integer num) {
                if (num == null || num.intValue() < 0 || num.intValue() > 100) {
                    return;
                }
                c.this.f53684a.f30788c.setText(num + "%");
                c.this.f53684a.f30787b.setProgress(num.intValue());
            }
        }

        public void c(StoreManageViewModel storeManageViewModel) {
            this.f53685b = storeManageViewModel;
        }

        @Override // android.app.DialogFragment
        public void dismiss() {
            if (this.f53686c) {
                super.dismiss();
                this.f53686c = false;
            }
        }

        @Override // android.app.Fragment
        @Nullable
        public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
            DialogFormatProcessBinding dialogFormatProcessBinding = (DialogFormatProcessBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_format_process, viewGroup, false);
            this.f53684a = dialogFormatProcessBinding;
            dialogFormatProcessBinding.d(this.f53685b);
            StoreManageViewModel storeManageViewModel = this.f53685b;
            if (storeManageViewModel != null) {
                storeManageViewModel.B.observe((LifecycleOwner) getActivity(), new a());
            }
            setCancelable(false);
            return this.f53684a.getRoot();
        }

        @Override // android.app.DialogFragment
        public void show(FragmentManager fragmentManager, String str) {
            if (this.f53686c) {
                return;
            }
            super.show(fragmentManager, str);
            this.f53686c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null || bool.booleanValue()) {
            return;
        }
        this.f53674c.dismiss();
        this.f53673b.f60301q.set(false);
        this.f53673b.R();
        TSnackbar.y(this, getString(R.string.sd_card_failed_to_format_please_try_later), -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(View view) {
        Eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh() {
        this.f53673b.i0().o0(bf0.a.a()).M0(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh() {
        this.f53679i = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh() {
        this.f53678g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ih, reason: merged with bridge method [inline-methods] */
    public void Eh() {
        WssAmazonInstrWebActivity.jh(this, "https://www.tp-link.com/en/support/faq/2592/");
    }

    @SuppressLint({"CheckResult"})
    private void Jh() {
        if (this.f53677f == null) {
            this.f53677f = new UniversalDialog.a().r(getString(R.string.setting_format_storage_hint)).t(getString(R.string.action_cancel)).w(getResources().getColor(R.color.common_iot_red)).v(getString(R.string.device_setting_format)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.hb
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54363a.Fh();
                }
            }).m();
        }
        this.f53677f.show(getSupportFragmentManager(), "");
    }

    private void Kh() {
        if (this.f53676e == null) {
            this.f53676e = new UniversalDialog.a().v(getString(R.string.common_ok)).r(getString(R.string.sd_card_failed_to_format_please_try_later)).w(getResources().getColor(R.color.common_iot_main_blue)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.eb
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54200a.Gh();
                }
            }).m();
        }
        if (this.f53679i) {
            return;
        }
        this.f53679i = true;
        this.f53676e.show(getSupportFragmentManager(), "formatFailDialog");
    }

    private void Lh() {
        if (this.f53675d == null) {
            this.f53675d = new UniversalDialog.a().v(getString(R.string.common_ok)).r(getString(R.string.setting_format_storage_success)).w(getResources().getColor(R.color.common_iot_main_blue)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.fb
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54214a.Hh();
                }
            }).m();
        }
        if (this.f53678g) {
            return;
        }
        this.f53678g = true;
        this.f53675d.show(getSupportFragmentManager(), "formatSuccessDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh() {
        if (this.f53674c == null) {
            this.f53674c = new c();
        }
        if (this.f53674c.f53686c) {
            return;
        }
        this.f53674c.c(this.f53673b);
        this.f53674c.show(getFragmentManager(), "");
    }

    private void Nh() {
        if (!this.f53673b.f60311z.get()) {
            this.f53672a.f29850b.getRoot().setVisibility(8);
        } else {
            vh();
            this.f53672a.f29850b.getRoot().setVisibility(0);
        }
    }

    private void uh() {
        this.f53673b.B.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.jb
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54436a.yh((Integer) obj);
            }
        });
        this.f53672a.f29852d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.kb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54449a.zh(view);
            }
        });
        this.f53673b.L.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.lb
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54462a.Ah((p20.a) obj);
            }
        });
        this.f53673b.W.observe(this, new a());
        g80.i.d(this.f53673b.P, this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.mb
            @Override // h80.b
            public final void a(Object obj) {
                this.f54477a.Bh((String) obj);
            }
        });
    }

    private void vh() {
        this.f53672a.f29850b.f37006a.setImageResource(vv.c.w(this.f53673b.X()));
        this.f53672a.f29850b.f37009d.setContent(String.format(getString(R.string.camera_onboarding_sd_hint1), Integer.valueOf(vv.c.v(this.f53673b.X()))));
        this.f53672a.f29850b.f37011f.setVisibility(0);
        this.f53672a.f29850b.f37011f.setPaintFlags(8);
        this.f53672a.f29850b.f37011f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.ib
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54422a.Ch(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(Boolean bool) throws Exception {
        this.f53673b.d0();
        this.f53674c.dismiss();
        Lh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(Throwable th2) throws Exception {
        this.f53673b.f60297o.set(0);
        th2.printStackTrace();
        this.f53674c.dismiss();
        Kh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Integer num) {
        if (num == null || num.intValue() == -1) {
            return;
        }
        if (num.intValue() >= 100 && this.f53674c != null) {
            this.f53673b.f60301q.set(false);
            this.f53680k.c(this.f53673b.G0().N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.nb
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54490a.wh((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.ob
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54504a.xh((Throwable) obj);
                }
            }));
        } else if (num.intValue() < 100) {
            Mh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(View view) {
        this.f53673b.J0(this.f53672a.f29852d.isChecked());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.format) {
            return;
        }
        Jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53672a = (ActivityStoreManageBinding) DataBindingUtil.setContentView(this, R.layout.activity_store_manage);
        StoreManageViewModel storeManageViewModel = (StoreManageViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(StoreManageViewModel.class);
        this.f53673b = storeManageViewModel;
        storeManageViewModel.I0(getIntent().getStringExtra("device_id_md5"));
        this.f53672a.e(this.f53673b);
        this.f53672a.d(this);
        this.f53672a.f29855g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.db
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54178a.Dh(view);
            }
        });
        com.tplink.iot.Utils.w0.o(this.f53672a.f29856i, getString(R.string.wss_function_learn_more), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.ipcamera.setting.gb
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f54349a.Eh();
            }
        });
        this.f53673b.d0();
        uh();
        Nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.f53673b.R();
        this.f53680k.dispose();
        super.onDestroy();
    }
}
