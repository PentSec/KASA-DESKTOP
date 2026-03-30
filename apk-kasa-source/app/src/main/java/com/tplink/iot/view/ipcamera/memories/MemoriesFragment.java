package com.tplink.iot.view.ipcamera.memories;

import android.content.ContentValues;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.adapter.home.HomeMainSpaceItemDecoration;
import com.tplink.iot.databinding.FragmentPhotosBinding;
import com.tplink.iot.view.ipcamera.memories.MemoriesAdapter;
import com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment;
import com.tplink.iot.view.ipcamera.memories.filter.MemoriesFilterActivity;
import com.tplink.iot.view.ipcamera.memories.filter.MemoriesFilterBean;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoryDownloadViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackClipViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpmediaother.memory.MemoryBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import g80.i;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;
import vv.f;
import y70.r;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesFragment extends BaseFragment implements MemoriesAdapter.b, MemoriesAdapter.d, MemoriesAdapter.c, f, EasyPermissions.PermissionCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentPhotosBinding f51778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MemoriesAdapter f51779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MemoriesViewModel f51780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MemoryDownloadViewModel f51781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PlayBackClipViewModel f51782g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Animation f51784k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Animation f51785o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f51787q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private o1.a f51788r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.reactivex.disposables.b f51789s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TPIoTClientManager f51790v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private io.reactivex.disposables.b f51791w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f51792x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MemoriesFilterBean f51783i = new MemoriesFilterBean();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f51786p = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<MemoryBean> f51793y = new ArrayList();

    class a implements g<o1.a> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(o1.a aVar) throws Exception {
            if (aVar == null) {
                return;
            }
            if (MemoriesFragment.this.f51788r == null || (MemoriesFragment.this.f51788r.i() == 0 && aVar.i() == 0)) {
                MemoriesFragment.this.f51788r = aVar;
                return;
            }
            if (MemoriesFragment.this.f51788r.i() == 1 && aVar.i() == 0) {
                if (MemoriesFragment.this.f51790v != null) {
                    MemoriesFragment.this.f51790v.N2();
                }
            } else {
                if (MemoriesFragment.this.f51791w != null) {
                    MemoriesFragment.this.f51791w.dispose();
                }
                if (MemoriesFragment.this.f51790v != null) {
                    MemoriesFragment memoriesFragment = MemoriesFragment.this;
                    memoriesFragment.f51791w = memoriesFragment.f51790v.B2(MemoriesFragment.this.ce()).L0();
                }
            }
        }
    }

    class b implements MemoryDeleteDialogFragment.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MemoryDeleteDialogFragment f51795a;

        b(MemoryDeleteDialogFragment memoryDeleteDialogFragment) {
            this.f51795a = memoryDeleteDialogFragment;
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void a() {
            this.f51795a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.memories.MemoryDeleteDialogFragment.a
        public void b() {
            this.f51795a.dismiss();
            MemoriesFragment.this.f51779d.r();
            MemoriesFragment.this.pe();
            MemoriesFragment.this.f51780e.f58921d.set(false);
            MemoriesFragment.this.f51780e.f58924g.set(false);
            MemoriesFragment.this.f51780e.f58922e.set(false);
            MemoriesFragment.this.f51780e.f58923f.set(false);
            MemoriesFragment.this.sd();
        }
    }

    public interface c {
        void M(int i11);

        void pd();

        void v4(boolean z11);
    }

    private int Dd(MemoryBean memoryBean) {
        return this.f51779d.v().indexOf(memoryBean);
    }

    private void Ed() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f51784k = translateAnimation;
        translateAnimation.setDuration(300L);
        this.f51784k.setFillAfter(true);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        this.f51785o = translateAnimation2;
        translateAnimation2.setFillAfter(false);
        this.f51785o.setDuration(300L);
    }

    private void Gd() {
        MemoriesAdapter memoriesAdapter = new MemoriesAdapter(getActivity());
        this.f51779d = memoriesAdapter;
        memoriesAdapter.H(this);
        this.f51779d.K(this);
        this.f51779d.J(this);
        this.f51779d.L(!TextUtils.isEmpty(this.f51787q));
        Ed();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.setOrientation(1);
        this.f51778c.f33723d.setLayoutManager(gridLayoutManager);
        this.f51778c.f33723d.addItemDecoration(new HomeMainSpaceItemDecoration(getActivity(), 4));
        this.f51778c.f33723d.setAdapter(this.f51779d);
    }

    private void Ke() {
        this.f51780e.y().observe(getViewLifecycleOwner(), new Observer() { // from class: xv.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f92912a.de((List) obj);
            }
        });
        i.d(this.f51780e.f58934x, this, new h80.b() { // from class: xv.g
            @Override // h80.b
            public final void a(Object obj) {
                this.f92913a.fe((String) obj);
            }
        });
        if (this.f51787q == null) {
            this.f51781f.t().observe(getViewLifecycleOwner(), new Observer() { // from class: xv.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f92914a.je((p20.a) obj);
                }
            });
        }
    }

    private void Ld() {
        this.f51790v = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    private void Od() {
        io.reactivex.disposables.b bVar = this.f51789s;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f51789s = o1.d.a(AppContext.f64084c).R0(jf0.a.c()).N(o1.b.b(NetworkInfo.State.CONNECTED)).N(o1.b.c(0, 1)).o0(bf0.a.a()).M0(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ce() {
        return wb0.b.i(requireContext()) && wb0.b.h(requireContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void de(List list) {
        this.f51780e.f58932v.set(false);
        if (list != null) {
            this.f51779d.I(list);
            this.f51793y = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fe(String str) {
        TSnackbar.A(TSnackbar.t(this), str, -1).O();
    }

    private void initView() {
        this.f51780e.f58932v.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void je(p20.a aVar) {
        if (((qt.b) aVar.a()) != null) {
            Le();
        }
    }

    private void me() {
        uo.f.A();
    }

    private void ne() {
        int iB = this.f51779d.B();
        c cVar = this.f51792x;
        if (cVar != null) {
            cVar.M(iB);
        }
        if (iB == 0) {
            this.f51780e.f58921d.set(false);
            this.f51780e.f58922e.set(false);
            this.f51780e.f58923f.set(false);
            this.f51780e.f58924g.set(false);
            this.f51778c.f33727i.f30897a.setAlpha(0.6f);
            return;
        }
        this.f51780e.f58921d.set(true);
        this.f51780e.f58922e.set(true);
        this.f51780e.f58923f.set(true);
        this.f51780e.f58924g.set(true);
        this.f51778c.f33727i.f30897a.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe() {
        if (this.f51783i == null) {
            this.f51783i = new MemoriesFilterBean();
        }
        if (this.f51783i.isSelectAll()) {
            this.f51780e.F();
            return;
        }
        r.d dVar = new r.d();
        if (this.f51783i.getOnlyDeviceName().size() > 0) {
            dVar.c(this.f51783i.getOnlyDeviceName());
        }
        if (this.f51783i.isOnlyLike()) {
            dVar.f(Boolean.TRUE);
        }
        if (this.f51783i.isOnlyUnLick()) {
            dVar.i(Boolean.TRUE);
        }
        if (this.f51783i.isHasVideo()) {
            dVar.j(Boolean.TRUE);
        }
        if (this.f51783i.isHasPicture()) {
            dVar.g(Boolean.TRUE);
        }
        if (this.f51783i.isHasCloudVideo()) {
            dVar.e(Boolean.TRUE);
        }
        if (this.f51783i.isHasSummaryVideo()) {
            dVar.h(Boolean.TRUE);
        }
        if (this.f51783i.getDesignatedDeviceidMD5() != null) {
            dVar.d(this.f51783i.getDesignatedDeviceidMD5());
        }
        this.f51780e.G(dVar);
    }

    private void re() {
        this.f51781f.y();
    }

    private boolean td() {
        return EasyPermissions.a(requireContext(), bp.b.a());
    }

    private void ud() {
        this.f51781f.r();
    }

    private void ve(int i11, String str) {
        EasyPermissions.h(this, str, i11, bp.b.a());
    }

    private void xe() {
        if (!this.f51780e.f58920c.get()) {
            this.f51780e.f58920c.set(!r0.get());
        }
        this.f51780e.f58925i.set(this.f51779d.z());
        ne();
    }

    private void yd() {
        this.f51781f.s();
        PlayBackClipViewModel playBackClipViewModel = this.f51782g;
        if (playBackClipViewModel != null) {
            playBackClipViewModel.p();
        }
    }

    public void Ad() {
        MemoriesAdapter memoriesAdapter = this.f51779d;
        if (memoriesAdapter == null || memoriesAdapter.getItemCount() <= 0) {
            return;
        }
        if (!this.f51779d.A()) {
            this.f51779d.G(true);
        } else if (this.f51779d.y()) {
            this.f51779d.q();
        } else {
            this.f51779d.F();
        }
        xe();
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesAdapter.c
    public void C4(List<MemoryBean> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f51780e.v(list);
    }

    public void Cd() {
        Fe();
        sd();
    }

    public void De(c cVar) {
        this.f51792x = cVar;
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesAdapter.b
    public void Fc(int i11, MemoryBean memoryBean) {
        this.f51780e.f58921d.set(this.f51779d.x());
        this.f51780e.f58922e.set(this.f51779d.x());
        this.f51780e.f58923f.set(this.f51779d.x());
        this.f51780e.f58924g.set(this.f51779d.x());
        this.f51780e.f58925i.set(this.f51779d.z());
        ne();
    }

    public void Fe() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) MemoriesFilterActivity.class);
            intent.putExtra("memories_filter_bean", this.f51783i);
            startActivityForResult(intent, PointerIconCompat.TYPE_ALL_SCROLL);
        }
    }

    public void Le() {
        pe();
        yd();
    }

    public boolean Sd() {
        MemoriesAdapter memoriesAdapter = this.f51779d;
        return memoriesAdapter != null && memoriesAdapter.A();
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesAdapter.b
    public void T1(View view, int i11, MemoryBean memoryBean) {
        this.f51786p = i11;
        r.w().U(this.f51779d.v());
        Intent intent = new Intent(getActivity(), (Class<?>) MemoriesDisplayActivity.class);
        intent.putExtra("MemoryBeanListPosition", Dd(memoryBean));
        startActivityForResult(intent, PointerIconCompat.TYPE_COPY);
    }

    public boolean Wd() {
        MemoriesAdapter memoriesAdapter = this.f51779d;
        return memoriesAdapter != null && memoriesAdapter.A() && this.f51779d.y();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (4 == i11) {
            this.f51779d.s();
            sd();
        }
    }

    public void le() {
        if (getContext() == null || this.f51780e == null) {
            return;
        }
        pe();
        re();
        ud();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1011 && i12 == 1012) {
            pe();
            return;
        }
        if (i11 != 1013 || i12 != 1014) {
            if (5 == i11 && td()) {
                this.f51779d.s();
                sd();
                return;
            }
            return;
        }
        MemoriesFilterBean memoriesFilterBean = (MemoriesFilterBean) intent.getSerializableExtra("memories_filter_bean");
        if (memoriesFilterBean != null) {
            this.f51783i = memoriesFilterBean.m89clone();
        }
        MemoriesFilterBean memoriesFilterBean2 = this.f51783i;
        if (memoriesFilterBean2 == null || !(memoriesFilterBean2.isHasCloudVideo() || this.f51783i.isHasSummaryVideo() || this.f51783i.isHasPicture() || this.f51783i.isHasVideo() || this.f51783i.isOnlyLike() || this.f51783i.isOnlyUnLick() || (this.f51783i.getOnlyDeviceName() != null && this.f51783i.getOnlyDeviceName().size() > 0))) {
            c cVar = this.f51792x;
            if (cVar != null) {
                cVar.v4(false);
                return;
            }
            return;
        }
        c cVar2 = this.f51792x;
        if (cVar2 != null) {
            cVar2.v4(true);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (!this.f51780e.f58920c.get()) {
            return super.onBackPressed();
        }
        sd();
        return false;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_delete_item /* 2131369155 */:
                MemoryDeleteDialogFragment memoryDeleteDialogFragmentJc = MemoryDeleteDialogFragment.Jc();
                memoryDeleteDialogFragmentJc.Lc(new b(memoryDeleteDialogFragmentJc));
                memoryDeleteDialogFragmentJc.show(getChildFragmentManager(), "MemoryDeleteDialogFragment");
                break;
            case R.id.tv_download_item /* 2131369218 */:
                if (!td()) {
                    ve(4, getString(R.string.permission_storage_requested));
                } else {
                    this.f51779d.s();
                    sd();
                }
                break;
            case R.id.tv_favorite_item /* 2131369302 */:
                this.f51780e.f58925i.set(!r3.get());
                this.f51779d.E(this.f51780e.f58925i.get());
                sd();
                break;
            case R.id.tv_share_item /* 2131369953 */:
                me();
                this.f51779d.M();
                sd();
                break;
            case R.id.view_download_operation /* 2131370488 */:
                MemoriesDownloadActivity.nh(getActivity(), this.f51787q);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f51778c = (FragmentPhotosBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_photos, viewGroup, false);
        this.f51780e = (MemoriesViewModel) ViewModelProviders.of(this).get(MemoriesViewModel.class);
        MemoryDownloadViewModel memoryDownloadViewModel = (MemoryDownloadViewModel) ViewModelProviders.of(this).get(MemoryDownloadViewModel.class);
        this.f51781f = memoryDownloadViewModel;
        memoryDownloadViewModel.A(this.f51787q);
        if (this.f51787q != null) {
            PlayBackClipViewModel playBackClipViewModel = (PlayBackClipViewModel) ViewModelProviders.of(requireActivity()).get(PlayBackClipViewModel.class);
            this.f51782g = playBackClipViewModel;
            playBackClipViewModel.A(this.f51787q);
        }
        this.f51780e.f58920c.set(false);
        this.f51778c.f(this);
        this.f51778c.e(this.f51780e);
        this.f51778c.d(this.f51781f);
        Gd();
        initView();
        Ke();
        Ld();
        if (this.f51787q == null) {
            Od();
        }
        return this.f51778c.getRoot();
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesAdapter.d
    public void onDataChanged() {
        if (this.f51779d.getItemCount() <= 0) {
            this.f51780e.f58926k.set(true);
        } else {
            this.f51780e.f58926k.set(false);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        re();
        io.reactivex.disposables.b bVar = this.f51789s;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f51791w;
        if (bVar2 != null) {
            bVar2.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        EasyPermissions.d(i11, strArr, iArr, this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        pe();
        ud();
        io.reactivex.disposables.b bVar = this.f51791w;
        if (bVar != null) {
            bVar.dispose();
        }
        TPIoTClientManager tPIoTClientManager = this.f51790v;
        if (tPIoTClientManager != null) {
            this.f51791w = tPIoTClientManager.B2(ce()).L0();
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
        new AppSettingsDialog.b(this).d(R.string.permission_setting_ask_again).c(R.string.common_ok).b(R.string.common_cancel).e(4 == i11 ? 5 : -1).a().d();
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesAdapter.c
    public void r8(List<MemoryBean> list) {
        String videoPath;
        boolean z11;
        Uri uriInsert;
        Uri uriInsert2;
        if (list.isEmpty()) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (MemoryBean memoryBean : list) {
            if (memoryBean.getVideoPath() == null) {
                videoPath = memoryBean.getThumbnailPath();
                z11 = true;
            } else {
                videoPath = memoryBean.getVideoPath();
                z11 = false;
            }
            File file = new File(videoPath);
            if (file.exists()) {
                if (z11) {
                    if ("file".equals(Uri.fromFile(file).getScheme())) {
                        try {
                            uriInsert = FileProvider.getUriForFile(requireContext(), a80.d.t().concat(".provider"), file);
                        } catch (IllegalArgumentException e11) {
                            e11.printStackTrace();
                            return;
                        }
                    } else {
                        uriInsert = requireContext().getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues());
                    }
                    arrayList.add(uriInsert);
                } else {
                    if ("file".equals(Uri.fromFile(file).getScheme())) {
                        try {
                            uriInsert2 = FileProvider.getUriForFile(requireContext(), a80.d.t().concat(".provider"), file);
                        } catch (IllegalArgumentException e12) {
                            e12.printStackTrace();
                            return;
                        }
                    } else {
                        uriInsert2 = requireContext().getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new ContentValues());
                    }
                    arrayList.add(uriInsert2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setType("*/*");
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        startActivity(intent);
    }

    public void sd() {
        ObservableBoolean observableBoolean;
        MemoriesAdapter memoriesAdapter = this.f51779d;
        if (memoriesAdapter != null) {
            memoriesAdapter.G(false);
        }
        MemoriesViewModel memoriesViewModel = this.f51780e;
        if (memoriesViewModel != null && (observableBoolean = memoriesViewModel.f58920c) != null) {
            observableBoolean.set(false);
        }
        c cVar = this.f51792x;
        if (cVar != null) {
            cVar.pd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(@Nullable Bundle bundle) {
        super.setArguments(bundle);
        if (bundle != null) {
            String string = bundle.getString("device_id_md5");
            this.f51787q = string;
            this.f51783i.setDesignatedDeviceidMD5(string);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesAdapter.b
    public void v5(View view, int i11, MemoryBean memoryBean) {
        if (!this.f51780e.f58920c.get()) {
            this.f51780e.f58920c.set(!r1.get());
        }
        this.f51780e.f58921d.set(true);
        this.f51780e.f58922e.set(true);
        this.f51780e.f58923f.set(true);
        this.f51780e.f58924g.set(true);
        this.f51780e.f58925i.set(this.f51779d.z());
        ne();
    }
}
