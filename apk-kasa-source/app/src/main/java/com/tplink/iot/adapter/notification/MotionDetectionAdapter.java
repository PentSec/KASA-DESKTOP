package com.tplink.iot.adapter.notification;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.model.notification.DeviceNotificationBean;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MotionDetectionAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f24448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<DeviceNotificationBean> f24449c = new ArrayList();

    class MotionDeviceViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceLocationTv;

        @BindView
        TextView mMotionDeviceNameTv;

        @BindView
        SwitchCompat mMotionSwitch;

        public MotionDeviceViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class MotionDeviceViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MotionDeviceViewHolder f24451b;

        @UiThread
        public MotionDeviceViewHolder_ViewBinding(MotionDeviceViewHolder motionDeviceViewHolder, View view) {
            this.f24451b = motionDeviceViewHolder;
            motionDeviceViewHolder.mMotionDeviceNameTv = (TextView) c.d(view, R.id.tv_msg_subscribe_type, "field 'mMotionDeviceNameTv'", TextView.class);
            motionDeviceViewHolder.mDeviceLocationTv = (TextView) c.d(view, R.id.tv_device_location, "field 'mDeviceLocationTv'", TextView.class);
            motionDeviceViewHolder.mMotionSwitch = (SwitchCompat) c.d(view, R.id.motion_detection_switch, "field 'mMotionSwitch'", SwitchCompat.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            MotionDeviceViewHolder motionDeviceViewHolder = this.f24451b;
            if (motionDeviceViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f24451b = null;
            motionDeviceViewHolder.mMotionDeviceNameTv = null;
            motionDeviceViewHolder.mDeviceLocationTv = null;
            motionDeviceViewHolder.mMotionSwitch = null;
        }
    }

    class a implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceNotificationBean f24452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24453b;

        a(DeviceNotificationBean deviceNotificationBean, int i11) {
            this.f24452a = deviceNotificationBean;
            this.f24453b = i11;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (!compoundButton.isPressed() || MotionDetectionAdapter.this.f24448b == null || this.f24452a.getAlIoTDevice() == null) {
                return;
            }
            if (MotionDetectionAdapter.this.f24448b.ya(compoundButton, this.f24452a.getAlIoTDevice().getDeviceId(), z11, this.f24452a.getAlIoTDevice() != null && this.f24452a.getAlIoTDevice().isCamera())) {
                this.f24452a.setSubscribe(z11);
                MotionDetectionAdapter.this.notifyItemChanged(this.f24453b);
            }
        }
    }

    public interface b {
        boolean ya(CompoundButton compoundButton, String str, boolean z11, boolean z12);
    }

    public MotionDetectionAdapter(Context context) {
        this.f24447a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DeviceNotificationBean> list = this.f24449c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(List<DeviceNotificationBean> list) {
        if (list == null) {
            return;
        }
        this.f24449c.clear();
        this.f24449c.addAll(list);
        notifyDataSetChanged();
    }

    public void o(b bVar) {
        this.f24448b = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        MotionDeviceViewHolder motionDeviceViewHolder = (MotionDeviceViewHolder) viewHolder;
        DeviceNotificationBean deviceNotificationBean = this.f24449c.get(i11);
        motionDeviceViewHolder.mMotionDeviceNameTv.setText(q.f(this.f24447a, deviceNotificationBean.getAlIoTDevice()));
        motionDeviceViewHolder.mDeviceLocationTv.setText(q.e(this.f24447a, deviceNotificationBean.getAlIoTDevice()));
        motionDeviceViewHolder.mMotionSwitch.setChecked(deviceNotificationBean.isSubscribe());
        motionDeviceViewHolder.mMotionSwitch.setOnCheckedChangeListener(new a(deviceNotificationBean, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new MotionDeviceViewHolder(LayoutInflater.from(this.f24447a).inflate(R.layout.item_motion_detection_device, viewGroup, false));
    }
}
