package com.tplink.iot.view.ipcamera.play;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.tabs.TabLayout;
import com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment;
import com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackViewModel;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.iot.Utils.ScreenOrientationListenHelper;
import com.tplink.iot.view.ipcamera.memories.MemoriesFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocamera/play/KasaPlaybackAndMemoryActivity")
public class KasaPlaybackAndMemoryActivity extends AppCompatActivity implements ViewPager.OnPageChangeListener, View.OnClickListener, MemoriesFragment.c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f52222w = PlaybackAndMemoriesActivity.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f52225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f52226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f52227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f52228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f52229g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f52230i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f52231k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f52232o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EasyViewPager f52233p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private KasaPlaybackViewModel f52234q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ScreenOrientationListenHelper f52237v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52223a = "playback";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HashMap<String, Fragment> f52235r = new HashMap<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList<String> f52236s = new ArrayList<>();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52238a;

        static {
            int[] iArr = new int[ScreenOrientationListenHelper.Orientation.values().length];
            f52238a = iArr;
            try {
                iArr[ScreenOrientationListenHelper.Orientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52238a[ScreenOrientationListenHelper.Orientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52238a[ScreenOrientationListenHelper.Orientation.REVERSE_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {
        void a(MemoriesFragment memoriesFragment);
    }

    private class c extends FragmentPagerAdapter {
        c(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int i11) {
            return (Fragment) KasaPlaybackAndMemoryActivity.this.f52235r.get(i11 == 0 ? "playback" : "memory");
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int i11) {
            return (CharSequence) KasaPlaybackAndMemoryActivity.this.f52236s.get(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface d {
        void a(KasaPlaybackFragment kasaPlaybackFragment);
    }

    private void ih() {
        Fragment fragment = this.f52235r.get("memory");
        if (fragment instanceof MemoriesFragment) {
            ((MemoriesFragment) fragment).Ad();
        }
    }

    private void jh() {
        if (!(this.f52235r.get("playback") instanceof KasaPlaybackFragment)) {
            this.f52235r.put("playback", KasaPlaybackFragment.INSTANCE.a(this.f52225c, this.f52226d));
        }
        if (this.f52235r.get("memory") instanceof MemoriesFragment) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", this.f52224b);
        MemoriesFragment memoriesFragment = new MemoriesFragment();
        memoriesFragment.setArguments(bundle);
        memoriesFragment.De(this);
        this.f52235r.put("memory", memoriesFragment);
    }

    private void kh() {
        ScreenOrientationListenHelper screenOrientationListenHelper = new ScreenOrientationListenHelper(this);
        this.f52237v = screenOrientationListenHelper;
        screenOrientationListenHelper.f(new ScreenOrientationListenHelper.b() { // from class: com.tplink.iot.view.ipcamera.play.r0
            @Override // com.tplink.iot.Utils.ScreenOrientationListenHelper.b
            public final void a(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
                this.f52718a.nh(z11, orientation);
            }
        });
    }

    private void lh(Bundle bundle) {
        this.f52228f = findViewById(R.id.playback_memory_header);
        this.f52229g = (ImageView) findViewById(R.id.playback_memory_back);
        this.f52230i = findViewById(R.id.playback_memory_filter_action);
        this.f52231k = (ImageView) findViewById(R.id.playback_memory_edit_action);
        TextView textView = (TextView) findViewById(R.id.memories_edit_title);
        this.f52232o = textView;
        textView.setVisibility(8);
        this.f52230i.setVisibility(8);
        this.f52231k.setVisibility(8);
        this.f52229g.setOnClickListener(this);
        this.f52230i.setOnClickListener(this);
        this.f52231k.setOnClickListener(this);
        this.f52236s.add(getString(R.string.playback_title));
        this.f52236s.add(getString(R.string.memory_title));
        EasyViewPager easyViewPager = (EasyViewPager) findViewById(R.id.playback_memory_content);
        this.f52233p = easyViewPager;
        easyViewPager.setAdapter(new c(getSupportFragmentManager()));
        this.f52233p.addOnPageChangeListener(this);
        ((TabLayout) findViewById(R.id.playback_memory_tab)).setupWithViewPager(this.f52233p);
        if (bundle != null) {
            rh();
        }
        jh();
    }

    private boolean mh() {
        Fragment fragment = this.f52235r.get("memory");
        if (fragment instanceof MemoriesFragment) {
            return ((MemoriesFragment) fragment).Wd();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
        if (z11 && ScreenOrientationListenHelper.e(this) && orientation != null && "playback".equals(this.f52223a)) {
            int i11 = a.f52238a[orientation.ordinal()];
            if (i11 == 1) {
                vh(false);
                setRequestedOrientation(1);
            } else if (i11 == 2) {
                vh(true);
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
    public /* synthetic */ void oh(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool != null) {
            vh(bool.booleanValue());
        }
    }

    private void ph(b bVar) {
        Fragment fragment = this.f52235r.get("memory");
        if (fragment instanceof MemoriesFragment) {
            bVar.a((MemoriesFragment) fragment);
        }
    }

    private void qh(d dVar) {
        Fragment fragment = this.f52235r.get("playback");
        if (fragment instanceof KasaPlaybackFragment) {
            dVar.a((KasaPlaybackFragment) fragment);
        }
    }

    private void rh() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof KasaPlaybackFragment) {
                this.f52235r.put("playback", fragment);
            } else if (fragment instanceof MemoriesFragment) {
                this.f52235r.put("memory", fragment);
            }
        }
    }

    private void sh() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.f52237v;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.g();
        }
    }

    private void th() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.f52237v;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.h();
        }
    }

    private void uh() {
        this.f52234q.o().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52682a.oh((p20.a) obj);
            }
        });
    }

    private void vh(boolean z11) {
        if (!z11) {
            this.f52228f.setVisibility(0);
            this.f52233p.setScroll(true);
        } else {
            this.f52228f.setVisibility(8);
            this.f52233p.setScroll(false);
            this.f52223a = "playback";
        }
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void M(int i11) {
        if (i11 <= 1) {
            this.f52232o.setText(getString(R.string.memory_filter_select, "" + i11));
        } else {
            this.f52232o.setText(getString(R.string.memory_filter_selects, "" + i11));
        }
        this.f52229g.setImageResource(R.mipmap.close);
        this.f52232o.setVisibility(0);
        this.f52231k.setImageResource(mh() ? R.mipmap.memory_edit_selected : R.mipmap.memory_edit_unselected);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 != 100 || intent == null) {
            return;
        }
        this.f52234q.f12958c.setValue(Integer.valueOf(intent.getIntExtra("arg_result", 0)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.playback_memory_back /* 2131367025 */:
                onBackPressed();
                break;
            case R.id.playback_memory_edit_action /* 2131367027 */:
                ih();
                break;
            case R.id.playback_memory_filter_action /* 2131367028 */:
                if (!this.f52223a.equals("playback")) {
                    ph(new b() { // from class: com.tplink.iot.view.ipcamera.play.s0
                        @Override // com.tplink.iot.view.ipcamera.play.KasaPlaybackAndMemoryActivity.b
                        public final void a(MemoriesFragment memoriesFragment) {
                            memoriesFragment.Cd();
                        }
                    });
                } else {
                    SnapshotsFilterActivity.INSTANCE.a(this, this.f52234q.f12958c.getValue() != null ? this.f52234q.f12958c.getValue().intValue() : 0);
                }
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        vh(configuration.orientation != 1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_playback_memory);
        String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        this.f52224b = ac0.a.h(stringExtra);
        this.f52225c = t7.a.d(stringExtra);
        this.f52226d = getIntent().getStringExtra("EXTRA_KEY_TIME_STAMP");
        this.f52227e = getIntent().getStringExtra("EXTRA_TIME_ZONE_ID");
        lh(bundle);
        this.f52234q = (KasaPlaybackViewModel) ViewModelProviders.of(this).get(KasaPlaybackViewModel.class);
        uh();
        kh();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        String str = i11 == 0 ? "playback" : "memory";
        this.f52223a = str;
        if ("playback".equals(str)) {
            this.f52230i.setVisibility(8);
            this.f52231k.setVisibility(8);
        } else {
            this.f52230i.setVisibility(0);
            this.f52231k.setVisibility(0);
        }
        if ("memory".equals(this.f52223a)) {
            ph(new b() { // from class: com.tplink.iot.view.ipcamera.play.n0
                @Override // com.tplink.iot.view.ipcamera.play.KasaPlaybackAndMemoryActivity.b
                public final void a(MemoriesFragment memoriesFragment) {
                    memoriesFragment.le();
                }
            });
            qh(new d() { // from class: com.tplink.iot.view.ipcamera.play.o0
                @Override // com.tplink.iot.view.ipcamera.play.KasaPlaybackAndMemoryActivity.d
                public final void a(KasaPlaybackFragment kasaPlaybackFragment) {
                    kasaPlaybackFragment.Tg();
                }
            });
        } else if ("playback".equals(this.f52223a)) {
            ph(new b() { // from class: com.tplink.iot.view.ipcamera.play.p0
                @Override // com.tplink.iot.view.ipcamera.play.KasaPlaybackAndMemoryActivity.b
                public final void a(MemoriesFragment memoriesFragment) {
                    memoriesFragment.sd();
                }
            });
            qh(new d() { // from class: com.tplink.iot.view.ipcamera.play.q0
                @Override // com.tplink.iot.view.ipcamera.play.KasaPlaybackAndMemoryActivity.d
                public final void a(KasaPlaybackFragment kasaPlaybackFragment) {
                    kasaPlaybackFragment.ih();
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        th();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        sh();
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        if ("playback".equals(this.f52223a) && (this.f52235r.get("playback") instanceof TPFragment)) {
            ((TPFragment) this.f52235r.get("playback")).l6();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void v4(boolean z11) {
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void pd() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}
