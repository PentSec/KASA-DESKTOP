package com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.common.k;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleAdapter;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.o;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import ng.DoNotDisturbScheduleViewModel;
import u7.f;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: DoNotDisturbScheduleAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0012\u0015\u001aB\u001d\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "Lpf0/j;", "m", "getItemCount", "", "Lng/o;", "viewModels", "o", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$b;", "a", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$b;", "onScheduleClickListener", "b", "Ljava/util/List;", "<init>", "(Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$b;Ljava/util/List;)V", "c", "ViewHolder", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoNotDisturbScheduleAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b onScheduleClickListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<DoNotDisturbScheduleViewModel> viewModels;

    /* JADX INFO: compiled from: DoNotDisturbScheduleAdapter.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "", "s", "Landroid/text/SpannableStringBuilder;", "r", "Lng/o;", "viewModel", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "n", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "tvScheduleTime", "b", "tvEndTimeNextDay", "c", "tvRepeatDay", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "d", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "switch", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private TextView tvScheduleTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private TextView tvEndTimeNextDay;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private TextView tvRepeatDay;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private SwitchWithProgressView switch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            j.h(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(i.tv_schedule_time);
            j.g(viewFindViewById, "itemView.findViewById(R.id.tv_schedule_time)");
            this.tvScheduleTime = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(i.tv_end_time_next_day);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.tv_end_time_next_day)");
            this.tvEndTimeNextDay = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(i.tv_repeat_day);
            j.g(viewFindViewById3, "itemView.findViewById(R.id.tv_repeat_day)");
            this.tvRepeatDay = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(i.switch_with_progress_view);
            j.g(viewFindViewById4, "itemView.findViewById(R.…witch_with_progress_view)");
            this.switch = (SwitchWithProgressView) viewFindViewById4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(DoNotDisturbScheduleViewModel viewModel, b listener, ViewHolder this$0, CompoundButton compoundButton, boolean z11) {
            j.h(viewModel, "$viewModel");
            j.h(listener, "$listener");
            j.h(this$0, "this$0");
            viewModel.getSchedule().setEnabled(Boolean.valueOf(z11));
            listener.b(this$0.getAdapterPosition(), z11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(b listener, ViewHolder this$0, View view) {
            j.h(listener, "$listener");
            j.h(this$0, "this$0");
            listener.a(this$0.getAdapterPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean q(b listener, ViewHolder this$0, View view) {
            j.h(listener, "$listener");
            j.h(this$0, "this$0");
            listener.c(this$0.getAdapterPosition());
            return true;
        }

        private final SpannableStringBuilder r(Schedule schedule) {
            Context context = this.itemView.getContext();
            String[] strArr = {context.getString(p.event_sunday), context.getString(p.event_monday), context.getString(p.event_tuesday), context.getString(p.event_wednesday), context.getString(p.event_thursday), context.getString(p.event_friday), context.getString(p.event_saturday)};
            Typeface typefaceA = o.a(context, "Roboto/Roboto-Bold.ttf");
            Typeface typefaceA2 = o.a(context, "Roboto/Roboto-Light.ttf");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            List<Integer> wday = schedule.getWday();
            j.g(wday, "schedule.wday");
            int i11 = 0;
            for (Object obj : wday) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.r();
                }
                Integer num = (Integer) obj;
                SpannableString spannableString = new SpannableString(strArr[i11] + "  ");
                if (num != null && num.intValue() == 1) {
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, f.schedule_repeat_day_color)), 0, spannableString.length(), 33);
                    spannableString.setSpan(new CustomTypefaceSpan("", typefaceA), 0, spannableString.length(), 33);
                } else {
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, f.schedule_non_repeat_day_color)), 0, spannableString.length(), 33);
                    spannableString.setSpan(new CustomTypefaceSpan("", typefaceA2), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                i11 = i12;
            }
            return spannableStringBuilder;
        }

        private final String s(Schedule schedule) {
            StringBuilder sb2 = new StringBuilder();
            k kVar = k.f10552a;
            Context context = this.itemView.getContext();
            j.g(context, "itemView.context");
            Integer min = schedule.getMin();
            j.g(min, "schedule.min");
            sb2.append(kVar.a(context, min.intValue()));
            sb2.append(" → ");
            Context context2 = this.itemView.getContext();
            j.g(context2, "itemView.context");
            Integer endMin = schedule.getEndMin();
            j.g(endMin, "schedule.endMin");
            sb2.append(kVar.a(context2, endMin.intValue()));
            return sb2.toString();
        }

        public final void n(final DoNotDisturbScheduleViewModel viewModel, final b listener) {
            j.h(viewModel, "viewModel");
            j.h(listener, "listener");
            Schedule schedule = viewModel.getSchedule();
            this.tvScheduleTime.setText(s(schedule));
            TextView textView = this.tvEndTimeNextDay;
            Integer endMin = schedule.getEndMin();
            j.g(endMin, "schedule.endMin");
            textView.setVisibility(endMin.intValue() >= 1440 ? 0 : 8);
            if (!schedule.getRepeating().booleanValue() || !schedule.getWday().contains(1)) {
                this.tvRepeatDay.setText("");
            } else if (!schedule.getWday().contains(0)) {
                this.tvRepeatDay.setText(this.itemView.getContext().getString(p.smart_action_every_day));
            } else if (j.c(schedule.getWday(), r.l(1, 0, 0, 0, 0, 0, 1))) {
                this.tvRepeatDay.setText(this.itemView.getContext().getString(p.smart_action_every_weekends));
            } else if (j.c(schedule.getWday(), r.l(0, 1, 1, 1, 1, 1, 0))) {
                this.tvRepeatDay.setText(this.itemView.getContext().getString(p.smart_action_every_weekdays));
            } else {
                this.tvRepeatDay.setText(r(schedule));
            }
            SwitchWithProgressView switchWithProgressView = this.switch;
            Boolean enabled = viewModel.getSchedule().getEnabled();
            j.g(enabled, "viewModel.schedule.enabled");
            switchWithProgressView.setEnableState(enabled.booleanValue(), true);
            this.switch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ng.a
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    DoNotDisturbScheduleAdapter.ViewHolder.o(viewModel, listener, this, compoundButton, z11);
                }
            });
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: ng.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DoNotDisturbScheduleAdapter.ViewHolder.p(listener, this, view);
                }
            });
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: ng.c
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return DoNotDisturbScheduleAdapter.ViewHolder.q(listener, this, view);
                }
            });
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/DoNotDisturbScheduleAdapter$b;", "", "", "position", "Lpf0/j;", "a", "c", "", PreviewAudio.AUDIO_ENABLE, "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(int i11);

        void b(int i11, boolean z11);

        void c(int i11);
    }

    public DoNotDisturbScheduleAdapter(b onScheduleClickListener, List<DoNotDisturbScheduleViewModel> viewModels) {
        j.h(onScheduleClickListener, "onScheduleClickListener");
        j.h(viewModels, "viewModels");
        this.onScheduleClickListener = onScheduleClickListener;
        this.viewModels = viewModels;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Math.min(5, this.viewModels.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.n(this.viewModels.get(i11), this.onScheduleClickListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_dnd_schedule, parent, false);
        j.g(viewInflate, "from(parent.context).inf…_schedule, parent, false)");
        return new ViewHolder(viewInflate);
    }

    public final void o(List<DoNotDisturbScheduleViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels.clear();
        this.viewModels.addAll(viewModels);
        notifyDataSetChanged();
    }
}
