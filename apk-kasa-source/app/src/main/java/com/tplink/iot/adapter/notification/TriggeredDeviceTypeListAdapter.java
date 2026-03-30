package com.tplink.iot.adapter.notification;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TriggeredDeviceTypeListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f24464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<a> f24465c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f24468c;

        public a(int i11, int i12, String str) {
            this.f24466a = i11;
            this.f24467b = i12;
            this.f24468c = str;
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f24469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24470b;

        public b(@NonNull View view) {
            super(view);
            this.f24469a = (ImageView) view.findViewById(R.id.iv_device_type_icon);
            this.f24470b = (TextView) view.findViewById(R.id.tv_device_type_name);
        }
    }

    public interface c {
        void v8(int i11, String str);
    }

    public TriggeredDeviceTypeListAdapter(Context context) {
        this.f24463a = context;
    }

    private List<a> n(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.isCamera() && !arrayList.contains(3)) {
                    arrayList.add(3);
                } else if (!m.i()) {
                    if (baseALIoTDevice.isTapoProtocolPlug() && (baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isPlugP105OfJP() && !arrayList.contains(2)) {
                        arrayList.add(2);
                    } else if (baseALIoTDevice.isTapoSwitch() && !arrayList.contains(7)) {
                        arrayList.add(7);
                    } else if (baseALIoTDevice.isTapoProtocolHub() && !arrayList.contains(5)) {
                        arrayList.add(5);
                    } else if (baseALIoTDevice.isTapoSensor() && !arrayList.contains(6) && !EnumIoTCategory.SUBG_TRIGGER_BUTTON.value().equals(baseALIoTDevice.getCategory())) {
                        arrayList.add(6);
                    } else if (baseALIoTDevice.isTapoProtocolEnergy() && !arrayList.contains(8)) {
                        arrayList.add(8);
                    }
                }
            }
        }
        o(arrayList);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : arrayList) {
            arrayList2.add(new a(num.intValue(), p(num.intValue()), q(num.intValue())));
        }
        return arrayList2;
    }

    private void o(List<Integer> list) {
        list.remove((Object) 7);
    }

    private static int p(int i11) {
        boolean zI = m.i();
        if (i11 == 2) {
            return zI ? R.drawable.ic_kasa_plug : R.mipmap.feedback_plug;
        }
        if (i11 != 3) {
            return i11 != 5 ? i11 != 6 ? i11 != 7 ? i11 != 8 ? R.mipmap.feedback_plug : R.mipmap.iot_trv_48 : zI ? R.drawable.ic_kasa_switch : R.mipmap.iot_switch_48 : zI ? R.drawable.ic_kasa_sensor : R.mipmap.iot_sensor_48 : zI ? R.drawable.ic_kasa_hub : R.mipmap.iot_hub_48;
        }
        if (zI) {
            return 2131233347;
        }
        return R.mipmap.camera_c200_48;
    }

    private String q(int i11) {
        return i11 != 2 ? i11 != 3 ? i11 != 5 ? i11 != 6 ? i11 != 7 ? i11 != 8 ? this.f24463a.getString(R.string.iot_plugs) : this.f24463a.getString(R.string.iot_thermostats) : this.f24463a.getString(R.string.iot_switches) : this.f24463a.getString(R.string.iot_sensors) : this.f24463a.getString(R.string.iot_hubs) : this.f24463a.getString(R.string.iot_cameras) : this.f24463a.getString(R.string.iot_plugs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(a aVar, View view) {
        c cVar = this.f24464b;
        if (cVar != null) {
            cVar.v8(aVar.f24466a, aVar.f24468c);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<a> list = this.f24465c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = (b) viewHolder;
        final a aVar = this.f24465c.get(i11);
        bVar.f24469a.setImageResource(aVar.f24467b);
        bVar.f24470b.setText(aVar.f24468c);
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.notification.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f24472a.r(aVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24463a).inflate(R.layout.item_device_type_list, viewGroup, false));
    }

    public void s(List<BaseALIoTDevice> list) {
        List<a> listN = n(list);
        this.f24465c.clear();
        if (!listN.isEmpty()) {
            this.f24465c.addAll(listN);
        }
        notifyDataSetChanged();
    }

    public void t(c cVar) {
        this.f24464b = cVar;
    }
}
