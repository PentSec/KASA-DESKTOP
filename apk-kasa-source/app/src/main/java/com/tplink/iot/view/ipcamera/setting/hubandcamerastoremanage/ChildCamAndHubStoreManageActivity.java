package com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage;

import android.annotation.SuppressLint;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityChildCamAndHubStoreManageBinding;
import com.tplink.iot.databinding.DialogFormatProcessBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtapocameraapi.repo.SdCardRepository;
import com.tplink.libtapocameranetwork.model.MultiChildCameraSDCardInfos;
import com.tplink.libtapocameranetwork.model.SingleChildCameraSDCardInfo;
import df0.g;
import g80.i;
import java.util.ArrayList;
import java.util.List;
import pf0.j;

/* JADX INFO: loaded from: classes5.dex */
public class ChildCamAndHubStoreManageActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityChildCamAndHubStoreManageBinding f54365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StoreManageViewModel f54366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f54367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private UniversalDialog f54368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UniversalDialog f54369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UniversalDialog f54370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private UniversalDialog f54371g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private UniversalDialog f54372i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private UniversalDialog f54373k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPMaterialDialogV3 f54374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f54375p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f54376q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private io.reactivex.disposables.a f54377r = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    String f54378s;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                ChildCamAndHubStoreManageActivity childCamAndHubStoreManageActivity = ChildCamAndHubStoreManageActivity.this;
                com.tplink.iot.Utils.iot.d.g(childCamAndHubStoreManageActivity, childCamAndHubStoreManageActivity.f54366b.W());
            } else {
                ChildCamAndHubStoreManageActivity.this.f54366b.S();
                ChildCamAndHubStoreManageActivity.this.Vh();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            ChildCamAndHubStoreManageActivity.this.f54366b.i0().o0(bf0.a.a()).G(new g() { // from class: com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54407a.c((Boolean) obj);
                }
            }).L0();
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            if (aVar == null || !org.apache.commons.lang.b.d(aVar.a())) {
                return;
            }
            if (ChildCamAndHubStoreManageActivity.this.f54373k == null) {
                ChildCamAndHubStoreManageActivity.this.f54373k = new UniversalDialog.a().r(ChildCamAndHubStoreManageActivity.this.getString(R.string.new_sd_card_identified_text)).v(ChildCamAndHubStoreManageActivity.this.getString(R.string.initialize)).t(ChildCamAndHubStoreManageActivity.this.getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.a
                    @Override // com.tplink.iot.widget.UniversalDialog.d
                    public final void a() {
                        this.f54406a.d();
                    }
                }).s(null).m();
            }
            ChildCamAndHubStoreManageActivity.this.f54373k.show(ChildCamAndHubStoreManageActivity.this.getSupportFragmentManager(), "");
        }
    }

    class b implements Observer<MultiChildCameraSDCardInfos> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(MultiChildCameraSDCardInfos multiChildCameraSDCardInfos) {
            if (multiChildCameraSDCardInfos != null) {
                ChildCamAndHubStoreManageActivity.this.Wh(multiChildCameraSDCardInfos);
            }
        }
    }

    class c implements g<Boolean> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                ChildCamAndHubStoreManageActivity childCamAndHubStoreManageActivity = ChildCamAndHubStoreManageActivity.this;
                com.tplink.iot.Utils.iot.d.g(childCamAndHubStoreManageActivity, childCamAndHubStoreManageActivity.f54366b.W());
            } else {
                ChildCamAndHubStoreManageActivity.this.f54366b.S();
                ChildCamAndHubStoreManageActivity.this.Vh();
            }
        }
    }

    class d implements g<Boolean> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!bool.booleanValue()) {
                ChildCamAndHubStoreManageActivity.this.f54366b.T(m.o(ChildCamAndHubStoreManageActivity.this.f54366b.W()));
            } else {
                ChildCamAndHubStoreManageActivity childCamAndHubStoreManageActivity = ChildCamAndHubStoreManageActivity.this;
                com.tplink.iot.Utils.iot.d.g(childCamAndHubStoreManageActivity, childCamAndHubStoreManageActivity.f54366b.W());
            }
        }
    }

    public static class e extends DialogFragment {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DialogFormatProcessBinding f54383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private StoreManageViewModel f54384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f54385c = false;

        class a implements Observer<Integer> {
            a() {
            }

            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Integer num) {
                if (num == null || num.intValue() < 0 || num.intValue() > 100) {
                    return;
                }
                e.this.f54383a.f30788c.setText(num + "%");
                e.this.f54383a.f30787b.setProgress(num.intValue());
            }
        }

        public void c(StoreManageViewModel storeManageViewModel) {
            this.f54384b = storeManageViewModel;
        }

        @Override // android.app.DialogFragment
        public void dismiss() {
            if (this.f54385c) {
                super.dismiss();
                this.f54385c = false;
            }
        }

        @Override // android.app.Fragment
        @Nullable
        @SuppressLint({"SetTextI18n"})
        public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
            DialogFormatProcessBinding dialogFormatProcessBinding = (DialogFormatProcessBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_format_process, viewGroup, false);
            this.f54383a = dialogFormatProcessBinding;
            dialogFormatProcessBinding.d(this.f54384b);
            StoreManageViewModel storeManageViewModel = this.f54384b;
            if (storeManageViewModel != null) {
                storeManageViewModel.B.observe((LifecycleOwner) getActivity(), new a());
            }
            setCancelable(false);
            return this.f54383a.getRoot();
        }

        @Override // android.app.DialogFragment
        public void show(FragmentManager fragmentManager, String str) {
            if (this.f54385c) {
                return;
            }
            super.show(fragmentManager, str);
            this.f54385c = true;
        }
    }

    private void Ah() {
        this.f54366b.B.observe(this, new Observer() { // from class: jw.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f80319a.Eh((Integer) obj);
            }
        });
        this.f54365a.f26189k.setOnClickListener(new View.OnClickListener() { // from class: jw.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80320a.Fh(view);
            }
        });
        this.f54366b.W.observe(this, new a());
        this.f54366b.L.observe(this, new Observer() { // from class: jw.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f80321a.Gh((p20.a) obj);
            }
        });
        i.d(this.f54366b.P, this, new h80.b() { // from class: jw.o
            @Override // h80.b
            public final void a(Object obj) {
                this.f80322a.Hh((String) obj);
            }
        });
        this.f54366b.V().observe(this, new b());
    }

    private void Bh() {
        this.f54365a.f26184d.f37008c.setText(getString(vv.c.m(this.f54366b.X())));
        this.f54365a.f26184d.f37006a.setImageResource(vv.c.w(this.f54366b.X()));
        this.f54365a.f26184d.f37009d.setContent(String.format(getString(R.string.camera_onboarding_sd_hint1), Integer.valueOf(vv.c.v(this.f54366b.X()))));
        this.f54365a.f26184d.f37011f.setVisibility(0);
        this.f54365a.f26184d.f37011f.setPaintFlags(8);
        this.f54365a.f26184d.f37011f.setOnClickListener(new View.OnClickListener() { // from class: jw.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80318a.Ih(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(Boolean bool) throws Exception {
        this.f54366b.d0();
        this.f54367c.dismiss();
        Th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(Throwable th2) throws Exception {
        this.f54366b.f60297o.set(0);
        th2.printStackTrace();
        this.f54367c.dismiss();
        Sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Integer num) {
        if (num == null || num.intValue() == -1) {
            return;
        }
        if (num.intValue() >= 100 && this.f54367c != null) {
            this.f54366b.f60301q.set(false);
            this.f54377r.c(this.f54366b.G0().N0(new g() { // from class: jw.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f80309a.Ch((Boolean) obj);
                }
            }, new g() { // from class: jw.d
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f80310a.Dh((Throwable) obj);
                }
            }));
        } else if (num.intValue() < 100) {
            Vh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(View view) {
        StoreManageViewModel storeManageViewModel = this.f54366b;
        if (storeManageViewModel.f60308x1) {
            storeManageViewModel.J0(this.f54365a.f26189k.isChecked());
            return;
        }
        Uh(this.f54365a.f26189k.isChecked());
        this.f54365a.f26189k.setChecked(!r2.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null || bool.booleanValue()) {
            return;
        }
        this.f54367c.dismiss();
        this.f54366b.f60301q.set(false);
        this.f54366b.R();
        TSnackbar.y(this, getString(R.string.sd_card_failed_to_format_please_try_later), -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(View view) {
        Ph();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Kh() {
        this.f54376q = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lh() {
        this.f54375p = false;
        StoreManageViewModel storeManageViewModel = this.f54366b;
        storeManageViewModel.h0(storeManageViewModel.f60308x1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Mh(boolean z11) {
        this.f54366b.J0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Nh() {
        ai();
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oh(DialogInterface dialogInterface) {
        this.f54374o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ph() {
        WssAmazonInstrWebActivity.jh(this, "https://www.tp-link.com/en/support/faq/2592/");
    }

    @SuppressLint({"CheckResult"})
    private void Qh() {
        if (this.f54371g == null) {
            this.f54371g = new UniversalDialog.a().r(getString(R.string.clear_camera_recording_dialog_content)).t(getString(R.string.action_cancel)).w(getResources().getColor(R.color.common_iot_red)).v(getString(R.string.common_clear_all)).u(new UniversalDialog.d() { // from class: jw.h
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f80315a.Zh();
                }
            }).m();
        }
        this.f54371g.show(getSupportFragmentManager(), "");
    }

    @SuppressLint({"CheckResult"})
    private void Rh() {
        if (this.f54370f == null) {
            if (this.f54366b.f60308x1) {
                this.f54370f = new UniversalDialog.a().r(getString(R.string.setting_format_storage_hint)).t(getString(R.string.action_cancel)).w(getResources().getColor(R.color.common_iot_red)).v(getString(R.string.device_setting_format)).u(new UniversalDialog.d() { // from class: jw.a
                    @Override // com.tplink.iot.widget.UniversalDialog.d
                    public final void a() {
                        this.f80307a.ai();
                    }
                }).m();
            } else {
                this.f54370f = new UniversalDialog.a().r(getString(R.string.format_sdcard_child_camera_dialog_content)).t(getString(R.string.action_cancel)).w(getResources().getColor(R.color.common_iot_red)).v(getString(R.string.device_setting_format)).u(new UniversalDialog.d() { // from class: jw.a
                    @Override // com.tplink.iot.widget.UniversalDialog.d
                    public final void a() {
                        this.f80307a.ai();
                    }
                }).m();
            }
        }
        this.f54370f.show(getSupportFragmentManager(), "");
    }

    private void Sh() {
        if (this.f54369e == null) {
            this.f54369e = new UniversalDialog.a().v(getString(R.string.common_ok)).r(getString(R.string.sd_card_failed_to_format_please_try_later)).w(getResources().getColor(R.color.common_iot_main_blue)).u(new UniversalDialog.d() { // from class: jw.f
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f80313a.Kh();
                }
            }).m();
        }
        if (this.f54376q) {
            return;
        }
        this.f54376q = true;
        this.f54369e.show(getSupportFragmentManager(), "formatFailDialog");
    }

    private void Th() {
        if (this.f54368d == null) {
            this.f54368d = new UniversalDialog.a().v(getString(R.string.common_ok)).r(getString(R.string.setting_format_storage_success)).w(getResources().getColor(R.color.common_iot_main_blue)).u(new UniversalDialog.d() { // from class: jw.g
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f80314a.Lh();
                }
            }).m();
        }
        if (this.f54375p) {
            return;
        }
        this.f54375p = true;
        this.f54368d.show(getSupportFragmentManager(), "formatSuccessDialog");
    }

    @SuppressLint({"CheckResult"})
    private void Uh(final boolean z11) {
        UniversalDialog universalDialogM = new UniversalDialog.a().r(!z11 ? getString(R.string.child_camera_loop_recording_turn_off) : getString(R.string.child_camera_loop_recording_turn_on)).t(getString(R.string.action_cancel)).w(getResources().getColor(R.color.common_iot_red)).v(!z11 ? getString(R.string.smart_action_device_turn_off) : getString(R.string.smart_action_device_turn_on)).u(new UniversalDialog.d() { // from class: jw.e
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f80311a.Mh(z11);
            }
        }).m();
        this.f54372i = universalDialogM;
        universalDialogM.show(getSupportFragmentManager(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vh() {
        if (this.f54367c == null) {
            this.f54367c = new e();
        }
        if (this.f54367c.f54385c) {
            return;
        }
        this.f54367c.c(this.f54366b);
        this.f54367c.show(getFragmentManager(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wh(MultiChildCameraSDCardInfos multiChildCameraSDCardInfos) {
        boolean z11;
        ArrayList<Float> arrayList = new ArrayList<>();
        if (this.f54366b.f60309y.get()) {
            return;
        }
        boolean z12 = false;
        if (this.f54366b.f60308x1) {
            this.f54365a.f26186f.setVisibility(8);
            Float f11 = this.f54366b.V1;
            Float fValueOf = Float.valueOf(0.0f);
            for (SingleChildCameraSDCardInfo singleChildCameraSDCardInfo : multiChildCameraSDCardInfos.getDeviceList()) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + SdCardRepository.Q(singleChildCameraSDCardInfo.getUsedSpace()));
                arrayList.add(Float.valueOf(SdCardRepository.Q(singleChildCameraSDCardInfo.getUsedSpace())));
            }
            float fFloatValue = (this.f54366b.M1.floatValue() - f11.floatValue()) - fValueOf.floatValue();
            boolean z13 = true;
            if (fFloatValue > 0.0f) {
                arrayList.add(Float.valueOf(fFloatValue));
                z11 = true;
            } else {
                z11 = false;
            }
            arrayList.add(f11);
            if (multiChildCameraSDCardInfos.getDeviceList().size() <= 0 && !z11) {
                z13 = false;
            }
            this.f54365a.f26188i.setVisibility(z13 ? 0 : 8);
            zh(multiChildCameraSDCardInfos.getDeviceList(), z11 ? Float.valueOf(fFloatValue) : null);
            Xh(z11 ? Float.valueOf(fFloatValue) : null);
            z12 = z11;
        } else {
            this.f54365a.f26188i.setVisibility(8);
            this.f54365a.f26181a.setText(R.string.format_microsd_card);
            this.f54365a.f26182b.setVisibility(0);
            Float fValueOf2 = Float.valueOf(0.0f);
            Float fValueOf3 = Float.valueOf(0.0f);
            Float f12 = this.f54366b.V1;
            for (SingleChildCameraSDCardInfo singleChildCameraSDCardInfo2 : multiChildCameraSDCardInfos.getDeviceList()) {
                if (singleChildCameraSDCardInfo2.getDeviceId().equals(m.o(this.f54378s))) {
                    fValueOf2 = Float.valueOf(SdCardRepository.Q(singleChildCameraSDCardInfo2.getUsedSpace()));
                } else {
                    fValueOf3 = Float.valueOf(fValueOf3.floatValue() + SdCardRepository.Q(singleChildCameraSDCardInfo2.getUsedSpace()));
                }
            }
            float fFloatValue2 = ((this.f54366b.M1.floatValue() - fValueOf2.floatValue()) - fValueOf3.floatValue()) - f12.floatValue();
            if (fFloatValue2 > 0.0f) {
                fValueOf3 = Float.valueOf(fValueOf3.floatValue() + fFloatValue2);
            }
            arrayList.add(fValueOf2);
            arrayList.add(fValueOf3);
            arrayList.add(f12);
            Xh(Float.valueOf(fFloatValue2));
        }
        this.f54365a.f26192q.d(arrayList, z12);
    }

    private void Xh(@Nullable Float f11) {
        StoreManageViewModel storeManageViewModel = this.f54366b;
        if (storeManageViewModel.f60295i2) {
            if (storeManageViewModel.U()) {
                TPMaterialDialogV3 tPMaterialDialogV3 = this.f54374o;
                if (tPMaterialDialogV3 != null) {
                    tPMaterialDialogV3.dismiss();
                    return;
                }
                return;
            }
            this.f54366b.H0(true);
            if (!qo.c.e(f11)) {
                TPMaterialDialogV3 tPMaterialDialogV32 = this.f54374o;
                if (tPMaterialDialogV32 != null) {
                    tPMaterialDialogV32.dismiss();
                    return;
                }
                return;
            }
            TPMaterialDialogV3 tPMaterialDialogV33 = this.f54374o;
            if (tPMaterialDialogV33 == null || !tPMaterialDialogV33.isShowing()) {
                TPMaterialDialogV3 tPMaterialDialogV3B = qo.c.b(this, new yf0.a() { // from class: jw.p
                    @Override // yf0.a
                    public final Object invoke() {
                        return this.f80323a.Nh();
                    }
                });
                this.f54374o = tPMaterialDialogV3B;
                tPMaterialDialogV3B.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jw.b
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f80308a.Oh(dialogInterface);
                    }
                });
                this.f54374o.show();
            }
        }
    }

    private void Yh() {
        if (!this.f54366b.f60311z.get()) {
            this.f54365a.f26184d.getRoot().setVisibility(8);
        } else {
            Bh();
            this.f54365a.f26184d.getRoot().setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void Zh() {
        this.f54366b.i0().o0(bf0.a.a()).M0(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void ai() {
        StoreManageViewModel storeManageViewModel = this.f54366b;
        if (!storeManageViewModel.f60308x1) {
            storeManageViewModel.i0().o0(bf0.a.a()).M0(new c());
        } else {
            storeManageViewModel.S();
            Vh();
        }
    }

    private void zh(List<SingleChildCameraSDCardInfo> list, @Nullable Float f11) {
        ArrayList arrayList = new ArrayList();
        for (SingleChildCameraSDCardInfo singleChildCameraSDCardInfo : list) {
            this.f54366b.e0(ac0.a.h(singleChildCameraSDCardInfo.getDeviceId()));
            arrayList.add(singleChildCameraSDCardInfo.getDeviceId());
        }
        HubAndChildCameraStoreAdapter hubAndChildCameraStoreAdapter = new HubAndChildCameraStoreAdapter(arrayList, this.f54366b, this, f11);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        linearLayoutManager.setOrientation(1);
        this.f54365a.f26190o.setLayoutManager(linearLayoutManager);
        this.f54365a.f26190o.setAdapter(hubAndChildCameraStoreAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.format /* 2131364194 */:
                Rh();
                break;
            case R.id.format_current_camera_store /* 2131364195 */:
                Qh();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f54378s = getIntent().getStringExtra("device_id_md5");
        this.f54365a = (ActivityChildCamAndHubStoreManageBinding) DataBindingUtil.setContentView(this, R.layout.activity_child_cam_and_hub_store_manage);
        StoreManageViewModel storeManageViewModel = (StoreManageViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f54378s)).get(StoreManageViewModel.class);
        this.f54366b = storeManageViewModel;
        storeManageViewModel.I0(getIntent().getStringExtra("device_id_md5"));
        this.f54365a.e(this.f54366b);
        this.f54365a.d(this);
        this.f54365a.f26193r.setNavigationOnClickListener(new View.OnClickListener() { // from class: jw.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80316a.Jh(view);
            }
        });
        this.f54365a.f26182b.getPaint().setFlags(8);
        this.f54365a.f26181a.getPaint().setFlags(8);
        w0.o(this.f54365a.f26194s, getString(R.string.wss_function_learn_more), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: jw.j
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f80317a.Ph();
            }
        });
        this.f54366b.d0();
        StoreManageViewModel storeManageViewModel2 = this.f54366b;
        storeManageViewModel2.h0(storeManageViewModel2.f60308x1);
        Ah();
        Yh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.f54366b.R();
        this.f54377r.dispose();
        super.onDestroy();
    }
}
