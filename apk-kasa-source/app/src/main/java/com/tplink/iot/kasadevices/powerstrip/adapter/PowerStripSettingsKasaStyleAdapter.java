package com.tplink.iot.kasadevices.powerstrip.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.LayoutPowerStripSettingsItemKasaStyleBinding;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingNameAvatarActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripSettingsKasaStyleAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<BaseALIoTDevice> f44746a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f44747b = true;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f44748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f44749b;

        a(b bVar, BaseALIoTDevice baseALIoTDevice) {
            this.f44748a = bVar;
            this.f44749b = baseALIoTDevice;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TapoIoTSettingNameAvatarActivity.gh(this.f44748a.itemView.getContext(), this.f44749b.getDeviceIdMD5());
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LayoutPowerStripSettingsItemKasaStyleBinding f44751a;

        public b(LayoutPowerStripSettingsItemKasaStyleBinding layoutPowerStripSettingsItemKasaStyleBinding) {
            super(layoutPowerStripSettingsItemKasaStyleBinding.getRoot());
            this.f44751a = layoutPowerStripSettingsItemKasaStyleBinding;
        }

        public void k(@NonNull BaseALIoTDevice baseALIoTDevice) {
            this.f44751a.f37785b.setImageResource(z.e(baseALIoTDevice));
            this.f44751a.f37785b.setActivated(true);
            this.f44751a.f37788e.setText(q.f(this.itemView.getContext(), baseALIoTDevice));
            this.f44751a.f37789f.setText(z.g(baseALIoTDevice.getDeviceType(), z.i(baseALIoTDevice)));
            this.f44751a.f37789f.setVisibility(baseALIoTDevice.isBulb() ? 8 : 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f44746a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        BaseALIoTDevice baseALIoTDevice = this.f44746a.get(i11);
        bVar.k(baseALIoTDevice);
        bVar.itemView.setOnClickListener(new a(bVar, baseALIoTDevice));
        bVar.itemView.setClickable(this.f44747b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b((LayoutPowerStripSettingsItemKasaStyleBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.layout_power_strip_settings_item_kasa_style, viewGroup, false));
    }

    public void o(List<BaseALIoTDevice> list, boolean z11) {
        this.f44746a.clear();
        this.f44746a.addAll(list);
        this.f44747b = z11;
        notifyDataSetChanged();
    }
}
