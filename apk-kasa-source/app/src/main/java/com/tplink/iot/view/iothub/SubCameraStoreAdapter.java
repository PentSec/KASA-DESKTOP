package com.tplink.iot.view.iothub;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.SdCardRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubCameraStoreAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<jw.q> f51080a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f51081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SdCardRepository f51082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private StoreManageViewModel f51083d;

    public static class CameraStoreViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f51084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f51085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f51086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f51087d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ConstraintLayout f51088e;

        public CameraStoreViewHolder(@NonNull View view) {
            super(view);
            this.f51084a = (ImageView) view.findViewById(R.id.iv_device_color);
            this.f51085b = (ImageView) view.findViewById(R.id.iv_arrow_right);
            this.f51086c = (TextView) view.findViewById(R.id.tv_device_name);
            this.f51087d = (TextView) view.findViewById(R.id.tv_status);
            this.f51088e = (ConstraintLayout) view.findViewById(R.id.cl_parent);
        }

        public void n(boolean z11) {
            this.f51085b.setVisibility(z11 ? 0 : 8);
            this.f51088e.setAlpha(z11 ? 1.0f : 0.4f);
        }
    }

    class a implements Observer<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CameraStoreViewHolder f51089a;

        a(CameraStoreViewHolder cameraStoreViewHolder) {
            this.f51089a = cameraStoreViewHolder;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (str != null) {
                this.f51089a.f51087d.setText(SubCameraStoreAdapter.this.q(str));
            }
        }
    }

    public SubCameraStoreAdapter(List<String> list, StoreManageViewModel storeManageViewModel, Context context, @Nullable Float f11) {
        this.f51081b = context;
        this.f51083d = storeManageViewModel;
        t(list, f11);
    }

    private String o(String str) {
        return com.tplink.iot.Utils.iot.q.f(this.f51081b, TPIoTClientManager.W0(v70.c.c(str)));
    }

    private MutableLiveData<Boolean> p(String str) {
        return ((SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(v70.c.c(str), SdCardRepository.class)).f66175d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String q(String str) {
        return this.f51081b.getString(R.string.sth_used, str);
    }

    private MutableLiveData<String> r(String str) {
        return ((SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(v70.c.c(str), SdCardRepository.class)).f66174c;
    }

    private void s(String str) {
        PlaybackAndMemoriesActivity.Ih(this.f51081b, v70.c.c(str));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private void t(List<String> list, @Nullable Float f11) {
        for (String str : list) {
            this.f51080a.add(new jw.q(str, list.indexOf(str), o(str), p(str), r(str)));
        }
        if (f11 != null && f11.floatValue() > 0.0f) {
            this.f51080a.add(new jw.q("OLD_DATA_FAKE_DEVICE_ID", -1, this.f51081b.getString(R.string.quicksetup_ap_other), new MutableLiveData(Boolean.TRUE), new MutableLiveData(SdCardRepository.R(f11.floatValue()))));
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(jw.q qVar, View view) {
        s(qVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f51080a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        final jw.q qVar = this.f51080a.get(i11);
        boolean zEquals = "OLD_DATA_FAKE_DEVICE_ID".equals(qVar.b());
        SdCardRepository sdCardRepository = (SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(v70.c.c(qVar.b()), SdCardRepository.class);
        this.f51082c = sdCardRepository;
        sdCardRepository.G().L0();
        CameraStoreViewHolder cameraStoreViewHolder = (CameraStoreViewHolder) viewHolder;
        com.tplink.iot.Utils.iot.m.Y(this.f51081b, TPIoTClientManager.Y0(v70.c.c(qVar.b())).getCameraDevice(), cameraStoreViewHolder.f51084a);
        cameraStoreViewHolder.f51086c.setText(qVar.c());
        cameraStoreViewHolder.itemView.setEnabled(!zEquals);
        cameraStoreViewHolder.n(true);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iothub.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f51118a.u(qVar, view);
            }
        });
        qVar.e().observe((LifecycleOwner) this.f51081b, new a(cameraStoreViewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new CameraStoreViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_camera_playback_list, viewGroup, false));
    }
}
