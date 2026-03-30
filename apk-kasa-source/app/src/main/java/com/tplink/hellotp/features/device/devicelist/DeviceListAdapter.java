package com.tplink.hellotp.features.device.devicelist;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.base.AbstractDeviceAdapter;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelist.item.groups.MixGroupsListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.e;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.enumerate.EnumClassifyType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceListAdapter extends AbstractDeviceAdapter<xa.a, RecyclerView.ViewHolder> {
    private static final String A = "DeviceListAdapter";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.hellotp.features.device.devicelist.a f14951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private sd.a f14952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14954g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14955i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14956k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f14957o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f14958p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f14959q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14960r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<EnumClassifyType> f14961s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List<String> f14962v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Map<String, xa.a> f14963w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List<xa.a> f14964x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Context f14965y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14966z;

    public class AddViewHolder extends RecyclerView.ViewHolder {
        public AddViewHolder(View view) {
            super(view);
        }
    }

    public class EditViewHolder extends RecyclerView.ViewHolder {
        public EditViewHolder(View view) {
            super(view);
        }
    }

    public class TitleViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f14969a;

        public TitleViewHolder(View view) {
            super(view);
            this.f14969a = (TextView) view.findViewById(i.header);
        }

        public void k(String str) {
            TextView textView = this.f14969a;
            if (textView != null) {
                textView.setText(str);
            }
        }
    }

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f14971a;

        public a(View view) {
            super(view);
            this.f14971a = (ImageView) view.findViewById(i.status_image);
        }
    }

    public DeviceListAdapter(Context context, List<xa.a> list, sd.a aVar, com.tplink.hellotp.features.device.devicelist.a aVar2) {
        super(list, j.view_device_sp_item);
        this.f14953f = false;
        this.f14954g = false;
        this.f14955i = false;
        this.f14956k = false;
        this.f14957o = false;
        this.f14958p = false;
        this.f14959q = true;
        this.f14960r = false;
        this.f14961s = new ArrayList();
        this.f14962v = new ArrayList();
        this.f14963w = new HashMap();
        this.f14964x = new ArrayList();
        this.f14966z = true;
        this.f14965y = context;
        this.f14952e = aVar;
        this.f14951d = aVar2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void B() {
        List<xa.a> listRemove;
        List<xa.a> listRemove2;
        Map<String, List<xa.a>> mapO = o(this.f14964x);
        this.f14962v.clear();
        int size = mapO.size();
        for (EnumClassifyType enumClassifyType : this.f14961s) {
            if (enumClassifyType != null && (listRemove2 = mapO.remove(enumClassifyType.getClassifyType())) != null) {
                String string = this.f14965y.getString(u(enumClassifyType));
                if (this.f14957o) {
                    string = string + " (" + listRemove2.size() + ")";
                }
                if (this.f14959q) {
                    this.f12605b.add(new TitleItemViewModel(string));
                }
                this.f12605b.addAll(listRemove2);
                this.f14962v.add(enumClassifyType.getClassifyType());
            }
        }
        if (mapO.size() > 0) {
            for (EnumClassifyType enumClassifyType2 : EnumClassifyType.revertedDefaultClassifyData()) {
                if (enumClassifyType2 != null && (listRemove = mapO.remove(enumClassifyType2.getClassifyType())) != null) {
                    String string2 = this.f14965y.getString(u(enumClassifyType2));
                    if (this.f14957o) {
                        string2 = string2 + " (" + listRemove.size() + ")";
                    }
                    if (this.f14959q) {
                        this.f12605b.add(0, new TitleItemViewModel(string2));
                        this.f12605b.addAll(1, listRemove);
                    } else {
                        this.f12605b.addAll(0, listRemove);
                    }
                    this.f14962v.add(0, enumClassifyType2.getClassifyType());
                }
            }
        }
        this.f14955i = false;
        if (this.f14954g && size > 1 && !this.f14956k) {
            this.f12605b.add(new EditItemViewModel());
            this.f14955i = true;
        }
        if (this.f14958p) {
            this.f12605b.add(new AddItemViewModel());
        }
    }

    private boolean C(int i11) {
        int size = this.f12605b.size();
        if (!this.f14953f && i11 == 0) {
            return true;
        }
        if (i11 < 1 || i11 >= size) {
            return false;
        }
        return ((xa.a) this.f12605b.get(i11 - 1)) instanceof TitleItemViewModel;
    }

    private boolean E(int i11) {
        int i12;
        int size = this.f12605b.size();
        if (!this.f14955i && i11 == size - 1) {
            return true;
        }
        if (i11 < 0 || i11 >= size || (i12 = i11 + 1) >= size) {
            return false;
        }
        xa.a aVar = (xa.a) this.f12605b.get(i12);
        return (aVar instanceof TitleItemViewModel) || (aVar instanceof EditItemViewModel);
    }

    private void F(List<xa.a> list, int i11, int i12) {
        if (list == null || list.size() < 2 || i11 == i12 || i11 < 0 || i11 >= list.size() || i12 < 0 || i12 >= list.size()) {
            return;
        }
        list.add(i12, list.remove(i11));
    }

    private Map<String, List<xa.a>> o(List<xa.a> list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (xa.a aVar : list) {
                if (aVar instanceof DeviceListItemViewModel) {
                    DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) aVar;
                    if (deviceListItemViewModel.c() != null) {
                        EnumClassifyType enumClassifyTypeV = v(DeviceType.getDeviceTypeFrom(deviceListItemViewModel.c()));
                        List arrayList = (List) map.get(enumClassifyTypeV.getClassifyType());
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map.put(enumClassifyTypeV.getClassifyType(), arrayList);
                        }
                        arrayList.add(aVar);
                    }
                } else if (aVar instanceof TapoDeviceListItemViewModel) {
                    EnumClassifyType enumClassifyTypeV2 = v(DeviceType.getDeviceTypeFrom(((TapoDeviceListItemViewModel) aVar).getBaseALIoTDevice()));
                    List arrayList2 = (List) map.get(enumClassifyTypeV2.getClassifyType());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map.put(enumClassifyTypeV2.getClassifyType(), arrayList2);
                    }
                    arrayList2.add(aVar);
                } else if ((aVar instanceof MixGroupsListItemViewModel) && ((MixGroupsListItemViewModel) aVar).c() != null) {
                    EnumClassifyType enumClassifyType = EnumClassifyType.GROUPS;
                    List arrayList3 = (List) map.get(enumClassifyType.getClassifyType());
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map.put(enumClassifyType.getClassifyType(), arrayList3);
                    }
                    arrayList3.add(aVar);
                }
            }
        }
        return map;
    }

    private int s(int i11) {
        return (C(i11) && E(i11)) ? h.button_white_selection_bg_top_bottom_conner : C(i11) ? h.button_white_selection_bg_top_conner : E(i11) ? h.button_white_selection_bg_bottom_conner : h.button_white_no_selection_bgd;
    }

    private static int u(EnumClassifyType enumClassifyType) {
        return e.a(enumClassifyType);
    }

    private static EnumClassifyType v(DeviceType deviceType) {
        return e.b(deviceType);
    }

    public int A() {
        return this.f14963w.size();
    }

    public boolean D() {
        return this.f14955i;
    }

    public boolean G(int i11, RecyclerView.ViewHolder viewHolder) {
        return !this.f14953f ? !E(i11) : ((viewHolder instanceof TitleViewHolder) || E(i11)) ? false : true;
    }

    public void H(int i11, int i12) {
        F(this.f12605b, i11, i12);
        notifyItemMoved(i11, i12);
    }

    public void I(xa.a aVar) {
        this.f14963w.remove(aVar.getId());
    }

    public void J(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            if (!this.f14963w.containsKey(str)) {
                for (VM vm2 : this.f12605b) {
                    if ((vm2 instanceof MixGroupsListItemViewModel) || (vm2 instanceof DeviceListItemViewModel) || (vm2 instanceof TapoDeviceListItemViewModel)) {
                        if (vm2.getId().equals(str)) {
                            this.f14963w.put(vm2.getId(), vm2);
                        }
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    public void K(xa.a aVar) {
        this.f14963w.put(aVar.getId(), aVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void L(List<xa.a> list) {
        this.f12605b.clear();
        this.f14964x.clear();
        if (list != null) {
            this.f14964x.addAll(list);
        }
        if (this.f14953f) {
            B();
        } else {
            this.f12605b.addAll(this.f14964x);
        }
        notifyDataSetChanged();
    }

    public void M(boolean z11) {
        this.f14953f = z11;
    }

    public void O(boolean z11) {
        this.f14954g = z11;
    }

    public void P(List<EnumClassifyType> list) {
        if (list == null || list.isEmpty() || !this.f14953f || e.c(list, this.f14961s)) {
            return;
        }
        this.f14961s.clear();
        this.f14961s.addAll(list);
        this.f12605b.clear();
        B();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        int i12 = j.view_device_unknown_item;
        try {
            xa.a aVar = (xa.a) this.f12605b.get(i11);
            if (aVar instanceof TitleItemViewModel) {
                return -11;
            }
            if (aVar instanceof EditItemViewModel) {
                return -12;
            }
            if (aVar instanceof AddItemViewModel) {
                return -13;
            }
            return DeviceListItemViewTypeResolver.e(aVar);
        } catch (IndexOutOfBoundsException e11) {
            r.b(A, Log.getStackTraceString(e11));
            return i12;
        }
    }

    @Override // com.tplink.hellotp.features.device.base.AbstractDeviceAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        if (viewHolder instanceof TitleViewHolder) {
            xa.a aVar = (xa.a) this.f12605b.get(i11);
            if (aVar instanceof TitleItemViewModel) {
                ((TitleViewHolder) viewHolder).k(((TitleItemViewModel) aVar).b().toUpperCase(Locale.getDefault()));
                return;
            }
            return;
        }
        if (viewHolder instanceof EditViewHolder) {
            viewHolder.itemView.setVisibility(this.f14960r ? 4 : 0);
        } else {
            if (viewHolder instanceof AddViewHolder) {
                viewHolder.itemView.setVisibility(this.f14960r ? 4 : 0);
                return;
            }
            ((AbstractDeviceListItemView) viewHolder.itemView).setDeviceListContainerDelegate(this.f14951d);
            ((AbstractDeviceListItemView) viewHolder.itemView).setBackgroundResource(s(i11));
            super.onBindViewHolder(viewHolder, i11);
        }
    }

    @Override // com.tplink.hellotp.features.device.base.AbstractDeviceAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        if (i11 == -11) {
            return new TitleViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.kasa_view_device_header_list_item, viewGroup, false));
        }
        if (i11 == -12) {
            return new EditViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.item_edit_layout, viewGroup, false));
        }
        if (i11 == -13) {
            return new AddViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.item_add_layout, viewGroup, false));
        }
        a aVar = new a(n(viewGroup, i11));
        ((AbstractDeviceListItemView) aVar.itemView).setDeviceItemImageLoader(this.f14952e);
        return aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        Context context;
        super.onViewRecycled(viewHolder);
        if (!(viewHolder instanceof a) || (context = this.f14965y) == null) {
            return;
        }
        com.bumptech.glide.c.u(context).l(((a) viewHolder).f14971a);
    }

    public void p() {
        this.f14963w.clear();
    }

    public boolean q(xa.a aVar) {
        return this.f14963w.containsValue(aVar);
    }

    public void r(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f14963w.remove(it.next());
        }
        notifyDataSetChanged();
    }

    public void r1(boolean z11) {
        this.f14960r = z11;
    }

    public List<String> t() {
        return new ArrayList(this.f14962v);
    }

    public int w(xa.a aVar) {
        int iIndexOf = this.f12605b.indexOf(aVar);
        if (iIndexOf < 0) {
            return -1;
        }
        return (C(iIndexOf) && E(iIndexOf)) ? h.rectangle_white_60_top_bottom_corner : C(iIndexOf) ? h.rectangle_white_60_top_corner : E(iIndexOf) ? h.rectangle_white_60_bottom_corner : h.rectangle_white_60;
    }

    public xa.a x(int i11) {
        try {
            return (xa.a) this.f12605b.get(i11);
        } catch (IndexOutOfBoundsException e11) {
            r.g(A, Log.getStackTraceString(e11));
            return null;
        }
    }

    public int y(int i11, RecyclerView.ViewHolder viewHolder) {
        return -1;
    }

    public List<xa.a> z() {
        return new ArrayList(this.f14963w.values());
    }

    public DeviceListAdapter(Context context, List<xa.a> list, sd.a aVar, com.tplink.hellotp.features.device.devicelist.a aVar2, boolean z11, boolean z12) {
        this(context, list, aVar, aVar2);
        this.f14956k = z11;
        this.f14957o = z12;
    }

    public DeviceListAdapter(Context context, List<xa.a> list, sd.a aVar, com.tplink.hellotp.features.device.devicelist.a aVar2, boolean z11, boolean z12, boolean z13) {
        this(context, list, aVar, aVar2);
        this.f14956k = z11;
        this.f14958p = z12;
        this.f14959q = z13;
    }
}
