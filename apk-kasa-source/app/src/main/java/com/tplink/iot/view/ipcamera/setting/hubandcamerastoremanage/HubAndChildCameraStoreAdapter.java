package com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.SdCardRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import java.util.ArrayList;
import java.util.List;
import jw.q;
import u7.h;

/* JADX INFO: loaded from: classes5.dex */
public class HubAndChildCameraStoreAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<q> f54394a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f54395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SdCardRepository f54396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private StoreManageViewModel f54397d;

    public static class CameraStoreViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f54398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f54399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f54400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f54401d;

        public CameraStoreViewHolder(@NonNull View view) {
            super(view);
            this.f54398a = (ImageView) view.findViewById(R.id.iv_device_color);
            this.f54399b = (TextView) view.findViewById(R.id.tv_device_name);
            this.f54400c = (TextView) view.findViewById(R.id.tv_record_status);
            this.f54401d = (TextView) view.findViewById(R.id.tv_current_used_space);
        }

        public void o(boolean z11) {
            if (!z11) {
                this.f54401d.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f54401d.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(this.f54401d.getContext(), h.more), (Drawable) null);
            }
        }
    }

    class a implements Observer<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CameraStoreViewHolder f54402a;

        a(CameraStoreViewHolder cameraStoreViewHolder) {
            this.f54402a = cameraStoreViewHolder;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool != null) {
                this.f54402a.f54400c.setVisibility(bool.booleanValue() ? 8 : 0);
            }
        }
    }

    class b implements Observer<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CameraStoreViewHolder f54404a;

        b(CameraStoreViewHolder cameraStoreViewHolder) {
            this.f54404a = cameraStoreViewHolder;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (str != null) {
                this.f54404a.f54401d.setText(HubAndChildCameraStoreAdapter.this.r(str));
            }
        }
    }

    public HubAndChildCameraStoreAdapter(List<String> list, StoreManageViewModel storeManageViewModel, Context context, @Nullable Float f11) {
        this.f54395b = context;
        this.f54397d = storeManageViewModel;
        u(list, f11);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private Drawable o(int i11) {
        return i11 != -1 ? i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? this.f54395b.getResources().getDrawable(R.drawable.circle_device_no1) : this.f54395b.getResources().getDrawable(R.drawable.circle_device_no4) : this.f54395b.getResources().getDrawable(R.drawable.circle_device_no3) : this.f54395b.getResources().getDrawable(R.drawable.circle_device_no2) : this.f54395b.getResources().getDrawable(R.drawable.circle_device_no1) : this.f54395b.getResources().getDrawable(R.drawable.circle_device_no_old_data);
    }

    private String p(String str) {
        return com.tplink.iot.Utils.iot.q.f(this.f54395b, TPIoTClientManager.W0(v70.c.c(str)));
    }

    private MutableLiveData<Boolean> q(String str) {
        return ((SdCardRepository) d.e(v70.c.c(str), SdCardRepository.class)).f66175d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String r(String str) {
        return this.f54395b.getString(R.string.sth_used, str);
    }

    private MutableLiveData<String> s(String str) {
        return ((SdCardRepository) d.e(v70.c.c(str), SdCardRepository.class)).f66174c;
    }

    private void t(String str) {
        Intent intent = new Intent(this.f54395b, (Class<?>) ChildCameraStoreManageActivity.class);
        intent.putExtra("device_id_md5", v70.c.c(str));
        this.f54395b.startActivity(intent);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private void u(List<String> list, @Nullable Float f11) {
        for (String str : list) {
            this.f54394a.add(new q(str, list.indexOf(str), p(str), q(str), s(str)));
        }
        if (f11 != null && f11.floatValue() > 0.0f) {
            this.f54394a.add(new q("OLD_DATA_FAKE_DEVICE_ID", -1, this.f54395b.getString(R.string.quicksetup_ap_other), new MutableLiveData(Boolean.TRUE), new MutableLiveData(SdCardRepository.R(f11.floatValue()))));
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(q qVar, View view) {
        t(qVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f54394a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        final q qVar = this.f54394a.get(i11);
        boolean zEquals = "OLD_DATA_FAKE_DEVICE_ID".equals(qVar.b());
        SdCardRepository sdCardRepository = (SdCardRepository) d.e(v70.c.c(qVar.b()), SdCardRepository.class);
        this.f54396c = sdCardRepository;
        sdCardRepository.G().L0();
        CameraStoreViewHolder cameraStoreViewHolder = (CameraStoreViewHolder) viewHolder;
        cameraStoreViewHolder.f54398a.setBackground(o(qVar.a()));
        cameraStoreViewHolder.f54399b.setText(qVar.c());
        cameraStoreViewHolder.o(!zEquals);
        cameraStoreViewHolder.itemView.setEnabled(!zEquals);
        qVar.d().observe((LifecycleOwner) this.f54395b, new a(cameraStoreViewHolder));
        qVar.e().observe((LifecycleOwner) this.f54395b, new b(cameraStoreViewHolder));
        if (zEquals) {
            viewHolder.itemView.setOnClickListener(null);
        } else {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: jw.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f80335a.v(qVar, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new CameraStoreViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_camera_store_list, viewGroup, false));
    }
}
