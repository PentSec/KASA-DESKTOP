package com.tplink.iot.adapter.feedback;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SelectFeedbackDeviceAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f24071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f24072d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24069a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24070b = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<BaseALIoTDevice> f24073e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<BaseALIoTDevice> f24074f = new ArrayList();

    class DeviceViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceCategoryTv;

        @BindView
        ImageView mDeviceImageIv;

        @BindView
        TextView mDeviceOfRoomTv;

        @BindView
        ImageView mDeviceSelectIv;

        public DeviceViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class DeviceViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceViewHolder f24076b;

        @UiThread
        public DeviceViewHolder_ViewBinding(DeviceViewHolder deviceViewHolder, View view) {
            this.f24076b = deviceViewHolder;
            deviceViewHolder.mDeviceImageIv = (ImageView) c.d(view, R.id.iv_device_image, "field 'mDeviceImageIv'", ImageView.class);
            deviceViewHolder.mDeviceCategoryTv = (TextView) c.d(view, R.id.tv_device_category, "field 'mDeviceCategoryTv'", TextView.class);
            deviceViewHolder.mDeviceOfRoomTv = (TextView) c.d(view, R.id.tv_device_of_room, "field 'mDeviceOfRoomTv'", TextView.class);
            deviceViewHolder.mDeviceSelectIv = (ImageView) c.d(view, R.id.iv_device_select, "field 'mDeviceSelectIv'", ImageView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            DeviceViewHolder deviceViewHolder = this.f24076b;
            if (deviceViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f24076b = null;
            deviceViewHolder.mDeviceImageIv = null;
            deviceViewHolder.mDeviceCategoryTv = null;
            deviceViewHolder.mDeviceOfRoomTv = null;
            deviceViewHolder.mDeviceSelectIv = null;
        }
    }

    class RemindViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mRemindTv;

        public RemindViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class RemindViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RemindViewHolder f24078b;

        @UiThread
        public RemindViewHolder_ViewBinding(RemindViewHolder remindViewHolder, View view) {
            this.f24078b = remindViewHolder;
            remindViewHolder.mRemindTv = (TextView) c.d(view, R.id.tv_remind, "field 'mRemindTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            RemindViewHolder remindViewHolder = this.f24078b;
            if (remindViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f24078b = null;
            remindViewHolder.mRemindTv = null;
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f24079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24080b;

        a(BaseALIoTDevice baseALIoTDevice, int i11) {
            this.f24079a = baseALIoTDevice;
            this.f24080b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SelectFeedbackDeviceAdapter.this.f24074f.contains(this.f24079a)) {
                SelectFeedbackDeviceAdapter.this.f24074f.remove(this.f24079a);
            } else if (SelectFeedbackDeviceAdapter.this.f24074f.size() >= 5) {
                return;
            } else {
                SelectFeedbackDeviceAdapter.this.f24074f.add(this.f24079a);
            }
            SelectFeedbackDeviceAdapter.this.notifyItemChanged(this.f24080b);
            if (SelectFeedbackDeviceAdapter.this.f24072d != null) {
                SelectFeedbackDeviceAdapter.this.f24072d.D0();
                SelectFeedbackDeviceAdapter.this.f24072d.T6(SelectFeedbackDeviceAdapter.this.f24074f.size() >= 5);
            }
        }
    }

    public interface b {
        void D0();

        void T6(boolean z11);
    }

    public SelectFeedbackDeviceAdapter(Context context) {
        this.f24071c = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseALIoTDevice> list = this.f24073e;
        if (list == null) {
            return 0;
        }
        return list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return i11 == getItemCount() - 1 ? 2 : 1;
    }

    public List<BaseALIoTDevice> o() {
        return this.f24074f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (i11 == getItemCount() - 1) {
            ((RemindViewHolder) viewHolder).mRemindTv.setText(this.f24071c.getResources().getString(R.string.feed_back_choose_devices_remind));
            return;
        }
        DeviceViewHolder deviceViewHolder = (DeviceViewHolder) viewHolder;
        BaseALIoTDevice baseALIoTDevice = this.f24073e.get(i11);
        if (baseALIoTDevice != null) {
            deviceViewHolder.mDeviceCategoryTv.setText(q.h(this.f24071c, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
            q.t(this.f24071c, baseALIoTDevice, deviceViewHolder.mDeviceImageIv);
            z.s(deviceViewHolder.mDeviceOfRoomTv, q.e(this.f24071c, baseALIoTDevice));
        }
        deviceViewHolder.mDeviceSelectIv.setImageResource(this.f24074f.contains(baseALIoTDevice) ? R.mipmap.radio_button_on : R.mipmap.radio_button_off);
        deviceViewHolder.itemView.setOnClickListener(new a(baseALIoTDevice, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 != 1 ? i11 != 2 ? new DeviceViewHolder(LayoutInflater.from(this.f24071c).inflate(R.layout.item_device, viewGroup, false)) : new RemindViewHolder(LayoutInflater.from(this.f24071c).inflate(R.layout.item_select_feed_back_remind, viewGroup, false)) : new DeviceViewHolder(LayoutInflater.from(this.f24071c).inflate(R.layout.item_device, viewGroup, false));
    }

    public void p(List<BaseALIoTDevice> list) {
        if (list == null) {
            return;
        }
        this.f24073e.clear();
        this.f24073e.addAll(list);
        notifyDataSetChanged();
    }

    public void q(b bVar) {
        this.f24072d = bVar;
    }
}
