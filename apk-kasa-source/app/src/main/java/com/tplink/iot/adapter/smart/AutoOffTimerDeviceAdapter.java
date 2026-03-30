package com.tplink.iot.adapter.smart;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.adapter.smart.AutoOffTimerDeviceAdapter;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.model.smart.h;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.ThingDevice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AutoOffTimerDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u001a\u001f\"'B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b%\u0010&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\u0016\u0010\u0015\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003J\u0010\u0010\u0018\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "", "q", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "deviceBean", "p", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lpf0/j;", "onBindViewHolder", "getItemViewType", "getItemCount", "thingInfoList", "r", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$b;", "deviceListener", "s", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "", "Lcom/tplink/iot/model/smart/h;", "b", "Ljava/util/List;", "mData", "c", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$b;", "deviceItemClickListener", "<init>", "(Landroid/content/Context;)V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffTimerDeviceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<h> mData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b deviceItemClickListener;

    /* JADX INFO: compiled from: AutoOffTimerDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b¢\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "position", "Lpf0/j;", "k", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private abstract class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AutoOffTimerDeviceAdapter f24648a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AutoOffTimerDeviceAdapter autoOffTimerDeviceAdapter, View itemView) {
            super(itemView);
            j.h(itemView, "itemView");
            this.f24648a = autoOffTimerDeviceAdapter;
        }

        public abstract void k(int i11);
    }

    /* JADX INFO: compiled from: AutoOffTimerDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$b;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "bean", "Lpf0/j;", "B5", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void B5(ThingInfo thingInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AutoOffTimerDeviceAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$c;", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$a;", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;", "", "position", "Lpf0/j;", "k", "Landroid/view/View;", "b", "Landroid/view/View;", "mTaskItem", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "mTaskIcon", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "mTaskName", "e", "mDescription", "f", "mBottomDivider", "itemView", "<init>", "(Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    final class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final View mTaskItem;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ImageView mTaskIcon;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final TextView mTaskName;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final TextView mDescription;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final View mBottomDivider;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AutoOffTimerDeviceAdapter f24654g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AutoOffTimerDeviceAdapter autoOffTimerDeviceAdapter, View itemView) {
            super(autoOffTimerDeviceAdapter, itemView);
            j.h(itemView, "itemView");
            this.f24654g = autoOffTimerDeviceAdapter;
            View viewFindViewById = itemView.findViewById(R.id.rl_smart_settings);
            j.g(viewFindViewById, "itemView.findViewById(R.id.rl_smart_settings)");
            this.mTaskItem = viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.iv_item_icon);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.iv_item_icon)");
            this.mTaskIcon = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.item_title_hint);
            j.g(viewFindViewById3, "itemView.findViewById(R.id.item_title_hint)");
            this.mTaskName = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.item_info);
            j.g(viewFindViewById4, "itemView.findViewById(R.id.item_info)");
            this.mDescription = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.bottom_divider);
            j.g(viewFindViewById5, "itemView.findViewById(R.id.bottom_divider)");
            this.mBottomDivider = viewFindViewById5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(AutoOffTimerDeviceAdapter this$0, BaseALIoTDevice baseALIoTDevice, View view) {
            ThingDevice thingDevice;
            j.h(this$0, "this$0");
            b bVar = this$0.deviceItemClickListener;
            if (bVar != null) {
                bVar.B5((baseALIoTDevice == null || (thingDevice = baseALIoTDevice.getThingDevice()) == null) ? null : thingDevice.getThingInfo());
            }
        }

        @Override // com.tplink.iot.adapter.smart.AutoOffTimerDeviceAdapter.a
        public void k(int i11) {
            final BaseALIoTDevice baseALIoTDeviceA = ((h) this.f24654g.mData.get(i11)).a();
            if (baseALIoTDeviceA != null) {
                this.mTaskName.setText(q.h(this.f24654g.mContext, baseALIoTDeviceA.getDeviceType(), baseALIoTDeviceA.getDeviceName(), baseALIoTDeviceA.getDeviceModel()));
                q.s(this.f24654g.mContext, baseALIoTDeviceA, this.mTaskIcon);
                String strE = q.e(this.f24654g.mContext, baseALIoTDeviceA);
                if (TextUtils.isEmpty(strE)) {
                    this.mDescription.setVisibility(8);
                } else {
                    this.mDescription.setVisibility(0);
                    this.mDescription.setText(strE);
                }
            }
            int i12 = i11 + 1;
            this.mBottomDivider.setVisibility((i12 >= this.f24654g.mData.size() || ((h) this.f24654g.mData.get(i12)).d() != 1) ? 0 : 8);
            View view = this.mTaskItem;
            final AutoOffTimerDeviceAdapter autoOffTimerDeviceAdapter = this.f24654g;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.smart.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AutoOffTimerDeviceAdapter.c.m(autoOffTimerDeviceAdapter, baseALIoTDeviceA, view2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: AutoOffTimerDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$d;", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$a;", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;", "", "position", "Lpf0/j;", "k", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mtv", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final TextView mtv;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AutoOffTimerDeviceAdapter f24656c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AutoOffTimerDeviceAdapter autoOffTimerDeviceAdapter, View itemView) {
            super(autoOffTimerDeviceAdapter, itemView);
            j.h(itemView, "itemView");
            this.f24656c = autoOffTimerDeviceAdapter;
            View viewFindViewById = itemView.findViewById(R.id.tv_smart_list_type_name);
            j.g(viewFindViewById, "itemView.findViewById(R.….tv_smart_list_type_name)");
            this.mtv = (TextView) viewFindViewById;
        }

        @Override // com.tplink.iot.adapter.smart.AutoOffTimerDeviceAdapter.a
        public void k(int i11) {
            this.mtv.setText(((h) this.f24656c.mData.get(i11)).c());
        }
    }

    public AutoOffTimerDeviceAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
        this.mData = new ArrayList();
    }

    private final String p(BaseALIoTDevice deviceBean) {
        if (deviceBean.isKasaBulb()) {
            return this.mContext.getString(R.string.iot_bulbs);
        }
        if (qz.a.c(deviceBean)) {
            return this.mContext.getString(R.string.iot_plugs);
        }
        if (qz.a.f(deviceBean)) {
            return this.mContext.getString(R.string.iot_switches);
        }
        return null;
    }

    private final List<String> q() {
        String string = this.mContext.getString(R.string.iot_bulbs);
        j.g(string, "mContext.getString(R.string.iot_bulbs)");
        String string2 = this.mContext.getString(R.string.iot_plugs);
        j.g(string2, "mContext.getString(R.string.iot_plugs)");
        String string3 = this.mContext.getString(R.string.iot_switches);
        j.g(string3, "mContext.getString(R.string.iot_switches)");
        return r.l(string, string2, string3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.mData.get(position).d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        j.h(holder, "holder");
        ((a) holder).k(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_item_smart_layout, parent, false);
            j.g(viewInflate, "from(parent.context)\n   …rt_layout, parent, false)");
            return new c(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_smart_list_title, parent, false);
        j.g(viewInflate2, "from(parent.context)\n   …ist_title, parent, false)");
        return new d(this, viewInflate2);
    }

    public final void r(List<? extends BaseALIoTDevice> list) {
        String strP;
        this.mData.clear();
        HashMap map = new HashMap();
        List<? extends BaseALIoTDevice> list2 = list;
        if (!(list2 == null || list2.isEmpty())) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.isSupportIoTCloud()) {
                    if ((baseALIoTDevice.getEnumDeviceType() != null && com.tplink.iot.view.smart.utils.b.AutoOffTimerDeviceTypeList.contains(baseALIoTDevice.getEnumDeviceType())) && (strP = p(baseALIoTDevice)) != null) {
                        List list3 = (List) map.get(strP);
                        List list4 = list3;
                        if (list3 == null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new h(strP, 1));
                            map.put(strP, arrayList);
                            list4 = arrayList;
                        }
                        list4.add(new h(baseALIoTDevice, 0));
                    }
                }
            }
            Iterator<String> it = q().iterator();
            while (it.hasNext()) {
                List list5 = (List) map.get(it.next());
                if (list5 != null) {
                    this.mData.addAll(list5);
                }
            }
        }
        notifyDataSetChanged();
    }

    public final void s(b bVar) {
        this.deviceItemClickListener = bVar;
    }
}
