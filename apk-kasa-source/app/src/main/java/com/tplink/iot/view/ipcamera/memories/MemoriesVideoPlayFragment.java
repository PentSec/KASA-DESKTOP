package com.tplink.iot.view.ipcamera.memories;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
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
import androidx.databinding.Observable;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.source.e;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.x0;
import com.tplink.iot.Utils.t0;
import com.tplink.iot.databinding.ActivityMemoriesVideoBinding;
import com.tplink.iot.databinding.ExoPlaybackControlViewBinding;
import com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpmediaother.memory.MemoryBean;
import df0.g;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;
import vv.f;
import y70.r;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesVideoPlayFragment extends BaseFragment implements f, EasyPermissions.PermissionCallbacks {
    private boolean A;
    private int B;
    private long H;
    private Context I;
    private MemoriesDisplayActivity L;
    private boolean M;
    private boolean P;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MemoriesViewModel f51833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MemoryBean f51834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ActivityMemoriesVideoBinding f51835e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51837g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f51838i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PlayerView f51839k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ViewGroup f51840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f51841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f51842q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f51843r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f51844s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Animation f51845v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Animation f51846w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Animation f51847x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Animation f51848y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q f51849z;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            MemoriesVideoPlayFragment.this.f51835e.f28279f.f30900d.setText(!MemoriesVideoPlayFragment.this.f51833c.f58925i.get() ? R.string.common_favorite_low_case : R.string.tap_remove_favorite);
        }
    }

    class c implements MemoryDeleteDialogFragment.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MemoryDeleteDialogFragment f51852a;

        c(MemoryDeleteDialogFragment memoryDeleteDialogFragment) {
            this.f51852a = memoryDeleteDialogFragment;
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void a() {
            this.f51852a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void b() {
            this.f51852a.dismiss();
            Intent intent = new Intent();
            intent.putExtra("MemoryDelete", true);
            r.w().O(MemoriesVideoPlayFragment.this.f51834d);
            MemoriesVideoPlayFragment.this.L.setResult(PointerIconCompat.TYPE_NO_DROP, intent);
            MemoriesVideoPlayFragment.this.L.finish();
        }
    }

    public MemoriesVideoPlayFragment() {
        t0.a();
        this.M = false;
        this.P = false;
    }

    private void Ad(View view) {
        this.f51838i = view.findViewById(R.id.root_view);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.video_play_layout);
        this.f51840o = viewGroup;
        View.inflate(this.I, R.layout.player_view_memories_surface_view, viewGroup);
        this.f51839k = (PlayerView) view.findViewById(R.id.video_view);
        if (n00.a.d(getContext())) {
            ((DefaultTimeBar) view.findViewById(R.id.exo_progress)).setRotation(180.0f);
        }
        this.f51841p = view.findViewById(R.id.view_bottom_operation);
        this.f51842q = (TextView) view.findViewById(R.id.video_play_time);
        this.f51835e.h(this);
        this.f51835e.f(this.f51833c);
    }

    private void Cd() throws Throwable {
        Ed(this.f51834d);
        this.f51845v = AnimationUtils.loadAnimation(this.I, R.anim.record_head_enter);
        this.f51846w = AnimationUtils.loadAnimation(this.I, R.anim.record_head_exit);
        this.f51847x = AnimationUtils.loadAnimation(this.I, R.anim.record_foot_enter);
        this.f51848y = AnimationUtils.loadAnimation(this.I, R.anim.record_foot_exit);
    }

    private void Dd() {
        this.f51833c.f58927o.set(this.f51834d.getDeviceAlias());
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Long.valueOf(this.f51834d.getTimestamp()));
        this.f51833c.f58928p.set(str);
        this.f51833c.f58925i.set(this.f51834d.isMark());
        this.f51842q.setText(str);
    }

    private void Ed(MemoryBean memoryBean) throws Throwable {
        this.f51837g = 640;
        this.f51836f = 360;
        int[] iArrV = a80.d.v(memoryBean.getVideoPath());
        if (iArrV == null || iArrV.length != 2) {
            return;
        }
        this.f51837g = iArrV[0];
        this.f51836f = iArrV[1];
    }

    private void Gd(String str) {
        fe();
        rd();
        de(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ld(@NonNull PlaybackException playbackException) {
        int i11 = playbackException.errorCode;
        return i11 == 4001 || i11 == 4002 || i11 == 4003 || i11 == 4004 || i11 == 4005;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od() throws Exception {
        this.f51833c.f58932v.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sd(Boolean bool) throws Exception {
        TSnackbar.z(TSnackbar.t(this), R.string.memory_record_save_success, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wd(int i11) {
        this.f51844s.startAnimation(i11 == 0 ? this.f51847x : this.f51848y);
        MemoriesViewModel memoriesViewModel = this.f51833c;
        int i12 = memoriesViewModel.f58931s - i11;
        memoriesViewModel.f58931s = i12;
        if (i12 < 0) {
            memoriesViewModel.f58931s = 0;
            memoriesViewModel.f58930r.set(!r3.get());
            pe();
        }
        re();
    }

    private void ce() {
        q qVar = this.f51849z;
        if (qVar != null) {
            qVar.I(false);
        }
    }

    private void de(String str) {
        this.f51849z.k(new e(getContext()).a(new x0.c().m(Uri.parse("file://" + str)).i("video/mp4").a()));
        this.f51849z.prepare();
    }

    private void fe() {
        q qVar = this.f51849z;
        if (qVar != null) {
            this.H = qVar.getCurrentPosition();
            this.B = this.f51849z.G();
            this.A = this.f51849z.v();
            this.f51849z.release();
            this.f51849z = null;
        }
    }

    private void initView() {
        this.f51833c.f58924g.set(true);
        this.f51833c.f58923f.set(true);
        this.f51833c.f58921d.set(true);
        this.f51833c.f58922e.set(true);
        ExoPlaybackControlViewBinding exoPlaybackControlViewBinding = (ExoPlaybackControlViewBinding) DataBindingUtil.bind(this.f51839k.findViewById(R.id.exo_controller_container));
        exoPlaybackControlViewBinding.d(this.f51833c);
        exoPlaybackControlViewBinding.e(this);
        this.f51843r = exoPlaybackControlViewBinding.f31039o;
        this.f51844s = exoPlaybackControlViewBinding.f31040p;
        this.f51839k.setControllerVisibilityListener(new PlayerControlView.d() { // from class: xv.r
            @Override // com.google.android.exoplayer2.ui.PlayerControlView.d
            public final void d(int i11) {
                this.f92924a.Wd(i11);
            }
        });
        this.f51839k.setControllerShowTimeoutMs(-1);
        Gd(this.f51834d.getVideoPath());
        this.f51833c.f58929q.set(getResources().getConfiguration().orientation == 2);
        ne();
        this.f51833c.f58925i.addOnPropertyChangedCallback(new a());
    }

    private void je(int i11, String str) {
        EasyPermissions.f(this.L, str, i11, bp.b.a());
    }

    private void le() {
        Uri uriInsert;
        File file = new File(this.f51834d.getVideoPath());
        if (file.exists()) {
            if ("file".equals(Uri.fromFile(file).getScheme())) {
                try {
                    uriInsert = FileProvider.getUriForFile(this.I, a80.d.t().concat(".provider"), file);
                } catch (IllegalArgumentException e11) {
                    e11.printStackTrace();
                    return;
                }
            } else {
                uriInsert = this.I.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues());
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", uriInsert);
            intent.setType("video/*");
            startActivity(Intent.createChooser(intent, getString(R.string.memory_share)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        if (this.M) {
            return;
        }
        this.M = true;
        Gd(this.f51834d.getVideoPath());
        q qVar = this.f51849z;
        if (qVar != null) {
            qVar.Q(this.B, this.H);
        }
    }

    private boolean qd() {
        return EasyPermissions.a(this.I, bp.b.a());
    }

    private void rd() {
        if (this.f51849z == null) {
            j00.d dVar = new j00.d(this.I, this.M);
            dVar.i(2);
            r1 r1VarZ = new r1.b(this.I, dVar).z();
            this.f51849z = r1VarZ;
            r1VarZ.V(new b());
        }
        this.f51839k.setPlayer(this.f51849z);
        this.f51849z.I(this.A);
        this.f51849z.Q(this.B, this.H);
    }

    private void re() {
        if (this.f51833c.f58929q.get()) {
            this.f51843r.setVisibility(0);
            this.P = false;
        } else if (!this.f51833c.f58929q.get() || this.P) {
            this.f51843r.setVisibility(8);
            this.P = true;
        } else {
            this.f51843r.setVisibility(8);
            this.P = true;
        }
    }

    private void sd() {
        MemoryDeleteDialogFragment memoryDeleteDialogFragmentJc = MemoryDeleteDialogFragment.Jc();
        memoryDeleteDialogFragmentJc.Lc(new c(memoryDeleteDialogFragmentJc));
        memoryDeleteDialogFragmentJc.show(this.L.getSupportFragmentManager(), "MemoryDeleteDialogFragment");
    }

    private void td() {
        this.f51833c.f58932v.set(true);
        r.w().s(this.f51834d).A(new df0.a() { // from class: xv.p
            @Override // df0.a
            public final void run() throws Exception {
                this.f92922a.Od();
            }
        }).N0(new g() { // from class: xv.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92923a.Sd((Boolean) obj);
            }
        }, new bb.d());
    }

    private void ud() {
        if (this.f51833c.f58925i.get()) {
            this.f51834d.setMark(true);
            r.w().Q(this.f51834d);
        } else {
            this.f51834d.setMark(false);
            r.w().Q(this.f51834d);
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (2 == i11) {
            td();
        }
    }

    public void ne() {
        pe();
        re();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (3 == i11 && qd()) {
            td();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.I = context;
        this.L = (MemoriesDisplayActivity) context;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        yd();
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
                sd();
                break;
            case R.id.iv_download_item /* 2131365068 */:
            case R.id.tv_download_item /* 2131369218 */:
                if (!qd()) {
                    je(2, getString(R.string.permission_storage_requested));
                } else {
                    td();
                }
                break;
            case R.id.iv_favorite_item /* 2131365095 */:
            case R.id.tv_favorite_item /* 2131369302 */:
                this.f51833c.f58925i.set(!r2.get());
                ud();
                break;
            case R.id.iv_share_item /* 2131365407 */:
            case R.id.tv_share_item /* 2131369953 */:
                le();
                uo.f.A();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MemoriesViewModel memoriesViewModel = this.f51833c;
        if (memoriesViewModel == null) {
            return;
        }
        memoriesViewModel.f58929q.set(configuration.orientation == 2);
        ne();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ActivityMemoriesVideoBinding activityMemoriesVideoBindingD = ActivityMemoriesVideoBinding.d(layoutInflater, viewGroup, false);
        this.f51835e = activityMemoriesVideoBindingD;
        return activityMemoriesVideoBindingD.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        fe();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ce();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        EasyPermissions.d(i11, strArr, iArr, this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        this.f51833c = (MemoriesViewModel) ViewModelProviders.of(this.L).get(MemoriesViewModel.class);
        Ad(view);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f51834d = (MemoryBean) arguments.getSerializable("MemoryBean");
        } else {
            this.f51834d = new MemoryBean();
        }
        Cd();
        initView();
        this.L.setRequestedOrientation(2);
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
        new AppSettingsDialog.b(this).d(R.string.permission_setting_ask_again).c(R.string.common_ok).b(R.string.common_cancel).e(2 == i11 ? 3 : -1).a().d();
    }

    public void pe() {
        boolean z11 = this.f51833c.f58929q.get() || this.f51833c.f58930r.get();
        if (this.f51833c.f58929q.get()) {
            this.f51838i.setBackgroundColor(ContextCompat.getColor(this.I, R.color.pure_black));
        } else if (this.f51833c.f58930r.get()) {
            this.f51838i.setBackgroundColor(ContextCompat.getColor(this.I, R.color.common_iot_dark_black));
        } else {
            this.f51838i.setBackgroundColor(ContextCompat.getColor(this.I, R.color.pure_white));
        }
        this.L.getWindow().getDecorView().setSystemUiVisibility(z11 ? 14086 : 14080);
        ActionBar supportActionBar = this.L.getSupportActionBar();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f51840o.getLayoutParams();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.L.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        if (this.f51833c.f58929q.get()) {
            WindowManager.LayoutParams attributes = this.L.getWindow().getAttributes();
            attributes.flags |= 1024;
            this.L.getWindow().setAttributes(attributes);
            this.L.getWindow().addFlags(512);
            marginLayoutParams.width = displayMetrics.widthPixels;
            marginLayoutParams.height = displayMetrics.heightPixels;
            marginLayoutParams.topMargin = 0;
            if (supportActionBar != null) {
                supportActionBar.hide();
            }
        } else {
            WindowManager.LayoutParams attributes2 = this.L.getWindow().getAttributes();
            attributes2.flags &= -1025;
            this.L.getWindow().setAttributes(attributes2);
            this.L.getWindow().clearFlags(512);
            int i11 = displayMetrics.widthPixels;
            marginLayoutParams.width = i11;
            marginLayoutParams.height = (int) (i11 / (this.f51837g / this.f51836f));
            if ("4:3".equals(this.f51834d.getViewRatio())) {
                marginLayoutParams.topMargin = a30.d.a(63, this.I);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f51842q.getLayoutParams();
                marginLayoutParams2.topMargin = a30.d.a(74, this.I);
                this.f51842q.setLayoutParams(marginLayoutParams2);
            } else {
                marginLayoutParams.topMargin = a30.d.a(97, this.I);
            }
            if (supportActionBar != null) {
                supportActionBar.show();
            }
        }
        this.f51840o.setLayoutParams(marginLayoutParams);
        this.f51841p.setVisibility(z11 ? 8 : 0);
        this.f51842q.setVisibility(z11 ? 8 : 0);
        if (z11) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f51841p.getLayoutParams();
        int iL = j.l(this.L);
        int i12 = marginLayoutParams3.bottomMargin;
        if (i12 < iL) {
            marginLayoutParams3.bottomMargin = i12 + iL;
        }
        this.f51841p.setLayoutParams(marginLayoutParams3);
    }

    public void yd() {
        Intent intent = new Intent();
        intent.putExtra("MemoryDelete", false);
        intent.putExtra("MemoryBean", this.f51834d);
        this.L.setResult(PointerIconCompat.TYPE_NO_DROP, intent);
        this.L.finish();
    }

    class b implements i1.e {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B() {
            MemoriesVideoPlayFragment.this.yd();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void k(@NonNull PlaybackException playbackException) {
            if (t0.a() && !MemoriesVideoPlayFragment.this.M && MemoriesVideoPlayFragment.this.Ld(playbackException)) {
                MemoriesVideoPlayFragment.this.me();
            } else if (playbackException.errorCode == 2005) {
                TSnackbar.z(TSnackbar.t(MemoriesVideoPlayFragment.this), R.string.record_error_video_damaged, -1).O();
                new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.memories.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f51864a.B();
                    }
                }, 2000L);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, u3.m
        public void u(int i11, int i12) {
        }
    }
}
