package com.tplink.iot.view.ipcamera.play;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.Observable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.Utils.ScreenOrientationListenHelper;
import com.tplink.iot.view.ipcamera.memories.MemoriesFragment;
import com.tplink.iot.view.ipcamera.widget.dialog.FilterBeans;
import com.tplink.iot.view.ipcamera.widget.dialog.PlayBackFilterSheetDialog;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackClipViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocamera/play/PlaybackAndMemoriesActivity")
public class PlaybackAndMemoriesActivity extends BaseActivity implements ViewPager.OnPageChangeListener, View.OnClickListener, MemoriesFragment.c, PlayBackFilterSheetDialog.c {
    private static final String I = "PlaybackAndMemoriesActivity";
    private PlayBackClipViewModel H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f52342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f52343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f52344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f52345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f52346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f52347g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f52348i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EasyViewPager f52349k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TabLayout.Tab f52350o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f52351p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TimeZone f52354s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ScreenOrientationListenHelper f52357x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PlaybackMainViewModel f52358y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PlayBackControlViewModel f52359z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52341a = "playback";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f52352q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f52353r = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private HashMap<String, BaseFragment> f52355v = new HashMap<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList<String> f52356w = new ArrayList<>();
    private FilterBeans A = new FilterBeans(null, null, new ArrayList());
    private boolean B = false;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            PlaybackAndMemoriesActivity.this.f52344d.setVisibility(PlaybackAndMemoriesActivity.this.f52358y.W.get() ? 4 : 0);
            PlaybackAndMemoriesActivity.this.f52343c.setBackgroundColor(PlaybackAndMemoriesActivity.this.f52358y.W.get() ? ContextCompat.getColor(PlaybackAndMemoriesActivity.this, R.color.background_black) : ContextCompat.getColor(PlaybackAndMemoriesActivity.this, R.color.white));
            PlaybackAndMemoriesActivity playbackAndMemoriesActivity = PlaybackAndMemoriesActivity.this;
            playbackAndMemoriesActivity.Sh(playbackAndMemoriesActivity.f52358y.W.get());
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52361a;

