package com.tplink.iot.adapter.feedback;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.i;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kt.d;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceTypeListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f24059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f24060c;

    class DeviceTypeListViewHolder extends RecyclerView.ViewHolder {

        @BindView
        ImageView mDeviceTypeIv;

        @BindView
        TextView mDeviceTypeNameTv;

        public DeviceTypeListViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class DeviceTypeListViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceTypeListViewHolder f24062b;

        @UiThread
        public DeviceTypeListViewHolder_ViewBinding(DeviceTypeListViewHolder deviceTypeListViewHolder, View view) {
            this.f24062b = deviceTypeListViewHolder;
            deviceTypeListViewHolder.mDeviceTypeIv = (ImageView) b.c.d(view, R.id.iv_device_type_icon, "field 'mDeviceTypeIv'", ImageView.class);
            deviceTypeListViewHolder.mDeviceTypeNameTv = (TextView) b.c.d(view, R.id.tv_device_type_name, "field 'mDeviceTypeNameTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            DeviceTypeListViewHolder deviceTypeListViewHolder = this.f24062b;
            if (deviceTypeListViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f24062b = null;
            deviceTypeListViewHolder.mDeviceTypeIv = null;
            deviceTypeListViewHolder.mDeviceTypeNameTv = null;
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f24063a;

        a(b bVar) {
            this.f24063a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceTypeListAdapter.this.f24060c != null) {
                c cVar = DeviceTypeListAdapter.this.f24060c;
                b bVar = this.f24063a;
                cVar.Cb(bVar.f24067c, bVar.f24066b, bVar.f24068d);
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f24066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f24067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        EnumFeedbackCategory[] f24068d;

        public b(int i11, String str, String str2, EnumFeedbackCategory... enumFeedbackCategoryArr) {
            this.f24065a = i11;
            this.f24066b = str;
            this.f24067c = str2;
            this.f24068d = enumFeedbackCategoryArr;
        }
    }

    public interface c {
        void Cb(String str, String str2, EnumFeedbackCategory... enumFeedbackCategoryArr);
    }

    public DeviceTypeListAdapter(Context context) {
        this.f24058a = context;
    }

    private void n() {
        Resources resources = this.f24058a.getResources();
        String strA = d.a();
        String strA2 = i.a();
        this.f24059b.add(new b(R.mipmap.camera_c200_48, resources.getString(R.string.iot_cameras), strA2 + resources.getString(R.string.camera_param) + strA, EnumFeedbackCategory.CAMERA, EnumFeedbackCategory.KASA_CAMERA));
        this.f24059b.add(new b(R.drawable.camera_cute_d230_48, resources.getString(R.string.iot_doorbells), strA2 + resources.getString(R.string.camera_param) + strA, EnumFeedbackCategory.DOORBELL));
        this.f24059b.add(new b(R.mipmap.feedback_plug, resources.getString(R.string.iot_plugs), strA2 + resources.getString(R.string.plug_param) + strA, EnumFeedbackCategory.PLUG, EnumFeedbackCategory.KASA_PLUG));
        this.f24059b.add(new b(R.mipmap.iot_bulb_48, resources.getString(R.string.iot_bulbs), strA2 + resources.getString(R.string.bulb_param) + strA, EnumFeedbackCategory.BULB, EnumFeedbackCategory.KASA_BULB));
        this.f24059b.add(new b(R.mipmap.iot_light_strip_48, resources.getString(R.string.iot_light_strips), strA2 + resources.getString(R.string.bulb_param) + strA, EnumFeedbackCategory.LIGHT_STRIP, EnumFeedbackCategory.KASA_LIGHT_STRIP));
        if (q(EnumDeviceType.TAPO_HUB) || q(EnumDeviceType.TAPO_REMODEL_KASA_HUB) || q(EnumDeviceType.KASA_HUB)) {
            this.f24059b.add(new b(R.mipmap.iot_hub_48, resources.getString(R.string.iot_hubs), strA2 + resources.getString(R.string.hub_param) + strA, EnumFeedbackCategory.HUB, EnumFeedbackCategory.KASA_HUB));
        }
        if (q(EnumDeviceType.TAPO_SENSOR)) {
            this.f24059b.add(new b(R.mipmap.iot_sensor_48, resources.getString(R.string.iot_sensors), strA2 + resources.getString(R.string.sensor_param) + strA, EnumFeedbackCategory.SENSOR));
        }
        if (q(EnumDeviceType.TAPO_SWITCH) || q(EnumDeviceType.TAPO_REMODEL_KASA_SWITCH) || q(EnumDeviceType.KASA_PLUG)) {
            this.f24059b.add(new b(R.mipmap.iot_switch_48, resources.getString(R.string.iot_switches), strA2 + resources.getString(R.string.switch_param) + strA, EnumFeedbackCategory.SWITCH, EnumFeedbackCategory.KASA_SWITCH));
        }
        if (q(EnumDeviceType.TAPO_ENERGY) || q(EnumDeviceType.TAPO_REMODEL_KASA_ENERGY)) {
            this.f24059b.add(new b(R.mipmap.iot_trv_48, resources.getString(R.string.iot_thermostats), strA2 + resources.getString(R.string.thermostat_param) + strA, EnumFeedbackCategory.THERMOSTAT));
        }
        if (q(EnumDeviceType.ROBOVAC)) {
            this.f24059b.add(new b(R.mipmap.iot_vac_48, resources.getString(R.string.iot_robot_vacuums), strA2 + resources.getString(R.string.robot_vac_param) + strA, EnumFeedbackCategory.ROBOVAC));
        }
        this.f24059b.add(new b(R.mipmap.feedback_others, this.f24058a.getResources().getString(R.string.common_others), strA2 + resources.getString(R.string.others_param) + strA, EnumFeedbackCategory.OTHER));
    }

    private boolean q(EnumDeviceType enumDeviceType) {
        Iterator<String> it = yc0.a.d().iterator();
        while (it.hasNext()) {
            if (it.next().equals(enumDeviceType.getDeviceType())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<b> list = this.f24059b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void o() {
        if (this.f24059b == null) {
            this.f24059b = new ArrayList();
        }
        this.f24059b.clear();
        n();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = this.f24059b.get(i11);
        DeviceTypeListViewHolder deviceTypeListViewHolder = (DeviceTypeListViewHolder) viewHolder;
        deviceTypeListViewHolder.mDeviceTypeIv.setImageResource(bVar.f24065a);
        deviceTypeListViewHolder.mDeviceTypeNameTv.setText(bVar.f24066b);
        deviceTypeListViewHolder.itemView.setOnClickListener(new a(bVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new DeviceTypeListViewHolder(LayoutInflater.from(this.f24058a).inflate(R.layout.item_device_type_list, viewGroup, false));
    }

    public void p(c cVar) {
        this.f24060c = cVar;
    }
}
