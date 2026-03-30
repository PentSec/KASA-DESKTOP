package com.tplink.iot.adapter.iotplug;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.LayoutPowerStripQsItemBinding;
import com.tplink.iot.viewmodel.quicksetup.powerstrip.PowerStripQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripQuickSetupAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<PowerStripQuickSetupViewModel.a> f24411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    mp.a f24412b;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f24413a;

        a(b bVar) {
            this.f24413a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            mp.a aVar = PowerStripQuickSetupAdapter.this.f24412b;
            if (aVar != null) {
                aVar.a(this.f24413a.getBindingAdapterPosition());
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LayoutPowerStripQsItemBinding f24415a;

        public b(LayoutPowerStripQsItemBinding layoutPowerStripQsItemBinding) {
            super(layoutPowerStripQsItemBinding.getRoot());
            this.f24415a = layoutPowerStripQsItemBinding;
        }

        public void k(@NonNull PowerStripQuickSetupViewModel.a aVar) {
            boolean zEquals = TextUtils.equals(aVar.h(), EnumDeviceType.TAPO_BULB.getDeviceType());
            this.f24415a.f37744b.setImageResource(z.f(aVar.a(), aVar.d(), aVar.g(), zEquals, TextUtils.equals(aVar.h(), EnumDeviceType.TAPO_SWITCH.getDeviceType()) || TextUtils.equals(aVar.h(), EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType())));
            this.f24415a.f37747e.setText(aVar.e());
            this.f24415a.f37748f.setVisibility(zEquals ? 8 : 0);
            this.f24415a.f37748f.setText(z.g(aVar.h(), aVar.f()));
        }
    }

    public PowerStripQuickSetupAdapter(List<PowerStripQuickSetupViewModel.a> list) {
        this.f24411a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24411a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        bVar.k(this.f24411a.get(i11));
        bVar.itemView.setOnClickListener(new a(bVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b((LayoutPowerStripQsItemBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.layout_power_strip_qs_item, viewGroup, false));
    }

    public void o(mp.a aVar) {
        this.f24412b = aVar;
    }
}
