package com.tplink.iot.adapter.camera;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.adapter.camera.EventTypeListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.AlarmType;
import com.tplink.libtapocameranetwork.model.Module;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import vv.c;

/* JADX INFO: compiled from: EventTypeListAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 4B)\u0012\u0006\u0010$\u001a\u00020\u001f\u0012\u0018\b\u0002\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b2\u00103J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u001e\u0010\u000e\u001a\u00020\r2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005J\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tJ\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\b\u0010\u001b\u001a\u00020\u000bH\u0016J\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R2\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/tplink/iot/adapter/camera/EventTypeListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/camera/EventTypeListAdapter$SingleCheckMarkViewHolder;", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/AlarmType;", "Lkotlin/collections/ArrayList;", "typeList", "", "t", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "o", "Lpf0/j;", "u", "string", "v", "detectionName", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "n", "Landroid/view/ViewGroup;", "parent", "viewType", "s", "holder", "position", "q", "getItemCount", "Lcom/tplink/iot/adapter/camera/EventTypeListAdapter$a;", "onItemClickedListener", "w", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "b", "Ljava/util/ArrayList;", "p", "()Ljava/util/ArrayList;", "setMTypeList", "(Ljava/util/ArrayList;)V", "mTypeList", "c", "Lcom/tplink/iot/adapter/camera/EventTypeListAdapter$a;", "mOnItemClickedListener", "d", "Ljava/lang/String;", "deviceIdMd5", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;)V", "SingleCheckMarkViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EventTypeListAdapter extends RecyclerView.Adapter<SingleCheckMarkViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ArrayList<AlarmType> mTypeList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mOnItemClickedListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMd5;

    /* JADX INFO: compiled from: EventTypeListAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/adapter/camera/EventTypeListAdapter$SingleCheckMarkViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "l", "()Landroid/widget/ImageView;", "iconView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "m", "()Landroid/widget/TextView;", "titleView", "c", "k", "checkIcon", "Landroid/util/SparseArray;", "Landroid/view/View;", "d", "Landroid/util/SparseArray;", "views", "view", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class SingleCheckMarkViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ImageView iconView;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final TextView titleView;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ImageView checkIcon;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final SparseArray<View> views;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleCheckMarkViewHolder(View view) {
            super(view);
            j.h(view, "view");
            View viewFindViewById = this.itemView.findViewById(R.id.iv_icon);
            j.g(viewFindViewById, "itemView.findViewById(R.id.iv_icon)");
            this.iconView = (ImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.tv_title);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.tv_title)");
            this.titleView = (TextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.iv_check);
            j.g(viewFindViewById3, "itemView.findViewById(R.id.iv_check)");
            this.checkIcon = (ImageView) viewFindViewById3;
            this.views = new SparseArray<>();
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ImageView getCheckIcon() {
            return this.checkIcon;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final ImageView getIconView() {
            return this.iconView;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final TextView getTitleView() {
            return this.titleView;
        }
    }

    /* JADX INFO: compiled from: EventTypeListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/adapter/camera/EventTypeListAdapter$a;", "", "", "checked", "", "eventType", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(boolean z11, String str);
    }

    public EventTypeListAdapter(Context mContext, ArrayList<AlarmType> mTypeList) {
        j.h(mContext, "mContext");
        j.h(mTypeList, "mTypeList");
        this.mContext = mContext;
        this.mTypeList = mTypeList;
    }

    private final int o(String name) {
        if (j.c(name, Module.MOTION_DETECTION.getValue())) {
            return 2131233761;
        }
        if (j.c(name, Module.PERSON_DETECTION.getValue())) {
            return 2131233764;
        }
        if (j.c(name, Module.PET_DETECTION.getValue())) {
            return 2131233765;
        }
        if (j.c(name, Module.VEHICLE_DETECTION.getValue())) {
            return 2131233768;
        }
        if (j.c(name, Module.MEOW_DETECTION.getValue())) {
            return 2131233759;
        }
        if (j.c(name, Module.BARK_DETECTION.getValue())) {
            return 2131233755;
        }
        if (j.c(name, Module.GLASS_DETECTION.getValue())) {
            return 2131233757;
        }
        if (j.c(name, Module.ALARM_DETECTION.getValue())) {
            return 2131233766;
        }
        if (j.c(name, Module.TAMPER_DETECTION.getValue())) {
            return 2131233767;
        }
        if (j.c(name, Module.SOUND_DETECTION.getValue())) {
            return 2131233754;
        }
        if (j.c(name, Module.LINE_CROSSING_DETECTION.getValue())) {
            return 2131233758;
        }
        return j.c(name, Module.INTRUSION_DETECTION.getValue()) ? 2131233753 : 2131233761;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(EventTypeListAdapter this$0, SingleCheckMarkViewHolder holder, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(holder, "$holder");
        a aVar = this$0.mOnItemClickedListener;
        if (aVar != null) {
            aVar.a(holder.getCheckIcon().getVisibility() != 0, this$0.mTypeList.get(i11).getName());
        }
        holder.getCheckIcon().setVisibility(holder.getCheckIcon().getVisibility() == 0 ? 8 : 0);
    }

    private final Collection<AlarmType> t(ArrayList<AlarmType> typeList) {
        Iterator<AlarmType> it = typeList.iterator();
        j.g(it, "typeList.iterator()");
        while (it.hasNext()) {
            AlarmType next = it.next();
            j.g(next, "ite.next()");
            if (j.c(Module.ALARM_DETECTION.getValue(), next.getName())) {
                it.remove();
            }
        }
        return typeList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mTypeList.size();
    }

    public final void n(String detectionName, String enabled) {
        Object next;
        j.h(detectionName, "detectionName");
        j.h(enabled, "enabled");
        Iterator<T> it = this.mTypeList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (j.c(((AlarmType) next).getName(), detectionName)) {
                    break;
                }
            }
        }
        AlarmType alarmType = (AlarmType) next;
        if (alarmType == null) {
            return;
        }
        alarmType.setEnabled(enabled);
    }

    public final ArrayList<AlarmType> p() {
        return this.mTypeList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final SingleCheckMarkViewHolder holder, final int i11) {
        String string;
        Context context;
        int i12;
        j.h(holder, "holder");
        holder.getCheckIcon().setVisibility(j.c(this.mTypeList.get(i11).getEnabled(), Switch.ON.getValue()) ? 0 : 4);
        TextView titleView = holder.getTitleView();
        String name = this.mTypeList.get(i11).getName();
        if (j.c(name, Module.MOTION_DETECTION.getValue())) {
            string = this.mContext.getString(R.string.mode_motion_detection);
        } else if (j.c(name, Module.PERSON_DETECTION.getValue())) {
            string = this.mContext.getString(R.string.tapo_care_person_detection);
        } else if (j.c(name, Module.PET_DETECTION.getValue())) {
            if (c.N(m.p(this.deviceIdMd5))) {
                context = this.mContext;
                i12 = R.string.ai_detection_animal_detection;
            } else {
                context = this.mContext;
                i12 = R.string.pet_detection;
            }
            string = context.getString(i12);
        } else {
            string = j.c(name, Module.VEHICLE_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_video_vehicle) : j.c(name, Module.MEOW_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_meow_detection) : j.c(name, Module.BARK_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_bark_detection) : j.c(name, Module.GLASS_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_glass_detection) : j.c(name, Module.ALARM_DETECTION.getValue()) ? this.mContext.getString(R.string.ai_smoke_alarm_detection) : j.c(name, Module.EXPRESSION_DETECTION.getValue()) ? this.mContext.getString(R.string.expression_detection) : j.c(name, Module.HPR_DETECTION.getValue()) ? this.mContext.getString(R.string.hpr_detection) : j.c(name, Module.TAMPER_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_video_tampering) : j.c(name, Module.SOUND_DETECTION.getValue()) ? this.mContext.getString(R.string.smart_trigger_camera_baby_crying_detected) : j.c(name, Module.LINE_CROSSING_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_line_crossing) : j.c(name, Module.INTRUSION_DETECTION.getValue()) ? this.mContext.getString(R.string.setting_area_intrusion) : "";
        }
        titleView.setText(string);
        holder.getIconView().setImageResource(o(this.mTypeList.get(i11).getName()));
        holder.getIconView().setVisibility(0);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EventTypeListAdapter.r(this.f75300a, holder, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public SingleCheckMarkViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_multi_check_mark, parent, false);
        j.g(viewInflate, "from(mContext).inflate(R…heck_mark, parent, false)");
        return new SingleCheckMarkViewHolder(viewInflate);
    }

    public final void u(ArrayList<AlarmType> typeList) {
        j.h(typeList, "typeList");
        this.mTypeList.clear();
        this.mTypeList.addAll(t(typeList));
        notifyDataSetChanged();
    }

    public final void v(String string) {
        j.h(string, "string");
        this.deviceIdMd5 = string;
    }

    public final void w(a onItemClickedListener) {
        j.h(onItemClickedListener, "onItemClickedListener");
        this.mOnItemClickedListener = onItemClickedListener;
    }

    public /* synthetic */ EventTypeListAdapter(Context context, ArrayList arrayList, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? new ArrayList() : arrayList);
    }
}
