package com.tplink.iot.adapter.smart;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.model.smart.h;
import com.tplink.iot.view.smart.model.EnumDeviceSmartClassifyType;
import com.tplink.iot.view.smart.utils.g;
import com.tplink.iot.view.smart.utils.i;
import com.tplink.iot.viewmodel.smart.DeviceChooseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmartDeviceTaskAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<h> f24705a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceChooseViewModel f24707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f24708d;

    private abstract class a extends RecyclerView.ViewHolder {
        a(View view) {
            super(view);
        }

        public abstract void k(int i11);
    }

    public interface b {
        void Za(@NonNull GroupInfo groupInfo);

        void j5(ThingInfo thingInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f24710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f24711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f24712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private TextView f24713e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f24714f;

        c(View view) {
            super(view);
            this.f24710b = view.findViewById(R.id.rl_smart_settings);
            this.f24711c = (ImageView) view.findViewById(R.id.iv_item_icon);
            this.f24712d = (TextView) view.findViewById(R.id.item_title_hint);
            this.f24713e = (TextView) view.findViewById(R.id.item_info);
            this.f24714f = view.findViewById(R.id.bottom_divider);
        }

        private void n(@Nullable final BaseALIoTDevice baseALIoTDevice) {
            if (baseALIoTDevice != null) {
                this.f24712d.setText(q.h(SmartDeviceTaskAdapter.this.f24706b, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
                q.y(SmartDeviceTaskAdapter.this.f24706b, baseALIoTDevice, this.f24711c);
                this.f24711c.setActivated(true);
                r(q.e(SmartDeviceTaskAdapter.this.f24706b, baseALIoTDevice));
                this.f24710b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.smart.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f24792a.p(baseALIoTDevice, view);
                    }
                });
            }
        }

        private void o(@Nullable final GroupInfo groupInfo) {
            if (groupInfo != null) {
                this.f24712d.setText(t.d(SmartDeviceTaskAdapter.this.f24706b, groupInfo.getName()));
                g.c(groupInfo, this.f24711c);
                this.f24711c.setActivated(true);
                r(t.a(groupInfo));
                this.f24710b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.smart.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f24790a.q(groupInfo, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(BaseALIoTDevice baseALIoTDevice, View view) {
            if (SmartDeviceTaskAdapter.this.f24708d != null) {
                SmartDeviceTaskAdapter.this.f24708d.j5(baseALIoTDevice.getThingDevice().getThingInfo());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(GroupInfo groupInfo, View view) {
            if (SmartDeviceTaskAdapter.this.f24708d != null) {
                SmartDeviceTaskAdapter.this.f24708d.Za(groupInfo);
            }
        }

        private void r(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f24713e.setText("");
                this.f24713e.setVisibility(8);
            } else {
                this.f24713e.setText(str);
                this.f24713e.setVisibility(0);
            }
        }

        @Override // com.tplink.iot.adapter.smart.SmartDeviceTaskAdapter.a
        public void k(int i11) {
            this.f24710b.setOnClickListener(null);
            if (((h) SmartDeviceTaskAdapter.this.f24705a.get(i11)).d() == 2) {
                o(((h) SmartDeviceTaskAdapter.this.f24705a.get(i11)).b());
            } else {
                n(((h) SmartDeviceTaskAdapter.this.f24705a.get(i11)).a());
            }
            int i12 = i11 + 1;
            this.f24714f.setVisibility(((i12 >= SmartDeviceTaskAdapter.this.f24705a.size() || ((h) SmartDeviceTaskAdapter.this.f24705a.get(i12)).d() != 1) && i11 != SmartDeviceTaskAdapter.this.f24705a.size() - 1) ? 0 : 8);
        }
    }

    private class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f24716b;

        d(View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.tv_smart_list_type_name);
            this.f24716b = textView;
            textView.setBackgroundColor(ContextCompat.getColor(textView.getContext(), R.color.kasa_common_background));
        }

        @Override // com.tplink.iot.adapter.smart.SmartDeviceTaskAdapter.a
        public void k(int i11) {
            this.f24716b.setText(((h) SmartDeviceTaskAdapter.this.f24705a.get(i11)).c());
        }
    }

    public SmartDeviceTaskAdapter(Context context, DeviceChooseViewModel deviceChooseViewModel) {
        this.f24706b = context;
        this.f24707c = deviceChooseViewModel;
    }

    private String p() {
        return this.f24706b.getString(R.string.groups);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<h> list = this.f24705a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24705a.get(i11).d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        int i12;
        int i13;
        ((a) viewHolder).k(i11);
        if (viewHolder instanceof c) {
            if (i11 <= 0 || !this.f24705a.get(i11 - 1).e()) {
                if (i11 == this.f24705a.size() - 1 || ((i12 = i11 + 1) < this.f24705a.size() && this.f24705a.get(i12).e())) {
                    com.tplink.libbaseui.base.utils.d.c(viewHolder.itemView);
                    return;
                } else {
                    com.tplink.libbaseui.base.utils.d.f(viewHolder.itemView);
                    return;
                }
            }
            if (i11 == this.f24705a.size() - 1 || ((i13 = i11 + 1) < this.f24705a.size() && this.f24705a.get(i13).e())) {
                com.tplink.libbaseui.base.utils.d.h(viewHolder.itemView);
            } else {
                com.tplink.libbaseui.base.utils.d.j(viewHolder.itemView);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return (i11 == 0 || i11 == 2) ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_item_smart_layout, viewGroup, false)) : new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_smart_list_title, viewGroup, false));
    }

    public void q(@Nullable List<BaseALIoTDevice> list, @Nullable List<GroupInfo> list2) {
        this.f24705a.clear();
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
                        arrayList.add(new h(i.b(this.f24706b, enumDeviceSmartClassifyTypeN), 1));
                        map.put(enumDeviceSmartClassifyTypeN, arrayList);
                    }
                    arrayList.add(new h(baseALIoTDevice, 0));
                }
            }
            Iterator<EnumDeviceSmartClassifyType> it = com.tplink.iot.view.smart.utils.b.SortedDeviceActionClassifyTypeList.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = (ArrayList) map.remove(it.next());
                if (arrayList2 != null) {
                    Collections.sort(arrayList2, h.f46671e);
                    this.f24705a.addAll(arrayList2);
                }
            }
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                List list3 = (List) map.remove((EnumDeviceSmartClassifyType) it2.next());
                if (list3 != null) {
                    Collections.sort(list3, h.f46671e);
                    this.f24705a.addAll(list3);
                }
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new h(p(), 1));
            Iterator<GroupInfo> it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(new h(it3.next(), 2));
            }
            Collections.sort(arrayList3, h.f46671e);
            this.f24705a.addAll(arrayList3);
        }
        notifyDataSetChanged();
    }

    public void r(b bVar) {
        this.f24708d = bVar;
    }
}
