package com.tplink.iot.view.ipcamera.setting.patrolmode;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.adapter.patrol.PanMarkPositionAdapter;
import com.tplink.iot.databinding.FragmentMarkPositionAddBinding;
import com.tplink.iot.view.ipcamera.play.VideoSurfaceViewLayoutPlayHelper;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import java.util.ArrayList;
import x40.f;

/* JADX INFO: loaded from: classes5.dex */
public class MarkPositionAddFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f54518c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected PatrolModeViewModel f54520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ViewPointSettingViewModel f54521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected CloudTerraceControlViewModel f54522g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected CloudTerracePresetViewModel f54523i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected FragmentMarkPositionAddBinding f54524k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private PanMarkPositionAdapter f54525o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.reactivex.disposables.a f54526p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54519d = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final SimpleStreamDisplayCallback f54527q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final CloudTerraceControlPanel.c f54528r = new c();

    class a implements Observer<f<Pair<Bitmap, String>>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(f<Pair<Bitmap, String>> fVar) {
            MarkPositionAddFragment.this.f54524k.f33446b.a();
            Pair<Bitmap, String> pairA = fVar.a();
            if (pairA == null || TextUtils.isEmpty((CharSequence) pairA.second)) {
                return;
            }
            MarkPositionAddFragment.this.Gd();
            MarkPositionAddFragment.this.f54521f.f61372y.postValue(Boolean.FALSE);
        }
    }

    class b extends SimpleStreamDisplayCallback {
        b() {
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void hideLoadingView() {
            MarkPositionAddFragment.this.f54521f.f61365p.set(true);
            MarkPositionAddFragment markPositionAddFragment = MarkPositionAddFragment.this;
            markPositionAddFragment.f54524k.f33450f.setOnLongPressListener(markPositionAddFragment.f54528r);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void playFatalException(Exception exc) {
            MarkPositionAddFragment.this.f54521f.f61365p.set(false);
            MarkPositionAddFragment.this.f54524k.f33450f.setOnLongPressListener(null);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void relayPreviewTimeLimit(int i11) {
            MarkPositionAddFragment.this.f54521f.f61365p.set(false);
            MarkPositionAddFragment.this.f54524k.f33450f.setOnLongPressListener(null);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback, com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
        public void showLoadingView() {
            MarkPositionAddFragment.this.f54521f.f61365p.set(false);
        }
    }

    class c implements CloudTerraceControlPanel.c {
        c() {
        }

        @Override // com.tplink.libbaseui.base.widget.CloudTerraceControlPanel.c
        public void Y0() {
            int clickedArea;
            if (MarkPositionAddFragment.this.f54522g.f0() || (clickedArea = MarkPositionAddFragment.this.f54524k.f33450f.getClickedArea()) == -1) {
                return;
            }
            MarkPositionAddFragment.this.f54522g.D0(clickedArea);
        }

        @Override // com.tplink.libbaseui.base.widget.CloudTerraceControlPanel.c
        public void Z1() {
            MarkPositionAddFragment.this.f54522g.I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(View view) {
        this.f54521f.f61373z.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(int i11) {
        this.f54522g.B0(i11);
    }

    public static MarkPositionAddFragment Dd(String str, int i11) {
        MarkPositionAddFragment markPositionAddFragment = new MarkPositionAddFragment();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        bundle.putInt(FirebaseAnalytics.Param.INDEX, i11);
        markPositionAddFragment.setArguments(bundle);
        return markPositionAddFragment;
    }

    private void Ed() {
        this.f54524k.f33452i.H0();
        LiveMediaAPI.addSteamDisplayCommonCallback(this.f54518c, this.f54527q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd() {
        this.f54524k.f33452i.K0();
        LiveMediaAPI.removeSteamDisplayCommonCallback(this.f54518c, this.f54527q);
    }

    private void kd() {
        this.f54525o = new PanMarkPositionAdapter(requireContext(), this.f54523i);
        this.f54526p = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(Boolean bool) {
        if (bool.booleanValue()) {
            this.f54524k.f33446b.b();
        } else {
            this.f54524k.f33446b.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(Boolean bool) {
        if (bool.booleanValue()) {
            f0.w(requireActivity());
        } else {
            f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(p20.a aVar) {
        String str;
        if (aVar == null || (str = (String) aVar.a()) == null) {
            return;
        }
        TSnackbar.y(requireActivity(), str, 0).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(ArrayList arrayList) {
        this.f54525o.r(arrayList);
    }

    protected void initView() {
        this.f54524k.f33451g.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        this.f54524k.f33451g.setAdapter(this.f54525o);
        this.f54524k.f33450f.setOnLongPressListener(null);
        this.f54524k.d(this);
        this.f54524k.f(this.f54521f);
        this.f54524k.f33447c.setNavigationOnClickListener(new View.OnClickListener() { // from class: kw.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81615a.Ad(view);
            }
        });
        qd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        this.f54521f.f61373z.postValue(Boolean.TRUE);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        final int clickedArea;
        int id2 = view.getId();
        if (id2 == R.id.patrol_mark_position) {
            this.f54524k.f33446b.b();
            LiveMediaAPI.snapshot(this.f54518c, this.f54521f.f61371x);
        } else if (id2 == R.id.patrol_panel && (clickedArea = this.f54524k.f33450f.getClickedArea()) != -1) {
            this.f54522g.S(false, new Runnable() { // from class: kw.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81613a.Cd(clickedArea);
                }
            });
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f54518c = getArguments().getString("device_id_md5", "");
            this.f54519d = getArguments().getInt(FirebaseAnalytics.Param.INDEX, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        rd();
        kd();
        this.f54524k = (FragmentMarkPositionAddBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_mark_position_add, viewGroup, false);
        initView();
        pd();
        return this.f54524k.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Gd();
        this.f54526p.dispose();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ed();
    }

    protected void pd() {
        this.f54523i.b0().observe(getViewLifecycleOwner(), new Observer() { // from class: kw.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81616a.sd((Boolean) obj);
            }
        });
        this.f54522g.A.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81617a.td((Boolean) obj);
            }
        });
        this.f54522g.B.observe(getViewLifecycleOwner(), new Observer() { // from class: kw.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81618a.ud((p20.a) obj);
            }
        });
        this.f54521f.f61371x.observe(getViewLifecycleOwner(), new a());
        this.f54523i.d0().observe(getViewLifecycleOwner(), new Observer() { // from class: kw.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81619a.yd((ArrayList) obj);
            }
        });
    }

    protected void qd() {
        this.f54524k.f33452i.setDeviceIdMD5(this.f54518c);
        this.f54524k.f33452i.setIsHQ(true);
        VideoSurfaceViewLayoutPlayHelper videoSurfaceViewLayoutPlayHelper = new VideoSurfaceViewLayoutPlayHelper(getChildFragmentManager());
        this.f54524k.e(videoSurfaceViewLayoutPlayHelper.d());
        this.f54526p.c(videoSurfaceViewLayoutPlayHelper.g());
    }

    protected void rd() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        String str = this.f54518c;
        if (str == null) {
            str = "";
        }
        this.f54520e = (PatrolModeViewModel) ViewModelProviders.of(fragmentActivityRequireActivity, new CameraViewModelFactory(this, str)).get(PatrolModeViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        String str2 = this.f54518c;
        this.f54521f = (ViewPointSettingViewModel) ViewModelProviders.of(fragmentActivityRequireActivity2, new CameraViewModelFactory(this, str2 != null ? str2 : "")).get(ViewPointSettingViewModel.class);
        this.f54522g = (CloudTerraceControlViewModel) ViewModelProviders.of(requireActivity()).get(CloudTerraceControlViewModel.class);
        this.f54523i = (CloudTerracePresetViewModel) ViewModelProviders.of(requireActivity()).get(CloudTerracePresetViewModel.class);
        this.f54522g.E0(this.f54518c);
        this.f54522g.F0(this);
        this.f54523i.S0(this.f54518c);
        this.f54523i.V0(this);
        this.f54523i.U(this.f54522g);
    }
}
