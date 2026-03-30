package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.IoTIconAdapter;
import com.tplink.iot.databinding.ActivityQsPlugIconSelectIconBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraHubSetAvatarViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraHubSetAvatarFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/ipcamera/onboardingv2/CameraHubSetAvatarFragment;", "Lcom/tplink/iot/view/ipcamera/onboardingv2/OnBoardingFragment;", "Lcom/tplink/iot/databinding/ActivityQsPlugIconSelectIconBinding;", "Lcom/tplink/iot/viewmodel/ipcamera/onboardingv2/CameraHubSetAvatarViewModel;", "Lpf0/j;", "kd", "jd", "gd", "Zc", "Yc", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/tplink/iot/adapter/quicksetup/IoTIconAdapter;", "e", "Lcom/tplink/iot/adapter/quicksetup/IoTIconAdapter;", "mAdapter", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSetAvatarFragment extends OnBoardingFragment<ActivityQsPlugIconSelectIconBinding, CameraHubSetAvatarViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private IoTIconAdapter mAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f51925f = new LinkedHashMap();

    private final void Yc() {
        com.tplink.libbaseui.base.utils.f0.y(getActivity(), getString(R.string.firmware_checking));
        this.f52017d.D0();
    }

    private final void Zc() {
        this.f52017d.c3();
        if (this.f52017d.w1()) {
            Yc();
        } else {
            Pc();
        }
    }

    private final void gd() {
        IoTIconAdapter ioTIconAdapter = this.mAdapter;
        if (ioTIconAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            ioTIconAdapter = null;
        }
        String strP = ioTIconAdapter.p();
        CameraAvatarInfo cameraAvatarInfo = new CameraAvatarInfo();
        Boolean bool = Boolean.TRUE;
        cameraAvatarInfo.setAvatarDefault(bool);
        cameraAvatarInfo.setAvatarName(strP);
        cameraAvatarInfo.setAvatarNameModified(bool);
        this.f52017d.X2(cameraAvatarInfo);
        this.f52017d.f58959d.set(strP);
        this.f52016c.Od("CameraSaveSettingFragment.TAG", null);
        uo.g.w(this.f52017d.R0(), this.f52017d.P0(), this.f52017d.k1(), this.f52017d.f58958c.get());
    }

    private final void jd() {
        List<String> listO = ((CameraHubSetAvatarViewModel) this.f52015b).o();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listO, 10));
        int i11 = 0;
        for (Object obj : listO) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            arrayList.add(new qp.d((String) obj, i11 == 0));
            i11 = i12;
        }
        this.mAdapter = new IoTIconAdapter(arrayList, this.f52017d.W0(), this.f52017d.T0().value());
        RecyclerView recyclerView = ((ActivityQsPlugIconSelectIconBinding) this.f52014a).f28920b;
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        IoTIconAdapter ioTIconAdapter = this.mAdapter;
        if (ioTIconAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            ioTIconAdapter = null;
        }
        recyclerView.setAdapter(ioTIconAdapter);
    }

    private final void kd() {
        LiveData<p20.a<zy.n<LatestFirmwareInfo>>> liveDataG1 = this.f52017d.g1();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final CameraHubSetAvatarFragment$subscribeToViewModel$1 cameraHubSetAvatarFragment$subscribeToViewModel$1 = new CameraHubSetAvatarFragment$subscribeToViewModel$1(this);
        liveDataG1.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubSetAvatarFragment.pd(cameraHubSetAvatarFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void _$_clearFindViewByIdCache() {
        this.f51925f.clear();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: cd, reason: merged with bridge method [inline-methods] */
    public CameraHubSetAvatarViewModel Tc() {
        return (CameraHubSetAvatarViewModel) new ViewModelProvider(this).get(CameraHubSetAvatarViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.activity_qs_plug_icon_select_icon;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_skip) {
            Zc();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        jd();
        TPRefreshableButton2 tPRefreshableButton2 = ((ActivityQsPlugIconSelectIconBinding) this.f52014a).f28919a;
        tPRefreshableButton2.setText(getString(R.string.common_next));
        tPRefreshableButton2.setOnClickListener(this);
        ((ActivityQsPlugIconSelectIconBinding) this.f52014a).f28921c.setOnClickListener(this);
        TextView onViewCreated$lambda$1 = ((ActivityQsPlugIconSelectIconBinding) this.f52014a).f28924f;
        kotlin.jvm.internal.j.g(onViewCreated$lambda$1, "onViewCreated$lambda$1");
        onViewCreated$lambda$1.setVisibility(this.f52017d.f58962g.get() > 0 ? 0 : 8);
        onViewCreated$lambda$1.setOnClickListener(this);
        kd();
    }
}