        static {
            int[] iArr = new int[ScreenOrientationListenHelper.Orientation.values().length];
            f52361a = iArr;
            try {
                iArr[ScreenOrientationListenHelper.Orientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52361a[ScreenOrientationListenHelper.Orientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52361a[ScreenOrientationListenHelper.Orientation.REVERSE_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface c {
        void a(MemoriesFragment memoriesFragment);
    }

    private class d extends FragmentPagerAdapter {
        d(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i11) {
            return (Fragment) PlaybackAndMemoriesActivity.this.f52355v.get(i11 == 0 ? "playback" : "memory");
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int i11) {
            return (CharSequence) PlaybackAndMemoriesActivity.this.f52356w.get(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface e {
        void a(PlayBackMainFragment playBackMainFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ah(MotionEvent motionEvent, PlayBackMainFragment playBackMainFragment) {
        if (playBackMainFragment.yd()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                VodMediaAPI.disableRelayTimer();
            } else if (action == 1 || action == 3) {
                VodMediaAPI.enableRelayTimer();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
        if (!this.f52358y.W.get() && z11 && ScreenOrientationListenHelper.e(this) && orientation != null && "playback".equals(this.f52341a)) {
            int i11 = b.f52361a[orientation.ordinal()];
            if (i11 == 1) {
                setRequestedOrientation(1);
            } else if (i11 == 2) {
                setRequestedOrientation(0);
            } else {
                if (i11 != 3) {
                    return;
                }
                setRequestedOrientation(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool != null) {
            if (bool.booleanValue()) {
                uh();
            } else {
                th();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            this.f52359z.f59287q.set(true);
            this.f52346f.setVisibility(0);
            this.B = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Eh(p20.a aVar) {
        List list = (List) aVar.a();
        if (list != null) {
            list.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool != null) {
            this.f52352q = bool.booleanValue();
            TextView textView = this.f52351p;
            if (textView != null) {
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, vh(), (Drawable) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(p20.a aVar) {
        String str = (String) aVar.a();
        if (str != null) {
            this.f52358y.L(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(p20.a aVar) {
        qt.b bVar = (qt.b) aVar.a();
        if (bVar != null) {
            if (bVar.d()) {
                qb0.a.f(I, "error " + bVar);
                if (bVar.b() instanceof MediaException) {
                    int errorCode = ((MediaException) bVar.b()).getErrorCode();
                    if (errorCode == -10001) {
                        this.f52358y.Z.postValue(new p20.a<>(Boolean.TRUE));
                    } else if (errorCode == -3200002) {
                        this.f52358y.L(getString(R.string.live_video_record_insufficient_space));
                    } else if (errorCode == -3200003 || errorCode == -3200004) {
                        this.f52358y.L(getString(R.string.live_video_record_insufficient_space_saved));
                    } else if (errorCode == -3200001) {
                        this.f52358y.L(getString(R.string.live_video_record_too_short));
                    }
                }
            }
            if ("memory".equals(this.f52341a)) {
                Kh(new c() { // from class: com.tplink.iot.view.ipcamera.play.m3
                    @Override // com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity.c
                    public final void a(MemoriesFragment memoriesFragment) {
                        memoriesFragment.Le();
                    }
                });
            } else {
                this.H.p();
            }
        }
    }

    public static void Ih(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) PlaybackAndMemoriesActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    public static void Jh(Context context, String str, long j11) {
        Intent intent = new Intent(context, (Class<?>) PlaybackAndMemoriesActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("record_time", j11);
        context.startActivity(intent);
    }

    private void Kh(c cVar) {
        BaseFragment baseFragment = this.f52355v.get("memory");
        if (baseFragment instanceof MemoriesFragment) {
            cVar.a((MemoriesFragment) baseFragment);
        }
    }

    private void Lh() {
        if (this.f52354s == null) {
            this.f52354s = TimeZone.getDefault();
            TimeZone.setDefault(TimeZone.getTimeZone(a30.f.c(a30.f.d())));
        }
    }

    private void Mh(e eVar) {
        BaseFragment baseFragment = this.f52355v.get("playback");
        if (baseFragment instanceof PlayBackMainFragment) {
            eVar.a((PlayBackMainFragment) baseFragment);
        }
    }

    private void Nh() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof PlayBackMainFragment) {
                this.f52355v.put("playback", (BaseFragment) fragment);
            } else if (fragment instanceof MemoriesFragment) {
                this.f52355v.put("memory", (BaseFragment) fragment);
            }
        }
    }

    private void Oh() {
        TimeZone timeZone = this.f52354s;
        if (timeZone != null) {
            TimeZone.setDefault(timeZone);
        }
    }

    private void Ph() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.f52357x;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.g();
        }
    }

    private void Qh() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.f52357x;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.h();
        }
    }

    private void Rh() {
        this.f52358y.y().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.s3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52730a.Ch((p20.a) obj);
            }
        });
        this.f52359z.O().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.t3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52739a.Dh((p20.a) obj);
            }
        });
        this.f52359z.P().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.u3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PlaybackAndMemoriesActivity.Eh((p20.a) obj);
            }
        });
        this.H.s().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.v3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52754a.Fh((p20.a) obj);
            }
        });
        this.H.w().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.j3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52659a.Gh((p20.a) obj);
            }
        });
        this.H.r().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.k3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52668a.Hh((p20.a) obj);
            }
        });
        this.f52358y.W.addOnPropertyChangedCallback(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh(boolean z11) {
        getWindow().getDecorView().setSystemUiVisibility(z11 ? 13572 : 12544);
        if (z11) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(512);
            return;
        }
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
        getWindow().clearFlags(512);
    }

    private void Th() {
        if (this.f52358y.f59321z.get()) {
            this.f52344d.setVisibility(8);
            this.f52349k.setScroll(false);
            this.f52341a = "playback";
        } else {
            this.f52344d.setVisibility(0);
            this.f52349k.setScroll(true);
        }
        BaseFragment baseFragment = this.f52355v.get("playback");
        if (baseFragment instanceof PlayBackMainFragment) {
            ((PlayBackMainFragment) baseFragment).ne();
        }
    }

    private void Uh(e eVar) {
        if ("playback".equals(this.f52341a)) {
            Mh(eVar);
        }
    }

    private void sh() {
        BaseFragment baseFragment = this.f52355v.get("memory");
        if (baseFragment instanceof MemoriesFragment) {
            ((MemoriesFragment) baseFragment).Ad();
        }
    }

    private Drawable vh() {
        if (this.f52352q) {
            return ContextCompat.getDrawable(this, 2131234176);
        }
        return null;
    }

    private void wh() {
        if (!(this.f52355v.get("playback") instanceof PlayBackMainFragment)) {
            this.f52355v.put("playback", new PlayBackMainFragment());
        }
        if (this.f52355v.get("memory") instanceof MemoriesFragment) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", this.f52342b);
        MemoriesFragment memoriesFragment = new MemoriesFragment();
        memoriesFragment.setArguments(bundle);
        memoriesFragment.De(this);
        this.f52355v.put("memory", memoriesFragment);
    }

    private void xh() {
        ScreenOrientationListenHelper screenOrientationListenHelper = new ScreenOrientationListenHelper(this);
        this.f52357x = screenOrientationListenHelper;
        screenOrientationListenHelper.f(new ScreenOrientationListenHelper.b() { // from class: com.tplink.iot.view.ipcamera.play.r3
            @Override // com.tplink.iot.Utils.ScreenOrientationListenHelper.b
            public final void a(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
                this.f52721a.Bh(z11, orientation);
            }
        });
    }

    private void yh(Bundle bundle) {
        this.f52343c = findViewById(R.id.root_view);
        this.f52344d = findViewById(R.id.playback_memory_header);
        this.f52345e = (ImageView) findViewById(R.id.playback_memory_back);
        this.f52346f = (ImageView) findViewById(R.id.playback_memory_filter_action);
        this.f52347g = (ImageView) findViewById(R.id.playback_memory_edit_action);
        TextView textView = (TextView) findViewById(R.id.memories_edit_title);
        this.f52348i = textView;
        textView.setVisibility(8);
        this.f52347g.setVisibility(4);
        this.f52346f.setVisibility(8);
        this.f52345e.setOnClickListener(this);
        this.f52346f.setOnClickListener(this);
        this.f52347g.setOnClickListener(this);
        this.f52356w.add(getString(R.string.playback_title));
        this.f52356w.add(getString(R.string.memory_title));
        EasyViewPager easyViewPager = (EasyViewPager) findViewById(R.id.playback_memory_content);
        this.f52349k = easyViewPager;
        easyViewPager.setAdapter(new d(getSupportFragmentManager()));
        this.f52349k.addOnPageChangeListener(this);
        TabLayout tabLayout = (TabLayout) findViewById(R.id.playback_memory_tab);
        tabLayout.setupWithViewPager(this.f52349k);
        if (tabLayout.getTabCount() >= 2) {
            this.f52350o = tabLayout.getTabAt(1);
        }
        TabLayout.Tab tab = this.f52350o;
        if (tab != null) {
            tab.setCustomView(R.layout.memory_tablayb_item);
            if (this.f52350o.getCustomView() != null) {
                this.f52351p = (TextView) this.f52350o.getCustomView().findViewById(R.id.tab_text);
            }
            TextView textView2 = this.f52351p;
            if (textView2 != null) {
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, vh(), (Drawable) null);
            }
        }
        if (bundle != null) {
            Nh();
        }
        wh();
    }

    private boolean zh() {
        BaseFragment baseFragment = this.f52355v.get("memory");
        if (baseFragment instanceof MemoriesFragment) {
            return ((MemoriesFragment) baseFragment).Wd();
        }
        return false;
    }

    @Override // com.tplink.iot.view.ipcamera.widget.dialog.PlayBackFilterSheetDialog.c
    public void F2(FilterBeans filterBeans) {
        this.A = filterBeans;
        if (filterBeans.getChosenTypes().size() == 0) {
            this.f52359z.J0();
            this.f52346f.setImageResource(R.mipmap.memory_filter);
        } else {
            this.f52359z.F(-1, -1, filterBeans.getChosenTypes());
            this.f52346f.setImageResource(R.mipmap.nav_blue_filter);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void M(int i11) {
        if (i11 <= 1) {
            this.f52348i.setText(getString(R.string.memory_filter_select, "" + i11));
        } else {
            this.f52348i.setText(getString(R.string.memory_filter_selects, "" + i11));
        }
        this.f52345e.setImageResource(R.mipmap.close);
        this.f52348i.setVisibility(0);
        this.f52347g.setImageResource(zh() ? R.mipmap.memory_edit_selected : R.mipmap.memory_edit_unselected);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(final MotionEvent motionEvent) {
        try {
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            Uh(new e() { // from class: com.tplink.iot.view.ipcamera.play.i3
                @Override // com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity.e
                public final void a(PlayBackMainFragment playBackMainFragment) {
                    PlaybackAndMemoriesActivity.Ah(motionEvent, playBackMainFragment);
                }
            });
            return zDispatchTouchEvent;
        } catch (IllegalArgumentException e11) {
            qb0.a.f(I, Log.getStackTraceString(e11));
            return false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 != 100 || intent == null) {
            return;
        }
        this.f52358y.P.setValue(Integer.valueOf(intent.getIntExtra("arg_result", 0)));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if ("playback".equals(this.f52341a)) {
            if (this.f52358y.f59321z.get()) {
                this.f52358y.P(false);
                this.f52358y.B.set(false);
                this.f52358y.A.set(false);
                return;
            } else if (this.f52358y.W.get()) {
                this.f52358y.W.set(false);
                this.f52358y.Y.postValue(new p20.a<>(Boolean.TRUE));
                return;
            }
        } else if ("memory".equals(this.f52341a)) {
            BaseFragment baseFragment = this.f52355v.get("memory");
            if (baseFragment instanceof MemoriesFragment) {
                MemoriesFragment memoriesFragment = (MemoriesFragment) baseFragment;
                if (memoriesFragment.Sd()) {
                    memoriesFragment.sd();
                    return;
                }
            }
        }
        VodMediaAPI.stopRecord(this.f52358y.f59306d);
        VodMediaAPI.stopDisplay(this.f52358y.f59306d);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.playback_memory_back /* 2131367025 */:
                onBackPressed();
                break;
            case R.id.playback_memory_edit_action /* 2131367027 */:
                sh();
                break;
            case R.id.playback_memory_filter_action /* 2131367028 */:
                if (!this.f52341a.equals("playback")) {
                    Kh(new c() { // from class: com.tplink.iot.view.ipcamera.play.l3
                        @Override // com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity.c
                        public final void a(MemoriesFragment memoriesFragment) {
                            memoriesFragment.Cd();
                        }
                    });
                    break;
                } else if (!this.f52359z.f59275i1.get()) {
                    PlayBackFilterSheetDialog playBackFilterSheetDialogPd = PlayBackFilterSheetDialog.pd(this.A, this.f52342b);
                    playBackFilterSheetDialogPd.show(getSupportFragmentManager(), PlayBackFilterSheetDialog.f54945k);
                    playBackFilterSheetDialogPd.qd(this);
                    break;
                }
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f52358y.O(configuration.orientation == 2);
        Th();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_playback_memory);
        Lh();
        this.f52342b = getIntent().getStringExtra("device_id_md5");
        yh(bundle);
        this.f52358y = (PlaybackMainViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f52342b)).get(PlaybackMainViewModel.class);
        this.f52359z = (PlayBackControlViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f52342b)).get(PlayBackControlViewModel.class);
        PlayBackClipViewModel playBackClipViewModel = (PlayBackClipViewModel) ViewModelProviders.of(this).get(PlayBackClipViewModel.class);
        this.H = playBackClipViewModel;
        playBackClipViewModel.A(this.f52342b);
        Rh();
        xh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        VodMediaAPI.releaseDownloadImage();
        Oh();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        String str = i11 == 0 ? "playback" : "memory";
        this.f52341a = str;
        if ("playback".equals(str)) {
            this.f52347g.setVisibility(8);
            this.f52346f.setVisibility(this.B ? 0 : 8);
            TextView textView = this.f52351p;
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this, R.color.common_iot_light_black));
                this.f52353r = false;
                this.f52351p.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, vh(), (Drawable) null);
            }
        } else {
            this.f52346f.setVisibility(0);
            this.f52347g.setVisibility(0);
            TextView textView2 = this.f52351p;
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(this, R.color.common_iot_main_blue));
                this.f52353r = true;
                this.f52351p.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, vh(), (Drawable) null);
            }
        }
        if ("memory".equals(this.f52341a)) {
            Kh(new c() { // from class: com.tplink.iot.view.ipcamera.play.n3
                @Override // com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity.c
                public final void a(MemoriesFragment memoriesFragment) {
                    memoriesFragment.le();
                }
            });
            Mh(new o3());
            VodMediaAPI.disableRelayTimer();
            Oh();
            return;
        }
        if ("playback".equals(this.f52341a)) {
            Kh(new c() { // from class: com.tplink.iot.view.ipcamera.play.p3
                @Override // com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity.c
                public final void a(MemoriesFragment memoriesFragment) {
                    memoriesFragment.sd();
                }
            });
            Mh(new q3());
            Lh();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Qh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Uh(new q3());
        Ph();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        Uh(new o3());
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void pd() {
        this.f52345e.setImageResource(2131231869);
        this.f52347g.setImageResource(R.mipmap.memory_edit);
        this.f52348i.setVisibility(8);
    }

    public void th() {
        setRequestedOrientation(1);
    }

    public void uh() {
        setRequestedOrientation(0);
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void v4(boolean z11) {
        ImageView imageView = this.f52346f;
        if (imageView != null) {
            imageView.setImageResource(z11 ? R.mipmap.nav_blue_filter : R.mipmap.memory_filter);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}
