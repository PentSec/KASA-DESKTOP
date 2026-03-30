package com.tplink.iot.robot.setting.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.databinding.ItemRobotReportBinding;
import com.tplink.iot.databinding.ItemRobotReportPeriodBinding;
import com.tplink.iot.robot.setting.adapter.RobotCleaningReportAdapter;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import e00.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: RobotCleaningReportAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001d)*B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'J\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\"\u0010\f\u001a\u00020\u00062\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bJ\u001c\u0010\u000f\u001a\u00020\u00062\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rJ\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\tH\u0017J\b\u0010\u0017\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\tR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R*\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotCleaningReportAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "", "dataList", "Lpf0/j;", "t", "Lkotlin/Function2;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "onItemClickListener", "u", "Lkotlin/Function1;", "onItemRemoveListener", "v", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "getItemCount", "getItemViewType", "value", "", "p", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "b", "Ljava/util/List;", "c", "Lyf0/p;", "d", "Lyf0/l;", "<init>", "(Landroid/content/Context;)V", "e", "PeriodViewHolder", "ReportViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCleaningReportAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<Object> dataList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p<? super Integer, ? super CleanRecord, j> onItemClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, j> onItemRemoveListener;

    /* JADX INFO: compiled from: RobotCleaningReportAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotCleaningReportAdapter$PeriodViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotReportPeriodBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotReportPeriodBinding;", "k", "()Lcom/tplink/iot/databinding/ItemRobotReportPeriodBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemRobotReportPeriodBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class PeriodViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotReportPeriodBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PeriodViewHolder(ItemRobotReportPeriodBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemRobotReportPeriodBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX INFO: compiled from: RobotCleaningReportAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotCleaningReportAdapter$ReportViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotReportBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotReportBinding;", "k", "()Lcom/tplink/iot/databinding/ItemRobotReportBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemRobotReportBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ReportViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotReportBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReportViewHolder(ItemRobotReportBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemRobotReportBinding getBinding() {
            return this.binding;
        }
    }

    public RobotCleaningReportAdapter(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.dataList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(RobotCleaningReportAdapter this$0, CleanRecord record, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(record, "$record");
        p<? super Integer, ? super CleanRecord, j> pVar = this$0.onItemClickListener;
        if (pVar != null) {
            pVar.mo6invoke(Integer.valueOf(record.getRecordIndex()), record);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(final RobotCleaningReportAdapter this$0, final CleanRecord record, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(record, "$record");
        ArrayList arrayList = new ArrayList();
        String string = this$0.context.getString(R.string.common_delete);
        kotlin.jvm.internal.j.g(string, "context.getString(R.string.common_delete)");
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.j.g(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        arrayList.add(upperCase);
        c1 c1Var = new c1((Activity) this$0.context, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(ContextCompat.getColor(this$0.context, R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: ju.c
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i11) {
                RobotCleaningReportAdapter.s(this.f80280a, record, view2, i11);
            }
        });
        c1Var.j(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(RobotCleaningReportAdapter this$0, CleanRecord record, View view, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(record, "$record");
        l<? super Integer, j> lVar = this$0.onItemRemoveListener;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(record.getRecordIndex()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !(this.dataList.get(position) instanceof CleanRecord) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        String string;
        kotlin.jvm.internal.j.h(holder, "holder");
        if (holder instanceof PeriodViewHolder) {
            Object obj = this.dataList.get(i11);
            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type kotlin.String");
            ((PeriodViewHolder) holder).getBinding().f36654a.setText((String) obj);
            return;
        }
        if (holder instanceof ReportViewHolder) {
            Object obj2 = this.dataList.get(i11);
            kotlin.jvm.internal.j.f(obj2, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord");
            final CleanRecord cleanRecord = (CleanRecord) obj2;
            ItemRobotReportBinding binding = ((ReportViewHolder) holder).getBinding();
            binding.d(Boolean.valueOf(cleanRecord.getDustCollection()));
            int taskType = cleanRecord.getTaskType();
            int value = RobotCleanModeType.StandardType.INSTANCE.getValue();
            int i12 = R.drawable.ic_cleaning_whole_house;
            if (taskType == value) {
                string = this.context.getString(R.string.robot_everywhere_cleaning);
                kotlin.jvm.internal.j.g(string, "context.getString(R.stri…obot_everywhere_cleaning)");
            } else {
                if (taskType == RobotCleanModeType.PoseType.INSTANCE.getValue()) {
                    string = this.context.getString(R.string.robot_spot_cleaning);
                    kotlin.jvm.internal.j.g(string, "context.getString(R.string.robot_spot_cleaning)");
                } else if (taskType == RobotCleanModeType.WallType.INSTANCE.getValue()) {
                    string = this.context.getString(R.string.robot_spot_cleaning);
                    kotlin.jvm.internal.j.g(string, "context.getString(R.string.robot_spot_cleaning)");
                } else if (taskType == RobotCleanModeType.RoomType.INSTANCE.getValue()) {
                    string = this.context.getString(R.string.robot_room_cleaning);
                    kotlin.jvm.internal.j.g(string, "context.getString(R.string.robot_room_cleaning)");
                    i12 = R.drawable.ic_robot_room_clean;
                } else if (taskType == RobotCleanModeType.CustomType.INSTANCE.getValue()) {
                    string = this.context.getString(R.string.robot_custom_cleaning2);
                    kotlin.jvm.internal.j.g(string, "context.getString(R.string.robot_custom_cleaning2)");
                    i12 = R.drawable.ic_robot_custom_clean;
                } else if (taskType == RobotCleanModeType.AreaType.INSTANCE.getValue()) {
                    string = this.context.getString(R.string.robot_zone_cleaning);
                    kotlin.jvm.internal.j.g(string, "context.getString(R.string.robot_zone_cleaning)");
                    i12 = R.drawable.ic_robot_area_clean;
                } else {
                    string = this.context.getString(R.string.robot_everywhere_cleaning);
                    kotlin.jvm.internal.j.g(string, "context.getString(R.stri…obot_everywhere_cleaning)");
                }
                i12 = R.drawable.ic_spot_cleaning;
            }
            binding.f36641f.setImageResource(i12);
            binding.f36645o.setText(string);
            AppCompatImageView ivError = binding.f36640e;
            kotlin.jvm.internal.j.g(ivError, "ivError");
            ivError.setVisibility(cleanRecord.getError() != 0 ? 0 : 8);
            String string2 = cleanRecord.getAreaUnit() == 1 ? this.context.getString(R.string.unit_square_feet) : this.context.getString(R.string.unit_square_meter);
            kotlin.jvm.internal.j.g(string2, "if (record.areaUnit == 1…_meter)\n                }");
            int iD = (int) RobotUtils.f48893a.d(Integer.valueOf(cleanRecord.getCleanArea()), Integer.valueOf(cleanRecord.getAreaUnit()));
            binding.f36642g.setText(p(iD) + ' ' + string2);
            int cleanTime = cleanRecord.getCleanTime() / 60;
            int cleanTime2 = cleanRecord.getCleanTime() % 60;
            StringBuilder sb2 = new StringBuilder();
            if (cleanTime != 0) {
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(cleanTime)}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                sb2.append(str);
                sb2.append(' ');
                sb2.append(this.context.getString(R.string.unit_hours));
                sb2.append(' ');
                sb2.append(cleanTime2);
            } else {
                sb2.append(p(cleanTime2));
            }
            sb2.append(' ');
            sb2.append(this.context.getString(R.string.unit_minutes2));
            binding.f36643i.setText(sb2.toString());
            binding.f36646p.setText(a.d(this.context, cleanRecord.getTimestamp() * 1000));
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: ju.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RobotCleaningReportAdapter.q(this.f80276a, cleanRecord, view);
                }
            });
            binding.getRoot().setOnLongClickListener(new View.OnLongClickListener() { // from class: ju.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return RobotCleaningReportAdapter.r(this.f80278a, cleanRecord, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        if (viewType == 0) {
            ItemRobotReportBinding binding = (ItemRobotReportBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_robot_report, parent, false);
            kotlin.jvm.internal.j.g(binding, "binding");
            return new ReportViewHolder(binding);
        }
        ItemRobotReportPeriodBinding binding2 = (ItemRobotReportPeriodBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_robot_report_period, parent, false);
        kotlin.jvm.internal.j.g(binding2, "binding");
        return new PeriodViewHolder(binding2);
    }

    public final String p(int value) {
        return value < 1 ? "<1" : String.valueOf(value);
    }

    public final void t(List<Object> list) {
        this.dataList.clear();
        if (list != null) {
            this.dataList.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void u(p<? super Integer, ? super CleanRecord, j> pVar) {
        this.onItemClickListener = pVar;
    }

    public final void v(l<? super Integer, j> lVar) {
        this.onItemRemoveListener = lVar;
    }
}
