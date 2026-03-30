package com.tplink.iot.view.ipcamera.memories;

import android.content.ContentValues;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.x0;
import com.tplink.iot.databinding.DialogMemoryBottomOperationBinding;
import com.tplink.iot.databinding.ExoPlaybackControlViewBinding;
import com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpmediaother.memory.MemoryBean;
import df0.g;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.apache.commons.lang.e;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;
import vv.f;
import y70.r;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class MemoriesVideoPlayActivity extends BaseActivity implements f, EasyPermissions.PermissionCallbacks {
    private boolean A;
    private int B;
    private long H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MemoriesViewModel f51811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MemoryBean f51812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f51815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f51816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f51817g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PlayerView f51818i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewGroup f51819k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f51820o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f51821p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f51822q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f51823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Animation f51824s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Animation f51825v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Animation f51826w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Animation f51827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private q f51828y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f51829z = 0;
    private boolean I = false;

    class a implements i1.e {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B() {
            MemoriesVideoPlayActivity.this.L7();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void k(@NonNull PlaybackException playbackException) {
            int i11 = playbackException.errorCode;
            if (i11 == 4003) {
                MemoriesVideoPlayActivity.this.wh();
            } else if (i11 == 2005) {
                TSnackbar.z(TSnackbar.s(MemoriesVideoPlayActivity.this), R.string.record_error_video_damaged, -1).O();
                new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.memories.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f51863a.B();
                    }
                }, 2000L);
            }
        }
    }

    class b implements MemoryDeleteDialogFragment.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MemoryDeleteDialogFragment f51831a;

        b(MemoryDeleteDialogFragment memoryDeleteDialogFragment) {
            this.f51831a = memoryDeleteDialogFragment;
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void a() {
            this.f51831a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void b() {
            this.f51831a.dismiss();
            Intent intent = new Intent();
            intent.putExtra("MemoryDelete", true);
            r.w().O(MemoriesVideoPlayActivity.this.f51812b);
            MemoriesVideoPlayActivity.this.setResult(PointerIconCompat.TYPE_NO_DROP, intent);
            MemoriesVideoPlayActivity.this.finish();
        }
    }

    private void Ah() {
        if (this.f51811a.f58929q.get()) {
            this.f51822q.setVisibility(0);
            this.I = false;
        } else if (!this.f51811a.f58929q.get() || this.I) {
            this.f51822q.setVisibility(8);
            this.I = true;
        } else {
            this.f51822q.setVisibility(8);
            this.I = true;
        }
    }

    private void initData() {
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            Objects.requireNonNull(extras);
            this.f51812b = (MemoryBean) extras.getSerializable("MemoryBean");
        } else {
            this.f51812b = new MemoryBean();
        }
        oh(this.f51812b);
        this.f51824s = AnimationUtils.loadAnimation(this, R.anim.record_head_enter);
        this.f51825v = AnimationUtils.loadAnimation(this, R.anim.record_head_exit);
        this.f51826w = AnimationUtils.loadAnimation(this, R.anim.record_foot_enter);
        this.f51827x = AnimationUtils.loadAnimation(this, R.anim.record_foot_exit);
    }

    private void initView() {
        this.f51811a.f58924g.set(true);
        this.f51811a.f58923f.set(true);
        this.f51811a.f58921d.set(true);
        this.f51811a.f58922e.set(true);
        this.f51811a.f58930r.set(false);
        this.f51811a.f58927o.set(this.f51812b.getDeviceAlias());
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Long.valueOf(this.f51812b.getTimestamp()));
        this.f51811a.f58928p.set(str);
        this.f51811a.f58925i.set(this.f51812b.isMark());
        this.f51817g.setText(this.f51812b.getDeviceAlias());
        this.f51821p.setText(str);
        ExoPlaybackControlViewBinding exoPlaybackControlViewBinding = (ExoPlaybackControlViewBinding) DataBindingUtil.bind(this.f51818i.findViewById(R.id.exo_controller_container));
        exoPlaybackControlViewBinding.d(this.f51811a);
        exoPlaybackControlViewBinding.e(this);
        this.f51822q = exoPlaybackControlViewBinding.f31039o;
        this.f51823r = exoPlaybackControlViewBinding.f31040p;
        this.f51818i.setControllerVisibilityListener(new PlayerControlView.d() { // from class: xv.o
            @Override // com.google.android.exoplayer2.ui.PlayerControlView.d
            public final void d(int i11) {
                this.f92921a.sh(i11);
            }
        });
        this.f51818i.setControllerShowTimeoutMs(-1);
        ph(this.f51812b.getVideoPath());
    }

    private boolean jh() {
        return EasyPermissions.a(this, bp.b.a());
    }

    private void kh() {
        MemoryDeleteDialogFragment memoryDeleteDialogFragmentJc = MemoryDeleteDialogFragment.Jc();
        memoryDeleteDialogFragmentJc.Lc(new b(memoryDeleteDialogFragmentJc));
        memoryDeleteDialogFragmentJc.show(getSupportFragmentManager(), "MemoryDeleteDialogFragment");
    }

    private void lh() {
        this.f51811a.f58932v.set(true);
        r.w().s(this.f51812b).A(new df0.a() { // from class: xv.m
            @Override // df0.a
            public final void run() throws Exception {
                this.f92919a.qh();
            }
        }).N0(new g() { // from class: xv.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92920a.rh((Boolean) obj);
            }
        }, new bb.d());
    }

    private void mh() {
        if (this.f51811a.f58925i.get()) {
            this.f51812b.setMark(true);
            r.w().Q(this.f51812b);
        } else {
            this.f51812b.setMark(false);
            r.w().Q(this.f51812b);
        }
    }

    private void nh() {
        this.f51815e = findViewById(R.id.root_view);
        this.f51818i = (PlayerView) findViewById(R.id.video_view);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.video_play_layout);
        this.f51819k = viewGroup;
        View.inflate(this, R.layout.player_view_memories_surface_view, viewGroup);
        this.f51818i = (PlayerView) findViewById(R.id.video_view);
        this.f51820o = findViewById(R.id.view_bottom_operation);
        this.f51821p = (TextView) findViewById(R.id.video_play_time);
        DialogMemoryBottomOperationBinding dialogMemoryBottomOperationBinding = (DialogMemoryBottomOperationBinding) DataBindingUtil.bind(this.f51820o);
        dialogMemoryBottomOperationBinding.e(this);
        dialogMemoryBottomOperationBinding.d(this.f51811a);
    }

    private void oh(MemoryBean memoryBean) {
        String strExtractMetadata;
        this.f51814d = 640;
        this.f51813c = 360;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        String strExtractMetadata2 = null;
        try {
            mediaMetadataRetriever.setDataSource(memoryBean.getVideoPath());
            strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            try {
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            strExtractMetadata = null;
        }
        if (e.d(strExtractMetadata) || e.d(strExtractMetadata2)) {
            strExtractMetadata = "640";
            strExtractMetadata2 = "360";
        }
        this.f51814d = Integer.parseInt(strExtractMetadata);
        this.f51813c = Integer.parseInt(strExtractMetadata2);
    }

    private void ph(String str) {
        uh();
        if (str.contains("Summary")) {
            this.f51828y = new r1.b(this, new o(this)).z();
        } else {
            j00.d dVar = new j00.d(this);
            dVar.i(2);
            this.f51828y = new r1.b(this, dVar).z();
        }
        this.f51828y.V(new a());
        this.f51818i.setPlayer(this.f51828y);
        this.f51828y.I(this.A);
        this.f51828y.Q(this.B, this.H);
        this.f51828y.S(new x0.c().m(Uri.parse("file://" + str)).i("video/mp4").a());
        this.f51828y.prepare();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh() throws Exception {
        this.f51811a.f58932v.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(Boolean bool) throws Exception {
        TSnackbar.z(TSnackbar.s(this), R.string.memory_record_save_success, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(int i11) {
        this.f51823r.startAnimation(i11 == 0 ? this.f51826w : this.f51827x);
        MemoriesViewModel memoriesViewModel = this.f51811a;
        int i12 = memoriesViewModel.f58931s - i11;
        memoriesViewModel.f58931s = i12;
        if (i12 < 0) {
            memoriesViewModel.f58931s = 0;
            memoriesViewModel.f58930r.set(!r3.get());
            zh();
        }
        Ah();
    }

    private void th() {
        q qVar = this.f51828y;
        if (qVar != null) {
            qVar.I(false);
        }
    }

    private void uh() {
        q qVar = this.f51828y;
        if (qVar != null) {
            this.H = qVar.getCurrentPosition();
            this.B = this.f51828y.G();
            this.A = this.f51828y.v();
            this.f51828y.release();
            this.f51828y = null;
        }
    }

    private void vh(int i11, String str) {
        EasyPermissions.f(this, str, i11, bp.b.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh() {
        int i11 = this.f51829z + 1;
        this.f51829z = i11;
        if (i11 >= 3) {
            this.f51829z = 3;
            return;
        }
        q qVar = this.f51828y;
        if (qVar != null) {
            qVar.prepare();
            this.f51828y.play();
        }
    }

    private void xh() {
        Uri uriInsert;
        File file = new File(this.f51812b.getVideoPath());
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
            intent.setType("video/*");
            startActivity(Intent.createChooser(intent, getString(R.string.memory_share)));
        }
    }

    public void L7() {
        Intent intent = new Intent();
        intent.putExtra("MemoryDelete", false);
        intent.putExtra("MemoryBean", this.f51812b);
        setResult(PointerIconCompat.TYPE_NO_DROP, intent);
        finish();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (2 == i11) {
            lh();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (3 == i11 && jh()) {
            lh();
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
                kh();
                break;
            case R.id.iv_download_item /* 2131365068 */:
            case R.id.tv_download_item /* 2131369218 */:
                if (!jh()) {
                    vh(2, getString(R.string.permission_storage_requested));
                } else {
                    lh();
                }
                break;
            case R.id.iv_favorite_item /* 2131365095 */:
            case R.id.tv_favorite_item /* 2131369302 */:
                this.f51811a.f58925i.set(!r2.get());
                mh();
                break;
            case R.id.iv_share_item /* 2131365407 */:
            case R.id.tv_share_item /* 2131369953 */:
                xh();
                uo.f.A();
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f51811a.f58929q.set(configuration.orientation == 2);
        yh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(128, 128);
        setContentView(R.layout.activity_memories_video);
        ((ViewGroup.MarginLayoutParams) findViewById(R.id.toolbar).getLayoutParams()).topMargin = j.E(this);
        j.f(this);
        j.Q(this);
        this.f51811a = (MemoriesViewModel) ViewModelProviders.of(this).get(MemoriesViewModel.class);
        nh();
        initData();
        initView();
        yh();
        setRequestedOrientation(2);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        uh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        th();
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

    public void yh() {
        zh();
        Ah();
    }

    public void zh() {
        boolean z11 = this.f51811a.f58929q.get() || this.f51811a.f58930r.get();
        if (this.f51811a.f58929q.get()) {
            this.f51815e.setBackgroundColor(ContextCompat.getColor(this, R.color.pure_black));
        } else if (this.f51811a.f58930r.get()) {
            this.f51815e.setBackgroundColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
        } else {
            this.f51815e.setBackgroundColor(ContextCompat.getColor(this, R.color.pure_white));
        }
        getWindow().getDecorView().setSystemUiVisibility(z11 ? 14086 : 14080);
        ActionBar supportActionBar = getSupportActionBar();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f51819k.getLayoutParams();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        if (this.f51811a.f58929q.get()) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(512);
            marginLayoutParams.width = displayMetrics.widthPixels;
            marginLayoutParams.height = displayMetrics.heightPixels;
            marginLayoutParams.topMargin = 0;
            if (supportActionBar != null) {
                supportActionBar.hide();
            }
        } else {
            WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
            attributes2.flags &= -1025;
            getWindow().setAttributes(attributes2);
            getWindow().clearFlags(512);
            int i11 = displayMetrics.widthPixels;
            marginLayoutParams.width = i11;
            marginLayoutParams.height = (int) (i11 / (this.f51814d / this.f51813c));
            marginLayoutParams.topMargin = a30.d.a(80, this);
            if (supportActionBar != null) {
                supportActionBar.show();
            }
        }
        this.f51819k.setLayoutParams(marginLayoutParams);
        if (this.f51811a.f58929q.get()) {
            this.f51816f.setVisibility(8);
        } else if (this.f51811a.f58930r.get()) {
            this.f51816f.setVisibility(4);
        } else {
            this.f51816f.setVisibility(0);
        }
        this.f51820o.setVisibility(z11 ? 8 : 0);
        this.f51821p.setVisibility(z11 ? 8 : 0);
        if (z11) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f51820o.getLayoutParams();
        int iL = j.l(this);
        int i12 = marginLayoutParams2.bottomMargin;
        if (i12 < iL) {
            marginLayoutParams2.bottomMargin = i12 + iL;
        }
        this.f51820o.setLayoutParams(marginLayoutParams2);
    }
}
