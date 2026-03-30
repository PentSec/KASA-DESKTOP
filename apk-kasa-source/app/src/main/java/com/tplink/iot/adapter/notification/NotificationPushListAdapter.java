package com.tplink.iot.adapter.notification;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.adapter.notification.NotificationPushListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.Module;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import vv.c;

/* JADX INFO: compiled from: NotificationPushListAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00026\u001dB)\u0012\u0006\u0010!\u001a\u00020\u001c\u0012\u0018\b\u0002\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\n0\"j\b\u0012\u0004\u0012\u00020\n`#¢\u0006\u0004\b4\u00105J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019R\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R2\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\n0\"j\b\u0012\u0004\u0012\u00020\n`#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00067"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter$MultiCheckMarkViewHolder;", "", "mDeviceIdMD5", "Lpf0/j;", "t", "", "Lcom/tplink/libtapocameranetwork/model/Module;", "p", "Lcom/tplink/libtapocameranetwork/model/PushEventItem;", "mPushList", "v", "pushEventName", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "n", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "holder", "position", "q", "getItemCount", "Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter$a;", "onItemClickedListener", "u", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "o", "()Ljava/util/ArrayList;", "setMPushEventList", "(Ljava/util/ArrayList;)V", "mPushEventList", "c", "Ljava/util/List;", "mPushEventOrder", "d", "Ljava/lang/String;", "deviceIdMD5", "e", "Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter$a;", "mOnItemClickedListener", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;)V", "MultiCheckMarkViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationPushListAdapter extends RecyclerView.Adapter<MultiCheckMarkViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ArrayList<PushEventItem> mPushEventList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends Module> mPushEventOrder;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a mOnItemClickedListener;

    /* JADX INFO: compiled from: NotificationPushListAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter$MultiCheckMarkViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "titleView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "checkIcon", "Landroid/util/SparseArray;", "Landroid/view/View;", "c", "Landroid/util/SparseArray;", "views", "view", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class MultiCheckMarkViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TextView titleView;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ImageView checkIcon;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final SparseArray<View> views;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultiCheckMarkViewHolder(View view) {
            super(view);
            j.h(view, "view");
            View viewFindViewById = this.itemView.findViewById(R.id.tv_title);
            j.g(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
            this.titleView = (TextView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.iv_check);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.iv_check)");
            this.checkIcon = (ImageView) viewFindViewById2;
            this.views = new SparseArray<>();
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ImageView getCheckIcon() {
            return this.checkIcon;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final TextView getTitleView() {
            return this.titleView;
        }
    }

    /* JADX INFO: compiled from: NotificationPushListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter$a;", "", "", "checked", "", "pushType", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(boolean z11, String str);
    }

    public /* synthetic */ NotificationPushListAdapter(Context context, ArrayList arrayList, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? new ArrayList() : arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(NotificationPushListAdapter this$0, MultiCheckMarkViewHolder holder, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(holder, "$holder");
        a aVar = this$0.mOnItemClickedListener;
        if (aVar != null) {
            aVar.a(holder.getCheckIcon().getVisibility() != 0, this$0.mPushEventList.get(i11).getName());
        }
        holder.getCheckIcon().setVisibility(holder.getCheckIcon().getVisibility() == 0 ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mPushEventList.size();
    }

    public final void n(String pushEventName, String enabled) {
        Object next;
        j.h(pushEventName, "pushEventName");
        j.h(enabled, "enabled");
        Iterator<T> it = this.mPushEventList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (j.c(((PushEventItem) next).getName(), pushEventName)) {
                    break;
                }
            }
        }
        PushEventItem pushEventItem = (PushEventItem) next;
        if (pushEventItem == null) {
            return;
        }
        pushEventItem.setEnabled(enabled);
    }

    public final ArrayList<PushEventItem> o() {
        return this.mPushEventList;
    }

    public final List<Module> p() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Module.RING);
        arrayList.add(Module.MOTION_DETECTION);
        arrayList.add(Module.PEOPLE_DETECTION);
        arrayList.add(Module.PET_DETECTION);
        arrayList.add(Module.VEHICLE_DETECTION);
        arrayList.add(Module.PACKAGE_DETECTION);
        arrayList.add(Module.EXPRESSION_DETECTION);
        arrayList.add(Module.HPR_DETECTION);
        arrayList.add(Module.INTRUSION_DETECTION);
        arrayList.add(Module.LINE_CROSSING_DETECTION);
        arrayList.add(Module.TAMPER_DETECTION);
        arrayList.add(Module.SOUND_DETECTION);
        arrayList.add(Module.GLASS_DETECTION);
        arrayList.add(Module.BARK_DETECTION);
        arrayList.add(Module.MEOW_DETECTION);
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final MultiCheckMarkViewHolder holder, final int i11) {
        String string;
        Context context;
        int i12;
        j.h(holder, "holder");
        holder.getCheckIcon().setVisibility(j.c(this.mPushEventList.get(i11).getEnabled(), Switch.ON.getValue()) ? 0 : 4);
        TextView titleView = holder.getTitleView();
        String name = this.mPushEventList.get(i11).getName();
        if (j.c(name, Module.MOTION_DETECTION.getValue())) {
            string = this.mContext.getString(R.string.mode_motion_detection);
        } else if (j.c(name, Module.PEOPLE_DETECTION.getValue())) {
            string = this.mContext.getString(R.string.tapo_care_person_detection);
        } else if (j.c(name, Module.PET_DETECTION.getValue())) {
            if (c.N(m.p(this.deviceIdMD5))) {
                context = this.mContext;
                i12 = R.string.ai_detection_animal_detection;
            } else {
                context = this.mContext;
                i12 = R.string.pet_detection;
            }
            string = context.getString(i12);
        } else {
            string = j.c(name, Module.VEHICLE_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_video_vehicle) : j.c(name, Module.MEOW_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_meow_detection) : j.c(name, Module.BARK_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_bark_detection) : j.c(name, Module.GLASS_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_glass_detection) : j.c(name, Module.ALARM_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_smoke_alarm_detection) : j.c(name, Module.EXPRESSION_DETECTION.getValue()) ? this.mContext.getString(R.string.expression_detection) : j.c(name, Module.HPR_DETECTION.getValue()) ? this.mContext.getString(R.string.hpr_detection) : j.c(name, Module.TAMPER_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_video_tampering) : j.c(name, Module.SOUND_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_detection_baby_crying_detection) : j.c(name, Module.LINE_CROSSING_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_line_crossing) : j.c(name, Module.INTRUSION_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_area_intrusion) : j.c(name, Module.PACKAGE_DETECTION.getValue()) ? this.mContext.getString(R.string.package_detection_title) : j.c(name, Module.RING.getValue()) ? this.mContext.getString(R.string.ring) : "";
        }
        titleView.setText(string);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: np.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationPushListAdapter.r(this.f83608a, holder, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public MultiCheckMarkViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_multi_check_mark, parent, false);
        j.g(viewInflate, "from(mContext).inflate(R…heck_mark, parent, false)");
        return new MultiCheckMarkViewHolder(viewInflate);
    }

    public final void t(String mDeviceIdMD5) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        this.deviceIdMD5 = mDeviceIdMD5;
    }

    public final void u(a onItemClickedListener) {
        j.h(onItemClickedListener, "onItemClickedListener");
        this.mOnItemClickedListener = onItemClickedListener;
    }

    public final void v(List<PushEventItem> mPushList) {
        j.h(mPushList, "mPushList");
        List<PushEventItem> list = mPushList;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PushEventItem) it.next()).getName());
        }
        List listO0 = CollectionsKt___CollectionsKt.o0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        List<Module> listP = p();
        this.mPushEventOrder = listP;
        if (listP == null) {
            j.y("mPushEventOrder");
            listP = null;
        }
        int size = listP.size();
        for (int i11 = 0; i11 < size; i11++) {
            List<? extends Module> list2 = this.mPushEventOrder;
            if (list2 == null) {
                j.y("mPushEventOrder");
                list2 = null;
            }
            if (listO0.contains(list2.get(i11).getValue())) {
                List<? extends Module> list3 = this.mPushEventOrder;
                if (list3 == null) {
                    j.y("mPushEventOrder");
                    list3 = null;
                }
                arrayList2.add(mPushList.get(listO0.indexOf(list3.get(i11).getValue())));
            }
        }
        this.mPushEventList.clear();
        this.mPushEventList.addAll(arrayList2);
        notifyDataSetChanged();
    }

    public NotificationPushListAdapter(Context mContext, ArrayList<PushEventItem> mPushEventList) {
        j.h(mContext, "mContext");
        j.h(mPushEventList, "mPushEventList");
        this.mContext = mContext;
        this.mPushEventList = mPushEventList;
    }
}
