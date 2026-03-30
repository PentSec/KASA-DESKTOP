package com.tplink.iot.adapter.quicksetup;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iot.IoTSettingAvatarAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.e;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import ix.b;
import java.util.Iterator;
import java.util.List;
import qp.d;

/* JADX INFO: loaded from: classes4.dex */
public class IoTIconAdapter extends RecyclerView.Adapter<ItemViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<d> f24555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumDeviceType f24556b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24558d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24557c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24559e = false;

    public class ItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f24560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24561b;

        ItemViewHolder(View view) {
            super(view);
            this.f24560a = (ImageView) view.findViewById(R.id.icon);
            this.f24561b = (ImageView) view.findViewById(R.id.select);
            if (IoTIconAdapter.this.f24559e) {
                int iA = e.a(this.f24560a.getContext(), 8.0f);
                this.f24560a.setPadding(iA, iA, iA, iA);
            }
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f24563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24564b;

        a(d dVar, int i11) {
            this.f24563a = dVar;
            this.f24564b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f24563a.b()) {
                return;
            }
            IoTIconAdapter.this.f24557c = this.f24564b;
            Iterator it = IoTIconAdapter.this.f24555a.iterator();
            while (it.hasNext()) {
                ((d) it.next()).d(false);
            }
            this.f24563a.d(true);
            IoTIconAdapter.this.notifyDataSetChanged();
        }
    }

    public IoTIconAdapter(List<d> list, String str, String str2) {
        this.f24555a = list;
        this.f24556b = b.m(str, str2);
        this.f24558d = str2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<d> list = this.f24555a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String p() {
        int i11 = this.f24557c;
        return (i11 < 0 || i11 >= this.f24555a.size()) ? EnumIoTAvatarType.PLUG.getName() : this.f24555a.get(this.f24557c).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ItemViewHolder itemViewHolder, int i11) {
        d dVar = this.f24555a.get(i11);
        if (dVar.b()) {
            this.f24557c = i11;
            itemViewHolder.f24561b.setVisibility(0);
        } else {
            itemViewHolder.f24561b.setVisibility(8);
        }
        if (m.i()) {
            itemViewHolder.f24561b.setImageTintList(ColorStateList.valueOf(-328966));
        } else {
            itemViewHolder.f24561b.setImageTintList(ColorStateList.valueOf(-1705481));
        }
        itemViewHolder.f24560a.setImageResource(IoTSettingAvatarAdapter.p(this.f24556b, dVar.a(), this.f24558d, null));
        itemViewHolder.f24560a.setSelected(dVar.b());
        itemViewHolder.itemView.setOnClickListener(new a(dVar, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_plug_icon_item, viewGroup, false));
    }

    public void s(boolean z11) {
        this.f24559e = z11;
    }

    public void t(int i11) {
        if (i11 == this.f24557c || i11 < 0 || i11 >= getItemCount()) {
            return;
        }
        int i12 = this.f24557c;
        this.f24555a.get(i12).d(false);
        this.f24555a.get(i11).d(true);
        notifyItemChanged(i12);
        notifyItemChanged(i11);
        this.f24557c = i11;
    }

    public IoTIconAdapter(List<d> list, EnumDeviceType enumDeviceType, String str) {
        this.f24555a = list;
        this.f24556b = enumDeviceType;
        this.f24558d = str;
    }
}
