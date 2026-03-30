package com.tplink.iot.kasame.geofencing;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.databinding.ItemGeofencingTerminalTriggerBinding;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: TerminalTriggerAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B)\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b%\u0010&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0017J\b\u0010\u000f\u001a\u00020\bH\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/tplink/iot/kasame/geofencing/TerminalTriggerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasame/geofencing/TerminalTriggerAdapter$TerminalTriggerViewHolder;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;", "p", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "holder", "position", "Lpf0/j;", "r", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "b", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "c", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "", "d", "Z", "enabledList", "e", "Lpf0/f;", "q", "()Ljava/util/List;", "terminalTriggers", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;Z)V", "TerminalTriggerViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TerminalTriggerAdapter extends RecyclerView.Adapter<TerminalTriggerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SmartInfo smartInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SmartActionViewModel mSmartActionViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean enabledList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f terminalTriggers;

    /* JADX INFO: compiled from: TerminalTriggerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/TerminalTriggerAdapter$TerminalTriggerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemGeofencingTerminalTriggerBinding;", "a", "Lcom/tplink/iot/databinding/ItemGeofencingTerminalTriggerBinding;", "k", "()Lcom/tplink/iot/databinding/ItemGeofencingTerminalTriggerBinding;", "mItemBinding", "<init>", "(Lcom/tplink/iot/databinding/ItemGeofencingTerminalTriggerBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class TerminalTriggerViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemGeofencingTerminalTriggerBinding mItemBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TerminalTriggerViewHolder(ItemGeofencingTerminalTriggerBinding mItemBinding) {
            super(mItemBinding.getRoot());
            kotlin.jvm.internal.j.h(mItemBinding, "mItemBinding");
            this.mItemBinding = mItemBinding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemGeofencingTerminalTriggerBinding getMItemBinding() {
            return this.mItemBinding;
        }
    }

    public TerminalTriggerAdapter(Context context, SmartInfo smartInfo, SmartActionViewModel mSmartActionViewModel, boolean z11) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
        kotlin.jvm.internal.j.h(mSmartActionViewModel, "mSmartActionViewModel");
        this.context = context;
        this.smartInfo = smartInfo;
        this.mSmartActionViewModel = mSmartActionViewModel;
        this.enabledList = z11;
        this.terminalTriggers = kotlin.b.b(new yf0.a<List<SmartTerminalTrigger>>() { // from class: com.tplink.iot.kasame.geofencing.TerminalTriggerAdapter$terminalTriggers$2
            {
                super(0);
            }

            @Override // yf0.a
            public final List<SmartTerminalTrigger> invoke() {
                return this.this$0.p();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<SmartTerminalTrigger> p() {
        if (this.enabledList) {
            List<SmartTerminalTrigger> terminals = this.smartInfo.getTriggerSetting().getTerminals();
            return terminals == null ? new ArrayList() : terminals;
        }
        ArrayList arrayList = new ArrayList();
        List<SmartTerminalTrigger> terminals2 = this.smartInfo.getTriggerSetting().getTerminals();
        if (terminals2 == null) {
            terminals2 = new ArrayList<>();
        }
        for (SmartTerminalTrigger terminalTrigger : terminals2) {
            if (terminalTrigger.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b)) {
                kotlin.jvm.internal.j.g(terminalTrigger, "terminalTrigger");
                arrayList.add(terminalTrigger);
            }
        }
        return arrayList;
    }

    private final List<SmartTerminalTrigger> q() {
        return (List) this.terminalTriggers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(final SmartTerminalTrigger terminalTrigger, final TerminalTriggerAdapter this$0, final int i11, CompoundButton compoundButton, final boolean z11) {
        kotlin.jvm.internal.j.h(terminalTrigger, "$terminalTrigger");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z11) {
            terminalTrigger.getPlaceCondition().getTerminalIds().add(com.tplink.libbaseui.base.core.h.f64140b);
        } else {
            terminalTrigger.getPlaceCondition().getTerminalIds().remove(com.tplink.libbaseui.base.core.h.f64140b);
        }
        ze0.a aVarU = this$0.mSmartActionViewModel.y(this$0.smartInfo).u(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasame.geofencing.TerminalTriggerAdapter$onBindViewHolder$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                if (z11) {
                    terminalTrigger.getPlaceCondition().getTerminalIds().remove(com.tplink.libbaseui.base.core.h.f64140b);
                } else {
                    terminalTrigger.getPlaceCondition().getTerminalIds().add(com.tplink.libbaseui.base.core.h.f64140b);
                }
                this$0.notifyItemChanged(i11);
            }
        };
        aVarU.m(new df0.g() { // from class: com.tplink.iot.kasame.geofencing.x
            @Override // df0.g
            public final void accept(Object obj) {
                TerminalTriggerAdapter.t(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return q().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TerminalTriggerViewHolder holder, final int i11) {
        String str;
        kotlin.jvm.internal.j.h(holder, "holder");
        final SmartTerminalTrigger smartTerminalTrigger = q().get(i11);
        if (kotlin.jvm.internal.j.c(smartTerminalTrigger.getPlaceCondition().getEventType(), "ENTER")) {
            str = "[" + this.context.getString(R.string.geofencing_smart_trigger_arrive_title);
        } else {
            str = "[" + this.context.getString(R.string.geofencing_smart_trigger_leave_title);
        }
        TextView textView = holder.getMItemBinding().f36342b;
        textView.setText((str + "] ") + smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getName());
        SwitchCompat switchCompat = holder.getMItemBinding().f36343c;
        kotlin.jvm.internal.j.g(switchCompat, "holder.mItemBinding.triggerSwitch");
        switchCompat.setVisibility(this.enabledList ? 0 : 8);
        holder.getMItemBinding().f36343c.setOnCheckedChangeListener(null);
        holder.getMItemBinding().f36343c.setChecked(smartTerminalTrigger.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b));
        holder.getMItemBinding().f36343c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.kasame.geofencing.w
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TerminalTriggerAdapter.s(smartTerminalTrigger, this, i11, compoundButton, z11);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public TerminalTriggerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemGeofencingTerminalTriggerBinding itemGeofencingTerminalTriggerBindingD = ItemGeofencingTerminalTriggerBinding.d(LayoutInflater.from(this.context), parent, false);
        kotlin.jvm.internal.j.g(itemGeofencingTerminalTriggerBindingD, "inflate(LayoutInflater.f…(context), parent, false)");
        return new TerminalTriggerViewHolder(itemGeofencingTerminalTriggerBindingD);
    }
}
