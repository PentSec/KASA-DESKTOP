package com.tplink.iot.view.ipcamera.play;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.ActivitySelectDeviceBinding;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SelectDeviceActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SelectDeviceViewModel f52378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    RecyclerView f52379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DataBindingListAdapter f52380c;

    class a extends RecyclerView.ItemDecoration {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (recyclerView.getChildAdapterPosition(view) + 1 != recyclerView.getLayoutManager().getItemCount()) {
                rect.set(0, 0, 0, wb0.a.a(SelectDeviceActivity.this, 2.0f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(View view, int i11) {
        this.f52378a.t(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih(View view) {
        setResult(-1, this.f52378a.v());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(x40.f fVar) {
        int iK = this.f52378a.K((String) fVar.a());
        if (iK < 0 || iK >= this.f52378a.A().size()) {
            return;
        }
        this.f52380c.notifyItemChanged(iK);
    }

    private void kh() {
        for (Map.Entry<String, MutableLiveData<x40.f<String>>> entry : this.f52378a.f59375d.entrySet()) {
            LiveMediaAPI.previewCapture(entry.getKey(), entry.getValue());
        }
    }

    private void lh() {
        Iterator<Map.Entry<String, MutableLiveData<x40.f<String>>>> it = this.f52378a.f59375d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.c4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f52514a.jh((x40.f) obj);
                }
            });
        }
    }

    private void mh() {
        setTitle(getApplication().getString(R.string.add_camera));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        SelectDeviceViewModel selectDeviceViewModel = (SelectDeviceViewModel) ViewModelProviders.of(this).get(SelectDeviceViewModel.class);
        this.f52378a = selectDeviceViewModel;
        selectDeviceViewModel.w(getIntent());
        ActivitySelectDeviceBinding activitySelectDeviceBinding = (ActivitySelectDeviceBinding) DataBindingUtil.setContentView(this, R.layout.activity_select_device);
        activitySelectDeviceBinding.setLifecycleOwner(this);
        activitySelectDeviceBinding.d(this.f52378a);
        mh();
        this.f52379b = activitySelectDeviceBinding.f29633b;
        DataBindingListAdapter dataBindingListAdapter = new DataBindingListAdapter(R.layout.item_camera_select_device, new int[]{63, 23}, new int[]{63}, this.f52378a.A(), new gp.d() { // from class: com.tplink.iot.view.ipcamera.play.a4
            @Override // gp.d
            public final void c(View view, int i11) {
                this.f52494a.hh(view, i11);
            }
        });
        this.f52380c = dataBindingListAdapter;
        dataBindingListAdapter.B(this);
        this.f52379b.setAdapter(this.f52380c);
        this.f52379b.addItemDecoration(new a());
        activitySelectDeviceBinding.f29632a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.b4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52505a.ih(view);
            }
        });
        lh();
        kh();
    }
}
