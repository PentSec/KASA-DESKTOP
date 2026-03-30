package com.tplink.iot.view.ipcamera.memories;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.adapter.playback.DownloadAdapter;
import com.tplink.iot.databinding.ActivityMemoryDownloadBinding;
import com.tplink.iot.view.ipcamera.memories.MemoriesDownloadActivity;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoryDownloadViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesDownloadActivity extends BaseActivity implements DownloadAdapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityMemoryDownloadBinding f51769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MemoryDownloadViewModel f51771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<qt.a> f51772d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DownloadAdapter f51774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPIoTClientManager f51775g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.disposables.b f51776i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, List<qt.a>> f51773e = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Comparator<qt.a> f51777k = new Comparator() { // from class: xv.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return MemoriesDownloadActivity.kh((qt.a) obj, (qt.a) obj2);
        }
    };

    private void hh() {
        if (this.f51773e.isEmpty()) {
            return;
        }
        this.f51772d = new ArrayList();
        Iterator<Map.Entry<String, List<qt.a>>> it = this.f51773e.entrySet().iterator();
        while (it.hasNext()) {
            List<qt.a> value = it.next().getValue();
            if (value.size() > 1) {
                Collections.sort(value, this.f51777k);
            }
            ph(this.f51772d, value);
        }
    }

    private String ih(String str) {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        return cameraDevice != null ? cameraDevice.getDeviceName() : "";
    }

    private void initData() {
        if (this.f51770b != null) {
            qh(this.f51771c.v());
        } else {
            oh(this.f51771c.v());
            hh();
        }
    }

    private void initView() {
        DownloadAdapter downloadAdapter = new DownloadAdapter(this, this);
        this.f51774f = downloadAdapter;
        this.f51769a.f28285a.setAdapter(downloadAdapter);
        this.f51774f.p(this.f51772d);
    }

    private boolean jh() {
        return wb0.b.i(this) && wb0.b.h(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int kh(qt.a aVar, qt.a aVar2) {
        return (aVar.m() == 2 && aVar2.m() == 2) ? Long.compare(aVar.n(), aVar2.n()) : Integer.compare(aVar.m(), aVar2.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(qt.a aVar) {
        DownloadAdapter downloadAdapter = this.f51774f;
        if (downloadAdapter != null) {
            downloadAdapter.q(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(p20.a aVar) {
        if (((qt.b) aVar.a()) != null) {
            initData();
            DownloadAdapter downloadAdapter = this.f51774f;
            if (downloadAdapter != null) {
                downloadAdapter.p(this.f51772d);
            }
        }
    }

    public static void nh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) MemoriesDownloadActivity.class);
        if (str != null) {
            intent.putExtra("device_id_md5", str);
        }
        activity.startActivity(intent);
    }

    private void oh(List<qt.a> list) {
        this.f51773e.clear();
        if (list != null) {
            for (qt.a aVar : list) {
                List<qt.a> arrayList = this.f51773e.get(aVar.d());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f51773e.put(aVar.d(), arrayList);
                }
                arrayList.add(aVar);
            }
        }
    }

    private void ph(List<qt.a> list, List<qt.a> list2) {
        if (list == null || list2 == null) {
            return;
        }
        String strD = list2.get(0).d();
        list.add(new qt.a(strD, ih(strD)));
        list.addAll(list2);
    }

    private void qh(List<qt.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.size() > 1) {
            Collections.sort(list, this.f51777k);
        }
        this.f51772d = list;
    }

    private void rh() {
        this.f51771c.f58942f.observe(this, new Observer() { // from class: xv.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f92910a.lh((qt.a) obj);
            }
        });
        this.f51771c.t().observe(this, new Observer() { // from class: xv.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f92911a.mh((p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.adapter.playback.DownloadAdapter.b
    public void Ld(qt.a aVar) {
        this.f51771c.p(aVar);
        DownloadAdapter downloadAdapter = this.f51774f;
        if (downloadAdapter != null) {
            downloadAdapter.o(aVar);
        }
    }

    @Override // com.tplink.iot.adapter.playback.DownloadAdapter.b
    public void Rc(qt.a aVar) {
        this.f51771c.z(aVar);
        if (this.f51774f != null) {
            aVar.x(2);
            this.f51774f.q(aVar);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f51769a = (ActivityMemoryDownloadBinding) DataBindingUtil.setContentView(this, R.layout.activity_memory_download);
        setNavigationIcon(2131235159);
        this.f51770b = getIntent().getStringExtra("device_id_md5");
        MemoryDownloadViewModel memoryDownloadViewModel = (MemoryDownloadViewModel) ViewModelProviders.of(this).get(MemoryDownloadViewModel.class);
        this.f51771c = memoryDownloadViewModel;
        memoryDownloadViewModel.A(this.f51770b);
        this.f51775g = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        initData();
        initView();
        rh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f51771c.y();
        io.reactivex.disposables.b bVar = this.f51776i;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        io.reactivex.disposables.b bVar = this.f51776i;
        if (bVar != null) {
            bVar.dispose();
        }
        TPIoTClientManager tPIoTClientManager = this.f51775g;
        if (tPIoTClientManager != null) {
            this.f51776i = tPIoTClientManager.B2(jh()).L0();
        }
    }

    @Override // com.tplink.iot.adapter.playback.DownloadAdapter.b
    public void F9(qt.a aVar) {
    }
}
