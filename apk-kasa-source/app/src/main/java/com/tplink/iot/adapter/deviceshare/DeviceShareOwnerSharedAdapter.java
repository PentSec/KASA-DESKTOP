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
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareOwnerSharedAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f23847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<BaseALIoTDevice> f23848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f23849c;

    class a implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23850a;

        a(int i11) {
            this.f23850a = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            DeviceShareOwnerSharedAdapter.this.p(view, this.f23850a);
            return true;
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23852a;

        b(int i11) {
            this.f23852a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceShareOwnerSharedAdapter.this.f23849c != null) {
                DeviceShareOwnerSharedAdapter.this.f23849c.c(view, this.f23852a);
            }
        }
    }

    class c implements c1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23854a;

        c(int i11) {
            this.f23854a = i11;
        }

        @Override // com.tplink.iot.Utils.c1.d
        public void a(View view, int i11) {
            if (DeviceShareOwnerSharedAdapter.this.f23849c != null) {
                DeviceShareOwnerSharedAdapter.this.f23849c.d(view, this.f23854a);
            }
        }
    }

    public interface d {
        void c(View view, int i11);

        void d(View view, int i11);
    }

    private class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f23856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f23858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f23859d;

        e(View view) {
            super(view);
            this.f23856a = (TextView) view.findViewById(R.id.tv_name);
            this.f23857b = (TextView) view.findViewById(R.id.tv_location);
            this.f23858c = (TextView) view.findViewById(R.id.tv_person);
            this.f23859d = (ImageView) view.findViewById(R.id.img_icon);
        }
    }

    public DeviceShareOwnerSharedAdapter(Activity activity, List<BaseALIoTDevice> list) {
        this.f23847a = activity;
        this.f23848b = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(View view, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f23847a.getString(R.string.share_device_share_device_stop).toUpperCase());
        c1 c1Var = new c1(this.f23847a, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f23847a.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new c(i11));
        c1Var.j(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseALIoTDevice> list = this.f23848b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void o(d dVar) {
        this.f23849c = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        e eVar = (e) viewHolder;
        BaseALIoTDevice baseALIoTDevice = this.f23848b.get(i11);
        eVar.f23856a.setText(q.h(this.f23847a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        q.t(this.f23847a, baseALIoTDevice, eVar.f23859d);
        z.s(eVar.f23857b, q.e(this.f23847a, baseALIoTDevice));
        String str = "";
        if (baseALIoTDevice.isHasThingOrCloudDevice()) {
            int size = (baseALIoTDevice.getDeviceManagerInfo() == null || baseALIoTDevice.getDeviceManagerInfo().getUserInfo() == null) ? 0 : baseALIoTDevice.getDeviceManagerInfo().getUserInfo().size() - 1;
            TextView textView = eVar.f23858c;
            if (size > 0) {
                str = size + "";
            }
            textView.setText(str);
        } else {
            eVar.f23858c.setText("");
        }
        eVar.itemView.setOnLongClickListener(new a(i11));
        eVar.itemView.setOnClickListener(new b(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new e(LayoutInflater.from(this.f23847a).inflate(R.layout.layout_device_share_owner_shared_item, viewGroup, false));
    }
}
