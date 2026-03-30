package com.tplink.iot.robot.detail.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRobotScheduleAlarmBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.s;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: RobotScheduleAlarmAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001eJ\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotScheduleAlarmAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotScheduleAlarmAdapter$ViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "Lpf0/j;", "m", "getItemCount", "Landroid/view/View;", "view", "onClick", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "b", "Ljava/util/List;", "schedules", "Lkotlin/Function2;", "c", "Lyf0/p;", "onItemClickLister", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleAlarmAdapter extends RecyclerView.Adapter<ViewHolder> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<ScheduleRule> schedules;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p<? super Integer, ? super ScheduleRule, j> onItemClickLister;

    /* JADX INFO: compiled from: RobotScheduleAlarmAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotScheduleAlarmAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotScheduleAlarmBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotScheduleAlarmBinding;", "k", "()Lcom/tplink/iot/databinding/ItemRobotScheduleAlarmBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemRobotScheduleAlarmBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotScheduleAlarmBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ItemRobotScheduleAlarmBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemRobotScheduleAlarmBinding getBinding() {
            return this.binding;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.schedules.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        ItemRobotScheduleAlarmBinding binding = holder.getBinding();
        String strA = y.a(this.context, this.schedules.get(i11).getSMin());
        String string = this.context.getString(R.string.robot_schedule_alarm_msg);
        kotlin.jvm.internal.j.g(string, "context.getString(R.stri…robot_schedule_alarm_msg)");
        AppCompatTextView appCompatTextView = binding.f36670c;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format(string, Arrays.copyOf(new Object[]{strA}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        appCompatTextView.setText(str);
        binding.f36669b.getPaint().setFlags(8);
        binding.f36669b.getPaint().setAntiAlias(true);
        binding.f36669b.setOnClickListener(this);
        binding.f36669b.setTag(Integer.valueOf(i11));
        binding.executePendingBindings();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemRobotScheduleAlarmBinding binding = (ItemRobotScheduleAlarmBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_robot_schedule_alarm, parent, false);
        kotlin.jvm.internal.j.g(binding, "binding");
        return new ViewHolder(binding);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag;
        String string;
        Integer numK;
        if (view == null || (tag = view.getTag()) == null || (string = tag.toString()) == null || (numK = s.k(string)) == null) {
            return;
        }
        int iIntValue = numK.intValue();
        if (view.getId() == R.id.tv_cancel_cleaning) {
            this.schedules.get(iIntValue).setEnable(false);
            p<? super Integer, ? super ScheduleRule, j> pVar = this.onItemClickLister;
            if (pVar != null) {
                pVar.mo6invoke(Integer.valueOf(iIntValue), this.schedules.get(iIntValue));
            }
        }
    }
}
