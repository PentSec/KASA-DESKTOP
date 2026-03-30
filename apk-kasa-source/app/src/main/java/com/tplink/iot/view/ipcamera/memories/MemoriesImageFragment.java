package com.tplink.iot.view.ipcamera.memories;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.Observable;
import androidx.lifecycle.ViewModelProviders;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.iot.databinding.ActivityMemoriesImageBinding;
import com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpmediaother.memory.MemoryBean;
import g80.i;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;
import vv.f;
import y70.r;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesImageFragment extends BaseFragment implements f, EasyPermissions.PermissionCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityMemoriesImageBinding f51803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MemoriesViewModel f51804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MemoryBean f51805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f51806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MemoriesDisplayActivity f51807g;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            MemoriesImageFragment.this.f51803c.f28261f.f30900d.setText(!MemoriesImageFragment.this.f51804d.f58925i.get() ? R.string.common_favorite_low_case : R.string.tap_remove_favorite);
        }
    }

    class b implements MemoryDeleteDialogFragment.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MemoryDeleteDialogFragment f51809a;

        b(MemoryDeleteDialogFragment memoryDeleteDialogFragment) {
            this.f51809a = memoryDeleteDialogFragment;
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void a() {
            this.f51809a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void b() {
            this.f51809a.dismiss();
            Intent intent = new Intent();
            intent.putExtra("MemoryDelete", true);
            r.w().O(MemoriesImageFragment.this.f51805e);
            MemoriesImageFragment.this.f51807g.setResult(PointerIconCompat.TYPE_NO_DROP, intent);
            MemoriesImageFragment.this.f51807g.finish();
        }
    }

    private void Ad() {
        Uri uriInsert;
        File file = new File(this.f51805e.getThumbnailPath());
        if (file.exists()) {
            if ("file".equals(Uri.fromFile(file).getScheme())) {
                try {
                    uriInsert = FileProvider.getUriForFile(this.f51806f, a80.d.t().concat(".provider"), file);
                } catch (IllegalArgumentException e11) {
                    e11.printStackTrace();
                    return;
                }
            } else {
                uriInsert = this.f51806f.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues());
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", uriInsert);
            intent.setType("image/*");
            startActivity(Intent.createChooser(intent, getString(R.string.memory_share)));
        }
    }

    private void Cd() {
        i.d(this.f51804d.f58934x, this, new h80.b() { // from class: xv.k
            @Override // h80.b
            public final void a(Object obj) {
                this.f92917a.td((String) obj);
            }
        });
    }

    private void Dd() {
        boolean z11 = this.f51804d.f58929q.get() || this.f51804d.f58930r.get();
        this.f51807g.getWindow().getDecorView().setSystemUiVisibility(z11 ? 14086 : 14080);
        if (z11) {
            WindowManager.LayoutParams attributes = this.f51807g.getWindow().getAttributes();
            attributes.flags |= 1024;
            this.f51807g.getWindow().setAttributes(attributes);
            this.f51807g.getWindow().addFlags(512);
        } else {
            WindowManager.LayoutParams attributes2 = this.f51807g.getWindow().getAttributes();
            attributes2.flags &= -1025;
            this.f51807g.getWindow().setAttributes(attributes2);
            this.f51807g.getWindow().clearFlags(512);
        }
        if (z11) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f51803c.f28261f.f30897a.getLayoutParams();
        int iL = j.l(this.f51807g);
        int i11 = marginLayoutParams.bottomMargin;
        if (i11 < iL) {
            marginLayoutParams.bottomMargin = i11 + iL;
        }
        this.f51803c.f28261f.f30897a.setLayoutParams(marginLayoutParams);
    }

    private boolean gd() {
        return EasyPermissions.a(this.f51806f, bp.b.a());
    }

    private void initView() {
        this.f51804d.f58924g.set(true);
        this.f51804d.f58923f.set(true);
        this.f51804d.f58921d.set(true);
        this.f51804d.f58922e.set(true);
        this.f51804d.f58925i.addOnPropertyChangedCallback(new a());
    }

    private void jd() {
        MemoryDeleteDialogFragment memoryDeleteDialogFragmentJc = MemoryDeleteDialogFragment.Jc();
        memoryDeleteDialogFragmentJc.Lc(new b(memoryDeleteDialogFragmentJc));
        memoryDeleteDialogFragmentJc.show(this.f51807g.getSupportFragmentManager(), "MemoryDeleteDialogFragment");
    }

    private void kd() {
        this.f51804d.w(this.f51805e);
    }

    private void pd() {
        if (this.f51804d.f58925i.get()) {
            this.f51805e.setMark(true);
            this.f51804d.H(this.f51805e);
        } else {
            this.f51805e.setMark(false);
            this.f51804d.H(this.f51805e);
        }
    }

    private void rd() {
        this.f51804d.f58927o.set(this.f51805e.getDeviceAlias());
        this.f51804d.f58928p.set(new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Long.valueOf(this.f51805e.getTimestamp())));
        yd(this.f51803c.f28259d);
        yd(this.f51803c.f28258c);
        this.f51804d.f58925i.set(this.f51805e.isMark());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(View view) {
        this.f51804d.f58930r.set(!r2.get());
        Dd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(String str) {
        TSnackbar.A(TSnackbar.t(this), str, -1).O();
    }

    private void ud(int i11, String str) {
        EasyPermissions.f(this.f51807g, str, i11, bp.b.a());
    }

    private void yd(SubsamplingScaleImageView subsamplingScaleImageView) {
        if (!subsamplingScaleImageView.hasImage()) {
            subsamplingScaleImageView.setImage(ImageSource.uri(this.f51805e.getThumbnailPath()));
        }
        subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: xv.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f92918a.sd(view);
            }
        });
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (2 == i11) {
            kd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (3 == i11 && gd()) {
            kd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f51806f = context;
        this.f51807g = (MemoriesDisplayActivity) context;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        qd();
        return false;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back /* 2131362176 */:
                onBackPressed();
                break;
            case R.id.iv_delete_item /* 2131365032 */:
            case R.id.tv_delete_item /* 2131369155 */:
                jd();
                break;
            case R.id.iv_download_item /* 2131365068 */:
            case R.id.tv_download_item /* 2131369218 */:
                if (!gd()) {
                    ud(2, getString(R.string.permission_storage_requested));
                } else {
                    kd();
                }
                break;
            case R.id.iv_favorite_item /* 2131365095 */:
            case R.id.tv_favorite_item /* 2131369302 */:
                this.f51804d.f58925i.set(!r2.get());
                pd();
                break;
            case R.id.iv_share_item /* 2131365407 */:
            case R.id.tv_share_item /* 2131369953 */:
                Ad();
                uo.f.A();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f51804d.f58929q.set(configuration.orientation == 2);
        Dd();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ActivityMemoriesImageBinding activityMemoriesImageBindingD = ActivityMemoriesImageBinding.d(layoutInflater, viewGroup, false);
        this.f51803c = activityMemoriesImageBindingD;
        return activityMemoriesImageBindingD.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        EasyPermissions.d(i11, strArr, iArr, this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        rd();
        this.f51804d.f58929q.set(getResources().getConfiguration().orientation == 2);
        Dd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f51804d = (MemoriesViewModel) ViewModelProviders.of(this.f51807g).get(MemoriesViewModel.class);
        this.f51803c.h(this);
        this.f51803c.f(this.f51804d);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f51805e = (MemoryBean) arguments.getSerializable("MemoryBean");
        } else {
            this.f51805e = new MemoryBean();
        }
        initView();
        Dd();
        this.f51807g.setRequestedOrientation(2);
        Cd();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
        new AppSettingsDialog.b(this).d(R.string.permission_setting_ask_again).c(R.string.common_ok).b(R.string.common_cancel).e(2 == i11 ? 3 : -1).a().d();
    }

    public void qd() {
        Intent intent = new Intent();
        intent.putExtra("MemoryDelete", false);
        intent.putExtra("MemoryBean", this.f51805e);
        this.f51807g.setResult(PointerIconCompat.TYPE_NO_DROP, intent);
        this.f51807g.finish();
    }
}
