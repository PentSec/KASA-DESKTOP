package com.tplink.iot.adapter.deviceshare;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareUserDeviceAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f23900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<BaseALIoTDevice> f23901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f23902c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f23903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23904b;

        a(BaseALIoTDevice baseALIoTDevice, int i11) {
            this.f23903a = baseALIoTDevice;
            this.f23904b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceShareUserDeviceAdapter.this.f23902c == null || !this.f23903a.isOnline()) {
                return;
            }
            DeviceShareUserDeviceAdapter.this.f23902c.c(view, this.f23904b);
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23906a;

        b(int i11) {
            this.f23906a = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            DeviceShareUserDeviceAdapter.this.p(view, this.f23906a);
            return true;
        }
    }

    class c implements c1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23908a;

        c(int i11) {
            this.f23908a = i11;
        }

        @Override // com.tplink.iot.Utils.c1.d
        public void a(View view, int i11) {
            if (DeviceShareUserDeviceAdapter.this.f23902c != null) {
                DeviceShareUserDeviceAdapter.this.f23902c.d(view, this.f23908a);
            }
        }
    }

    public interface d {
        void c(View view, int i11);

        void d(View view, int i11);
    }

    private class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f23910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f23912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f23913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f23914e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ImageView f23915f;

        e(View view) {
            super(view);
            this.f23910a = (TextView) view.findViewById(R.id.tv_name);
            this.f23911b = (TextView) view.findViewById(R.id.tv_location);
            this.f23912c = (ImageView) view.findViewById(R.id.img_icon);
            this.f23913d = (TextView) view.findViewById(R.id.tv_name_offline);
            this.f23914e = (TextView) view.findViewById(R.id.tv_location_offline);
            this.f23915f = (ImageView) view.findViewById(R.id.img_icon_offline);
        }
    }

    public DeviceShareUserDeviceAdapter(Activity activity, List<BaseALIoTDevice> list) {
        this.f23900a = activity;
        this.f23901b = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(View view, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f23900a.getString(R.string.common_remove).toUpperCase());
        c1 c1Var = new c1(this.f23900a, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f23900a.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new c(i11));
        c1Var.j(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseALIoTDevice> list = this.f23901b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return (this.f23901b.get(i11).isOnline() || this.f23901b.get(i11).isLoading()) ? 0 : 1;
    }

    public void o(d dVar) {
        this.f23902c = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        e eVar = (e) viewHolder;
        BaseALIoTDevice baseALIoTDevice = this.f23901b.get(i11);
        String nickname = "";
        if (getItemViewType(i11) == 0) {
            q.t(this.f23900a, baseALIoTDevice, eVar.f23912c);
            eVar.f23910a.setText(q.h(this.f23900a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
            if (baseALIoTDevice.getDeviceManagerInfo() != null && baseALIoTDevice.getDeviceManagerInfo().getOwnerInfo() != null && baseALIoTDevice.getDeviceManagerInfo().getOwnerInfo().getNickname() != null) {
                nickname = baseALIoTDevice.getDeviceManagerInfo().getOwnerInfo().getNickname();
            }
            eVar.f23911b.setText(this.f23900a.getString(R.string.share_device_share_from) + SSLClient.WHITE_SPACE + nickname);
            eVar.itemView.setOnClickListener(new a(baseALIoTDevice, i11));
        } else {
            q.t(this.f23900a, baseALIoTDevice, eVar.f23915f);
            eVar.f23913d.setText(q.h(this.f23900a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
            if (baseALIoTDevice.getDeviceManagerInfo() != null && baseALIoTDevice.getDeviceManagerInfo().getOwnerInfo() != null && baseALIoTDevice.getDeviceManagerInfo().getOwnerInfo().getNickname() != null) {
                nickname = baseALIoTDevice.getDeviceManagerInfo().getOwnerInfo().getNickname();
            }
            eVar.f23914e.setText(this.f23900a.getString(R.string.share_device_share_from) + SSLClient.WHITE_SPACE + nickname);
            eVar.f23915f.setAlpha(0.6f);
            eVar.f23913d.setAlpha(0.6f);
            eVar.f23914e.setAlpha(0.6f);
        }
        eVar.itemView.setOnLongClickListener(new b(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new e(i11 == 0 ? LayoutInflater.from(this.f23900a).inflate(R.layout.layout_device_share_user_device_item, viewGroup, false) : LayoutInflater.from(this.f23900a).inflate(R.layout.layout_device_share_user_device_item_offline, viewGroup, false));
    }
}
