package com.tplink.iot.view.login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRegionListContentBinding;
import com.tplink.iot.databinding.ItemRegionListTitleBinding;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RegionListNewAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<pt.a> f55413a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f55414b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f55415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f55416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f55417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f55418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f55419g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f55420i;

    class a implements Comparator<pt.a> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(pt.a aVar, pt.a aVar2) {
            return pt.a.e(aVar.b()).toUpperCase().compareTo(pt.a.e(aVar2.b()).toUpperCase());
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55422a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55423b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f55424c = "";

        public b() {
        }
    }

    public interface c {
        void a(String str, String str2);
    }

    static class d extends RecyclerView.ViewHolder {
        public d(View view) {
            super(view);
        }
    }

    static class e extends RecyclerView.ViewHolder {
        public e(View view) {
            super(view);
        }
    }

    public RegionListNewAdapter(Context context, c cVar) {
        String[] strArr = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};
        this.f55416d = strArr;
        this.f55417e = new int[strArr.length];
        this.f55420i = -1;
        this.f55415c = context;
        this.f55419g = cVar;
    }

    private void m() {
        this.f55414b.clear();
        boolean z11 = true;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f55413a.size(); i13++) {
            if (z11) {
                String strO = o(i13);
                b bVar = new b();
                bVar.f55422a = true;
                bVar.f55424c = strO;
                this.f55414b.add(bVar);
                while (true) {
                    String[] strArr = this.f55416d;
                    if (i11 >= strArr.length || strArr[i11].equalsIgnoreCase(strO)) {
                        break;
                    }
                    this.f55417e[i11] = i12;
                    i11++;
                }
                if (i11 < this.f55416d.length) {
                    this.f55417e[i11] = i12;
                    i11++;
                }
                i12++;
                z11 = false;
            }
            b bVar2 = new b();
            bVar2.f55422a = false;
            bVar2.f55423b = i13;
            if (i13 != this.f55413a.size() - 1 && !o(i13).equalsIgnoreCase(o(i13 + 1))) {
                z11 = true;
            }
            if (this.f55413a.get(i13).c()) {
                this.f55420i = i12;
            }
            this.f55414b.add(bVar2);
            this.f55418f[i13] = i12;
            i12++;
        }
        while (i11 < this.f55416d.length) {
            this.f55417e[i11] = this.f55414b.size() - 1;
            i11++;
        }
    }

    private void n() {
        this.f55414b.clear();
        int i11 = 0;
        for (int i12 = 0; i12 < this.f55413a.size(); i12++) {
            b bVar = new b();
            bVar.f55422a = false;
            bVar.f55423b = i12;
            if (this.f55413a.get(i12).c()) {
                this.f55420i = i11;
            }
            this.f55414b.add(bVar);
            i11++;
        }
    }

    private String o(int i11) {
        String strB;
        return (i11 >= this.f55413a.size() || (strB = this.f55413a.get(i11).b()) == null || strB.length() == 0) ? "" : pt.a.e(strB.substring(0, 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<b> list = this.f55414b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (this.f55414b.get(i11).f55422a) {
            return 1;
        }
        return super.getItemViewType(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        if (viewHolder instanceof e) {
            ItemRegionListContentBinding itemRegionListContentBinding = (ItemRegionListContentBinding) DataBindingUtil.getBinding(viewHolder.itemView);
            pt.a aVar = this.f55413a.get(this.f55414b.get(i11).f55423b);
            itemRegionListContentBinding.e(new yy.a(aVar.b(), aVar.a(), aVar.c()));
            itemRegionListContentBinding.d(this.f55419g);
            itemRegionListContentBinding.executePendingBindings();
            return;
        }
        if (viewHolder instanceof d) {
            ItemRegionListTitleBinding itemRegionListTitleBinding = (ItemRegionListTitleBinding) DataBindingUtil.getBinding(viewHolder.itemView);
            itemRegionListTitleBinding.d(new yy.a(this.f55414b.get(i11).f55424c, null, false));
            itemRegionListTitleBinding.executePendingBindings();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new d(((ItemRegionListTitleBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.item_region_list_title, viewGroup, false)).getRoot()) : new e(((ItemRegionListContentBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.item_region_list_content, viewGroup, false)).getRoot());
    }

    public int p() {
        return this.f55420i;
    }

    public int q(String str) {
        int i11 = 0;
        while (true) {
            String[] strArr = this.f55416d;
            if (i11 >= strArr.length) {
                return -1;
            }
            if (strArr[i11].equalsIgnoreCase(str)) {
                return this.f55417e[i11];
            }
            i11++;
        }
    }

    public void r(List<pt.a> list, boolean z11) {
        this.f55413a.clear();
        this.f55413a.addAll(list);
        this.f55418f = new int[list.size()];
        Collections.sort(this.f55413a, new a());
        if (z11) {
            m();
        } else {
            n();
        }
        notifyDataSetChanged();
    }

    public void s(String str) {
        for (int i11 = 0; i11 < this.f55413a.size(); i11++) {
            this.f55413a.get(i11).d(false);
            if (this.f55413a.get(i11).b().equalsIgnoreCase(str)) {
                this.f55413a.get(i11).d(true);
                this.f55420i = this.f55418f[i11];
            }
        }
        notifyDataSetChanged();
    }
}
