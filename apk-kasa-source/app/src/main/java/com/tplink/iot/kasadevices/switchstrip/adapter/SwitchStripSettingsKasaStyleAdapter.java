package com.tplink.iot.kasadevices.switchstrip.adapter;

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
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SwitchStripSettingsKasaStyleAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<BaseALIoTDevice> f44816a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f44817b = true;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f44818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f44819b;

        a(b bVar, BaseALIoTDevice baseALIoTDevice) {
            this.f44818a = bVar;
            this.f44819b = baseALIoTDevice;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TapoIoTSettingNameAvatarActivity.gh(this.f44818a.itemView.getContext(), this.f44819b.getDeviceIdMD5());
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LayoutPowerStripSettingsItemKasaStyleBinding f44821a;

        public b(LayoutPowerStripSettingsItemKasaStyleBinding layoutPowerStripSettingsItemKasaStyleBinding) {
            super(layoutPowerStripSettingsItemKasaStyleBinding.getRoot());
            this.f44821a = layoutPowerStripSettingsItemKasaStyleBinding;
        }

        public void k(@NonNull BaseALIoTDevice baseALIoTDevice) {
            this.f44821a.f37785b.setImageResource(pr.a.e(EnumSwitchAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()));
            this.f44821a.f37785b.setActivated(true);
            this.f44821a.f37788e.setText(q.f(this.itemView.getContext(), baseALIoTDevice));
            this.f44821a.f37789f.setText(z.g(baseALIoTDevice.getDeviceType(), qs.a.f87274a.d(baseALIoTDevice)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f44816a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        BaseALIoTDevice baseALIoTDevice = this.f44816a.get(i11);
        bVar.k(baseALIoTDevice);
        bVar.itemView.setOnClickListener(new a(bVar, baseALIoTDevice));
        bVar.itemView.setClickable(this.f44817b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b((LayoutPowerStripSettingsItemKasaStyleBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.layout_power_strip_settings_item_kasa_style, viewGroup, false));
    }

    public void o(List<BaseALIoTDevice> list, boolean z11) {
        this.f44816a.clear();
        this.f44816a.addAll(list);
        this.f44817b = z11;
        notifyDataSetChanged();
    }
}
