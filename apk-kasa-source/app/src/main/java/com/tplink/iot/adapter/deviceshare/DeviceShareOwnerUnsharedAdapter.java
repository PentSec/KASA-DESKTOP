package com.tplink.iot.adapter.deviceshare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareOwnerUnsharedAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f23861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<BaseALIoTDevice> f23862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f23863c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23864a;

        a(int i11) {
            this.f23864a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceShareOwnerUnsharedAdapter.this.f23863c != null) {
                DeviceShareOwnerUnsharedAdapter.this.f23863c.c(view, this.f23864a);
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f23866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f23868c;

        b(View view) {
            super(view);
            this.f23866a = (TextView) view.findViewById(R.id.tv_name);
            this.f23867b = (TextView) view.findViewById(R.id.tv_location);
            this.f23868c = (ImageView) view.findViewById(R.id.img_icon);
        }
    }

    public DeviceShareOwnerUnsharedAdapter(Context context, List<BaseALIoTDevice> list) {
        this.f23861a = context;
        this.f23862b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseALIoTDevice> list = this.f23862b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(e eVar) {
        this.f23863c = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = (b) viewHolder;
        BaseALIoTDevice baseALIoTDevice = this.f23862b.get(i11);
        bVar.f23866a.setText(q.h(this.f23861a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        q.t(this.f23861a, baseALIoTDevice, bVar.f23868c);
        z.s(bVar.f23867b, q.e(this.f23861a, baseALIoTDevice));
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f23861a).inflate(R.layout.layout_device_share_owner_unshared_item, viewGroup, false));
    }
}
