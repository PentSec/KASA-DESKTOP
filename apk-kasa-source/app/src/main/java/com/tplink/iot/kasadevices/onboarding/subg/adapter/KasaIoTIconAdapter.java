package com.tplink.iot.kasadevices.onboarding.subg.adapter;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iot.IoTSettingAvatarAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.e;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Iterator;
import java.util.List;
import qp.d;

/* JADX INFO: loaded from: classes4.dex */
public class KasaIoTIconAdapter extends RecyclerView.Adapter<ItemViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<d> f44558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumDeviceType f44559b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f44561d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44560c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f44562e = false;

    public class ItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f44563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f44564b;

        ItemViewHolder(View view) {
            super(view);
            this.f44563a = (ImageView) view.findViewById(R.id.icon);
            this.f44564b = (ImageView) view.findViewById(R.id.select);
            if (KasaIoTIconAdapter.this.f44562e) {
                int iA = e.a(this.f44563a.getContext(), 8.0f);
                this.f44563a.setPadding(iA, iA, iA, iA);
            }
            this.f44564b.setImageTintList(ColorStateList.valueOf(-1705481));
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f44566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f44567b;

        a(d dVar, int i11) {
            this.f44566a = dVar;
            this.f44567b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f44566a.b()) {
                return;
            }
            KasaIoTIconAdapter.this.f44560c = this.f44567b;
            Iterator it = KasaIoTIconAdapter.this.f44558a.iterator();
            while (it.hasNext()) {
                ((d) it.next()).d(false);
            }
            this.f44566a.d(true);
            KasaIoTIconAdapter.this.notifyDataSetChanged();
        }
    }

    public KasaIoTIconAdapter(List<d> list, EnumDeviceType enumDeviceType, String str) {
        this.f44558a = list;
        this.f44559b = enumDeviceType;
        this.f44561d = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<d> list = this.f44558a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String p() {
        int i11 = this.f44560c;
        return (i11 < 0 || i11 >= this.f44558a.size()) ? EnumIoTAvatarType.PLUG.getName() : this.f44558a.get(this.f44560c).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ItemViewHolder itemViewHolder, int i11) {
        d dVar = this.f44558a.get(i11);
        if (dVar.b()) {
            this.f44560c = i11;
            itemViewHolder.f44564b.setVisibility(0);
        } else {
            itemViewHolder.f44564b.setVisibility(8);
        }
        itemViewHolder.f44563a.setImageResource(IoTSettingAvatarAdapter.q(this.f44559b, dVar.a(), this.f44561d, null, dVar.b()));
        itemViewHolder.itemView.setOnClickListener(new a(dVar, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_plug_icon_item, viewGroup, false));
    }

    public void s(boolean z11) {
        this.f44562e = z11;
    }

    public void t(int i11) {
        if (i11 == this.f44560c || i11 < 0 || i11 >= getItemCount()) {
            return;
        }
        int i12 = this.f44560c;
        this.f44558a.get(i12).d(false);
        this.f44558a.get(i11).d(true);
        notifyItemChanged(i12);
        notifyItemChanged(i11);
        this.f44560c = i11;
    }
}
