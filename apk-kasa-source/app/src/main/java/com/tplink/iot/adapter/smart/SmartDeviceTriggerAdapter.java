package com.tplink.iot.adapter.smart;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.model.smart.h;
import com.tplink.iot.view.smart.model.EnumDeviceSmartClassifyType;
import com.tplink.iot.view.smart.utils.i;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmartDeviceTriggerAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<h> f24718a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f24720c;

    private abstract class a extends RecyclerView.ViewHolder {
        a(View view) {
            super(view);
        }

        public abstract void k(int i11);
    }

    public interface b {
        void h6(ThingInfo thingInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f24722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f24723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f24724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private TextView f24725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f24726f;

        c(View view) {
            super(view);
            this.f24722b = view.findViewById(R.id.rl_smart_settings);
            this.f24723c = (ImageView) view.findViewById(R.id.iv_item_icon);
            this.f24724d = (TextView) view.findViewById(R.id.item_title_hint);
            this.f24725e = (TextView) view.findViewById(R.id.item_info);
            this.f24726f = view.findViewById(R.id.bottom_divider);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(BaseALIoTDevice baseALIoTDevice, View view) {
            if (SmartDeviceTriggerAdapter.this.f24720c == null || baseALIoTDevice == null || baseALIoTDevice.getThingDevice() == null) {
                return;
            }
            SmartDeviceTriggerAdapter.this.f24720c.h6(baseALIoTDevice.getThingDevice().getThingInfo());
        }

        private void n(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f24725e.setText("");
                this.f24725e.setVisibility(8);
            } else {
                this.f24725e.setText(str);
                this.f24725e.setVisibility(0);
            }
        }

        @Override // com.tplink.iot.adapter.smart.SmartDeviceTriggerAdapter.a
        public void k(int i11) {
            final BaseALIoTDevice baseALIoTDeviceA = ((h) SmartDeviceTriggerAdapter.this.f24718a.get(i11)).a();
            if (baseALIoTDeviceA != null) {
                this.f24724d.setText(q.h(SmartDeviceTriggerAdapter.this.f24719b, baseALIoTDeviceA.getDeviceType(), baseALIoTDeviceA.getDeviceName(), baseALIoTDeviceA.getDeviceModel()));
                q.y(SmartDeviceTriggerAdapter.this.f24719b, baseALIoTDeviceA, this.f24723c);
                this.f24723c.setActivated(true);
                n(q.e(SmartDeviceTriggerAdapter.this.f24719b, baseALIoTDeviceA));
            }
            int i12 = i11 + 1;
            this.f24726f.setVisibility(((i12 >= SmartDeviceTriggerAdapter.this.f24718a.size() || ((h) SmartDeviceTriggerAdapter.this.f24718a.get(i12)).d() != 1) && i11 != SmartDeviceTriggerAdapter.this.f24718a.size() - 1) ? 0 : 8);
            this.f24722b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.smart.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24794a.m(baseALIoTDeviceA, view);
                }
            });
        }
    }

    private class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f24728b;

        d(View view) {
            super(view);
            this.f24728b = (TextView) view.findViewById(R.id.tv_smart_list_type_name);
        }

        @Override // com.tplink.iot.adapter.smart.SmartDeviceTriggerAdapter.a
        public void k(int i11) {
            this.f24728b.setText(((h) SmartDeviceTriggerAdapter.this.f24718a.get(i11)).c());
            TextView textView = this.f24728b;
            textView.setBackgroundColor(ContextCompat.getColor(textView.getContext(), R.color.kasa_common_background));
        }
    }

    public SmartDeviceTriggerAdapter(Context context) {
        this.f24719b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<h> list = this.f24718a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24718a.get(i11).d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        int i12;
        int i13;
        ((a) viewHolder).k(i11);
        if (viewHolder instanceof c) {
            if (i11 <= 0 || !this.f24718a.get(i11 - 1).e()) {
                if (i11 == this.f24718a.size() - 1 || ((i12 = i11 + 1) < this.f24718a.size() && this.f24718a.get(i12).e())) {
                    com.tplink.libbaseui.base.utils.d.c(viewHolder.itemView);
                    return;
                } else {
                    com.tplink.libbaseui.base.utils.d.f(viewHolder.itemView);
                    return;
                }
            }
            if (i11 == this.f24718a.size() - 1 || ((i13 = i11 + 1) < this.f24718a.size() && this.f24718a.get(i13).e())) {
                com.tplink.libbaseui.base.utils.d.h(viewHolder.itemView);
            } else {
                com.tplink.libbaseui.base.utils.d.j(viewHolder.itemView);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_item_smart_layout, viewGroup, false)) : new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_smart_list_title, viewGroup, false));
    }

    public void p(List<BaseALIoTDevice> list) {
        this.f24718a.clear();
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                String category = baseALIoTDevice.getCategory();
                EnumIoTCategory enumIoTCategoryFromString = EnumIoTCategory.fromString(category);
                if (category != null && enumIoTCategoryFromString != null) {
                    EnumDeviceSmartClassifyType enumDeviceSmartClassifyTypeN = com.tplink.iot.view.smart.utils.h.n(enumIoTCategoryFromString, baseALIoTDevice.getDeviceModel());
                    ArrayList arrayList = (ArrayList) map.get(enumDeviceSmartClassifyTypeN);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        arrayList.add(new h(i.b(this.f24719b, enumDeviceSmartClassifyTypeN), 1));
                        map.put(enumDeviceSmartClassifyTypeN, arrayList);
                    }
                    arrayList.add(new h(baseALIoTDevice, 0));
                }
            }
            Iterator<EnumDeviceSmartClassifyType> it = (m.i() ? com.tplink.iot.view.smart.utils.b.SortedDeviceTriggerClassifyTypeListKasaBuild : com.tplink.iot.view.smart.utils.b.SortedDeviceTriggerClassifyTypeList).iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = (ArrayList) map.remove(it.next());
                if (arrayList2 != null) {
                    Collections.sort(arrayList2, h.f46671e);
                    this.f24718a.addAll(arrayList2);
                }
            }
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                List list2 = (List) map.remove((EnumDeviceSmartClassifyType) it2.next());
                if (list2 != null) {
                    Collections.sort(list2, h.f46671e);
                    this.f24718a.addAll(list2);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void q(b bVar) {
        this.f24720c = bVar;
    }
}
