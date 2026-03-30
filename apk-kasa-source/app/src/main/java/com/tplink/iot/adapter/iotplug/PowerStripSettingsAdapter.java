package com.tplink.iot.adapter.iotplug;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.LayoutPowerStripSettingsItemBinding;
import com.tplink.iot.devices.powerstrip.view.PowerStripNameIconActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripSettingsAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<BaseALIoTDevice> f24417a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24418b = true;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f24419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f24420b;

        a(b bVar, BaseALIoTDevice baseALIoTDevice) {
            this.f24419a = bVar;
            this.f24420b = baseALIoTDevice;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripNameIconActivity.gh(this.f24419a.itemView.getContext(), this.f24420b.getDeviceIdMD5());
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LayoutPowerStripSettingsItemBinding f24422a;

        public b(LayoutPowerStripSettingsItemBinding layoutPowerStripSettingsItemBinding) {
            super(layoutPowerStripSettingsItemBinding.getRoot());
            this.f24422a = layoutPowerStripSettingsItemBinding;
        }

        public void k(@NonNull BaseALIoTDevice baseALIoTDevice) {
            this.f24422a.f37775b.setImageResource(z.e(baseALIoTDevice));
            this.f24422a.f37778e.setText(q.f(this.itemView.getContext(), baseALIoTDevice));
            this.f24422a.f37779f.setText(z.g(baseALIoTDevice.getDeviceType(), z.i(baseALIoTDevice)));
            this.f24422a.f37779f.setVisibility(baseALIoTDevice.isBulb() ? 8 : 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24417a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        BaseALIoTDevice baseALIoTDevice = this.f24417a.get(i11);
        bVar.k(baseALIoTDevice);
        bVar.itemView.setOnClickListener(new a(bVar, baseALIoTDevice));
        bVar.itemView.setClickable(this.f24418b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b((LayoutPowerStripSettingsItemBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.layout_power_strip_settings_item, viewGroup, false));
    }

    public void o(List<BaseALIoTDevice> list, boolean z11) {
        this.f24417a.clear();
        this.f24417a.addAll(list);
        this.f24418b = z11;
        notifyDataSetChanged();
    }
}
