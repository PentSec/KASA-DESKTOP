package com.tplink.iot.view.ipcamera.memories;

import android.content.ContentValues;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.iot.databinding.ActivityMemoriesImageBinding;
import com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpmediaother.memory.MemoryBean;
import g80.i;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;
import vv.f;
import y70.r;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class MemoriesImageActivity extends BaseActivity implements f, EasyPermissions.PermissionCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityMemoriesImageBinding f51798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MemoriesViewModel f51799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MemoryBean f51800c;

    class a implements MemoryDeleteDialogFragment.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MemoryDeleteDialogFragment f51801a;

        a(MemoryDeleteDialogFragment memoryDeleteDialogFragment) {
            this.f51801a = memoryDeleteDialogFragment;
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void a() {
            this.f51801a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void b() {
            this.f51801a.dismiss();
            Intent intent = new Intent();
            intent.putExtra("MemoryDelete", true);
            r.w().O(MemoriesImageActivity.this.f51800c);
            MemoriesImageActivity.this.setResult(PointerIconCompat.TYPE_NO_DROP, intent);
            MemoriesImageActivity.this.finish();
        }
    }

    private boolean hh() {
        return EasyPermissions.a(this, bp.b.a());
    }

    private void ih() {
        MemoryDeleteDialogFragment memoryDeleteDialogFragmentJc = MemoryDeleteDialogFragment.Jc();
        memoryDeleteDialogFragmentJc.Lc(new a(memoryDeleteDialogFragmentJc));
        memoryDeleteDialogFragmentJc.show(getSupportFragmentManager(), "MemoryDeleteDialogFragment");
    }

    private void initView() {
        this.f51799b.f58924g.set(true);
        this.f51799b.f58923f.set(true);
        this.f51799b.f58921d.set(true);
        this.f51799b.f58922e.set(true);
        this.f51799b.f58927o.set(this.f51800c.getDeviceAlias());
        this.f51799b.f58928p.set(new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Long.valueOf(this.f51800c.getTimestamp())));
        oh(this.f51798a.f28259d);
        oh(this.f51798a.f28258c);
        this.f51799b.f58925i.set(this.f51800c.isMark());
    }

    private void jh() {
        this.f51799b.w(this.f51800c);
    }

    private void kh() {
        if (this.f51799b.f58925i.get()) {
            this.f51800c.setMark(true);
            this.f51799b.H(this.f51800c);
        } else {
            this.f51800c.setMark(false);
            this.f51799b.H(this.f51800c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(View view) {
        this.f51799b.f58930r.set(!r2.get());
        rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(String str) {
        TSnackbar.A(TSnackbar.s(this), str, -1).O();
    }

    private void nh(int i11, String str) {
        EasyPermissions.f(this, str, i11, bp.b.a());
    }

    private void oh(SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.setImage(ImageSource.uri(this.f51800c.getThumbnailPath()));
        subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: xv.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f92916a.lh(view);
            }
        });
    }

    private void ph() {
        Uri uriInsert;
        File file = new File(this.f51800c.getThumbnailPath());
        if (file.exists()) {
            if ("file".equals(Uri.fromFile(file).getScheme())) {
                try {
                    uriInsert = FileProvider.getUriForFile(this, a80.d.t().concat(".provider"), file);
                } catch (IllegalArgumentException e11) {
                    e11.printStackTrace();
                    return;
                }
            } else {
                uriInsert = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues());
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", uriInsert);
            intent.setType("image/*");
            startActivity(Intent.createChooser(intent, getString(R.string.memory_share)));
        }
    }

    private void qh() {
        i.d(this.f51799b.f58934x, this, new h80.b() { // from class: xv.i
            @Override // h80.b
            public final void a(Object obj) {
                this.f92915a.mh((String) obj);
            }
        });
    }

    private void rh() {
        boolean z11 = this.f51799b.f58929q.get() || this.f51799b.f58930r.get();
        getWindow().getDecorView().setSystemUiVisibility(z11 ? 14086 : 14080);
        if (z11) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(512);
        } else {
            WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
            attributes2.flags &= -1025;
            getWindow().setAttributes(attributes2);
            getWindow().clearFlags(512);
        }
        if (z11) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f51798a.f28261f.f30897a.getLayoutParams();
        int iL = j.l(this);
        int i11 = marginLayoutParams.bottomMargin;
        if (i11 < iL) {
            marginLayoutParams.bottomMargin = i11 + iL;
        }
        this.f51798a.f28261f.f30897a.setLayoutParams(marginLayoutParams);
    }

    public void L7() {
        Intent intent = new Intent();
        intent.putExtra("MemoryDelete", false);
        intent.putExtra("MemoryBean", this.f51800c);
        setResult(PointerIconCompat.TYPE_NO_DROP, intent);
        finish();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (2 == i11) {
            jh();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (3 == i11 && hh()) {
            jh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        L7();
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back /* 2131362176 */:
                onBackPressed();
                break;
            case R.id.iv_delete_item /* 2131365032 */:
            case R.id.tv_delete_item /* 2131369155 */:
                ih();
                break;
            case R.id.iv_download_item /* 2131365068 */:
            case R.id.tv_download_item /* 2131369218 */:
                if (!hh()) {
                    nh(2, getString(R.string.permission_storage_requested));
                } else {
                    jh();
                }
                break;
            case R.id.iv_favorite_item /* 2131365095 */:
            case R.id.tv_favorite_item /* 2131369302 */:
                this.f51799b.f58925i.set(!r2.get());
                kh();
                break;
            case R.id.iv_share_item /* 2131365407 */:
            case R.id.tv_share_item /* 2131369953 */:
                ph();
                uo.f.A();
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f51799b.f58929q.set(configuration.orientation == 2);
        rh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(128, 128);
        this.f51798a = (ActivityMemoriesImageBinding) DataBindingUtil.setContentView(this, R.layout.activity_memories_image);
        ((ViewGroup.MarginLayoutParams) findViewById(R.id.toolbar).getLayoutParams()).topMargin = j.E(this);
        j.f(this);
        j.Q(this);
        this.f51799b = (MemoriesViewModel) ViewModelProviders.of(this).get(MemoriesViewModel.class);
        this.f51798a.h(this);
        this.f51798a.f(this.f51799b);
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            Objects.requireNonNull(extras);
            this.f51800c = (MemoryBean) extras.getSerializable("MemoryBean");
        } else {
            this.f51800c = new MemoryBean();
        }
        initView();
        setRequestedOrientation(2);
        qh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        EasyPermissions.d(i11, strArr, iArr, this);
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
        new AppSettingsDialog.b(this).d(R.string.permission_setting_ask_again).c(R.string.common_ok).b(R.string.common_cancel).e(2 == i11 ? 3 : -1).a().d();
    }
}
