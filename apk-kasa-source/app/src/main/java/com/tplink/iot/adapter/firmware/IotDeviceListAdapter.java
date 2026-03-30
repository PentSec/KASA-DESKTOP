package com.tplink.iot.adapter.firmware;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.adapter.firmware.IotDeviceListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import lt.h0;
import lt.i0;

/* JADX INFO: loaded from: classes4.dex */
public class IotDeviceListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<i0> f24099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Comparator<i0> f24100c = new Comparator() { // from class: jp.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return IotDeviceListAdapter.n((i0) obj, (i0) obj2);
        }
    };

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f24101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24103c;

        public a(View view) {
            super(view);
            this.f24101a = (ImageView) view.findViewById(R.id.iot_avatar);
            this.f24102b = (TextView) view.findViewById(R.id.iot_name);
            this.f24103c = (TextView) view.findViewById(R.id.iot_location);
        }
    }

    public IotDeviceListAdapter(Context context, @Nullable List<i0> list) {
        this.f24098a = context;
        if (list != null) {
            h0.e(list);
        }
        this.f24099b = list;
        r(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int n(i0 i0Var, i0 i0Var2) {
        if (i0Var.e().isTapoPowerStrip() && i0Var2.e().isTapoPowerStrip()) {
            return TextUtils.equals(i0Var.e().getOriginalDeviceId(), i0Var2.e().getOriginalDeviceId()) ? ((IoTPowerStripDevice) i0Var.e().getLocalIoTDevice()).getPosition().intValue() - ((IoTPowerStripDevice) i0Var2.e().getLocalIoTDevice()).getPosition().intValue() : i0Var.e().getOriginalDeviceId().compareTo(i0Var2.e().getOriginalDeviceId());
        }
        return 0;
    }

    private void r(List<i0> list) {
        if (list == null || list.isEmpty() || !list.get(0).e().isTapoPowerStrip()) {
            return;
        }
        Collections.sort(list, this.f24100c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<i0> list = this.f24099b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i11) {
        i0 i0Var = this.f24099b.get(i11);
        BaseALIoTDevice baseALIoTDeviceE = i0Var.e();
        if (baseALIoTDeviceE != null) {
            aVar.f24102b.setText(q.h(this.f24098a, baseALIoTDeviceE.getDeviceType(), i0Var.f(), baseALIoTDeviceE.getDeviceModel()));
            q.t(this.f24098a, baseALIoTDeviceE, aVar.f24101a);
            aVar.f24101a.setActivated(true);
            aVar.f24103c.setText(q.e(this.f24098a, baseALIoTDeviceE));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_firmware_slide_detail_iot_device, viewGroup, false));
    }

    public void q(@Nullable List<i0> list) {
        if (list != null) {
            h0.e(list);
        }
        this.f24099b = list;
        r(list);
        notifyDataSetChanged();
    }
}
