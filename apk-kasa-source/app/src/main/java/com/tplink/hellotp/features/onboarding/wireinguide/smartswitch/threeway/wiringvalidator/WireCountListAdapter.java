package com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import ml.b;
import ml.c;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class WireCountListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<c> f20090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f20091b;

    class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public WireCountListAdapter(List<c> list, b bVar) {
        new ArrayList();
        this.f20090a = list;
        this.f20091b = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f20090a.size();
    }

    public List<c> m() {
        return this.f20090a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        ((TWSWiringValidatorListItemView) aVar.itemView).e(this.f20090a.get(i11));
        ((TWSWiringValidatorListItemView) aVar.itemView).setListItemDelegate(this.f20091b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(j.view_tws_wiring_validator_list_item, viewGroup, false));
    }

    public void p() {
        List<c> list = this.f20090a;
        TWSWireColor tWSWireColor = TWSWireColor.BROWN;
        TWSWireType tWSWireType = TWSWireType.INCOMPATIBLE_VOLTAGE;
        list.add(3, new c(0, tWSWireColor, tWSWireType));
        this.f20090a.add(4, new c(0, TWSWireColor.ORANGE, tWSWireType));
        List<c> list2 = this.f20090a;
        TWSWireColor tWSWireColor2 = TWSWireColor.PURPLE;
        TWSWireType tWSWireType2 = TWSWireType.UNEXPECTED;
        list2.add(5, new c(0, tWSWireColor2, tWSWireType2));
        this.f20090a.add(6, new c(0, TWSWireColor.DARK_BLUE, TWSWireType.VALID));
        this.f20090a.add(7, new c(0, TWSWireColor.LIGHT_BLUE, tWSWireType2));
        this.f20090a.add(8, new c(0, TWSWireColor.GREY, tWSWireType));
        this.f20090a.add(9, new c(0, TWSWireColor.YELLOW, tWSWireType));
        List<c> list3 = this.f20090a;
        TWSWireColor tWSWireColor3 = TWSWireColor.GREEN_YELLOW;
        TWSWireType tWSWireType3 = TWSWireType.GROUND;
        list3.add(10, new c(0, tWSWireColor3, tWSWireType3));
        this.f20090a.add(11, new c(0, TWSWireColor.GREEN, tWSWireType3));
        notifyItemRangeInserted(3, 9);
    }
}
