package com.tplink.iot.view.smart.automation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.ItemSmartAutomationBinding;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartActionAvailability;
import com.tplink.libtpnetwork.enumerate.EnumSmartAvailability;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SmartAutomationAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001+B\u0017\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0014\u0010\u0011\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\u001c\u0010\u0019\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\u0014\u0010\u001d\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/tplink/iot/view/smart/automation/SmartAutomationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/smart/automation/SmartAutomationAdapter$ViewHolder;", "", "position", "Lpf0/j;", "w", "Landroid/view/View;", "view", "J", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "v", "", "smartInfoId", "H", "holder", "x", "", "on", "D", "Landroid/view/ViewGroup;", "parent", "viewType", "F", ExifInterface.LONGITUDE_EAST, "getItemCount", "", "automationList", "G", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "mContext", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "b", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mActionViewModel", "c", "Ljava/util/List;", "mAutomationList", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartAutomationAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentActivity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SmartActionViewModel mActionViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> mAutomationList;

    /* JADX INFO: compiled from: SmartAutomationAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/view/smart/automation/SmartAutomationAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartActionAvailability;", "smartAvailability", "", "l", "Lpf0/j;", "m", "Lcom/tplink/iot/databinding/ItemSmartAutomationBinding;", "a", "Lcom/tplink/iot/databinding/ItemSmartAutomationBinding;", "k", "()Lcom/tplink/iot/databinding/ItemSmartAutomationBinding;", "binding", "<init>", "(Lcom/tplink/iot/view/smart/automation/SmartAutomationAdapter;Lcom/tplink/iot/databinding/ItemSmartAutomationBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemSmartAutomationBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartAutomationAdapter f57625b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SmartAutomationAdapter smartAutomationAdapter, ItemSmartAutomationBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f57625b = smartAutomationAdapter;
            this.binding = binding;
        }

        @ColorInt
        private final int l(SmartInfo smartInfo, SmartActionAvailability smartAvailability) {
            if (LocalSmartUtils.b(smartInfo)) {
                return ContextCompat.getColor(this.f57625b.mContext, R.color.common_iot_light_black);
            }
            return !smartAvailability.isAvailable() || smartAvailability.getActionAvailability() == EnumSmartAvailability.PART_AVAILABLE ? ContextCompat.getColor(this.f57625b.mContext, R.color.common_iot_orange) : ContextCompat.getColor(this.f57625b.mContext, R.color.common_iot_light_black);
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemSmartAutomationBinding getBinding() {
            return this.binding;
        }

        public final void m(SmartInfo smartInfo) {
            kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
            ItemSmartAutomationBinding itemSmartAutomationBinding = this.binding;
            itemSmartAutomationBinding.e(smartInfo);
            itemSmartAutomationBinding.executePendingBindings();
            SmartActionAvailability smartAvailability = this.f57625b.mActionViewModel.j0(smartInfo.getId());
            boolean zIsAvailable = smartAvailability.isAvailable();
            SwitchCompat switchCompat = this.binding.f36712f;
            switchCompat.setEnabled(zIsAvailable);
            switchCompat.setChecked(smartInfo.isEnabled());
            String strH = this.f57625b.mActionViewModel.H(smartInfo, smartAvailability);
            TextView textView = this.binding.f36713g;
            textView.setText(strH);
            kotlin.jvm.internal.j.g(smartAvailability, "smartAvailability");
            textView.setTextColor(l(smartInfo, smartAvailability));
            View view = this.binding.f36707a;
            kotlin.jvm.internal.j.g(view, "binding.divider");
            view.setVisibility(getBindingAdapterPosition() == this.f57625b.getItemCount() - 1 ? 8 : 0);
        }
    }

    public SmartAutomationAdapter(FragmentActivity mContext, SmartActionViewModel mActionViewModel) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        kotlin.jvm.internal.j.h(mActionViewModel, "mActionViewModel");
        this.mContext = mContext;
        this.mActionViewModel = mActionViewModel;
        List<SmartInfo> value = mActionViewModel.Q().getValue();
        this.mAutomationList = value == null ? new ArrayList<>() : value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(final SmartAutomationAdapter this$0, final ViewHolder it, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        final SmartInfo smartInfo = this$0.mAutomationList.get(it.getLayoutPosition());
        if (smartInfo.isEnabled() != z11) {
            final boolean zIsEnabled = smartInfo.isEnabled();
            smartInfo.setEnabled(z11);
            ze0.a aVarL = this$0.mActionViewModel.z(smartInfo).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.view.smart.automation.d
                @Override // df0.a
                public final void run() {
                    SmartAutomationAdapter.B(this.f57640a, smartInfo);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.smart.automation.SmartAutomationAdapter$initListener$1$1$3$2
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
                    smartInfo.setEnabled(zIsEnabled);
                    this$0.notifyItemChanged(it.getBindingAdapterPosition());
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.view.smart.automation.e
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartAutomationAdapter.C(lVar, obj);
                }
            }).C();
            this$0.D(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(SmartAutomationAdapter this$0, SmartInfo automation) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(automation, "$automation");
        GeofenceTriggerManager.INSTANCE.a(this$0.mContext).t(automation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void D(boolean z11) {
        zo.a.w(z11);
    }

    private final void H(final String str) {
        new TPMaterialDialogV2.Builder(this.mContext).j(this.mContext.getString(R.string.smart_action_delete_automation)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.smart.automation.g
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                SmartAutomationAdapter.I(this.f57645a, str, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(SmartAutomationAdapter this$0, String smartInfoId, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(smartInfoId, "$smartInfoId");
        f0.w(this$0.mContext);
        this$0.mActionViewModel.w(smartInfoId);
    }

    private final void J(View view, final int i11) {
        FragmentActivity fragmentActivity = this.mContext;
        String string = fragmentActivity.getString(R.string.common_delete);
        kotlin.jvm.internal.j.g(string, "mContext.getString(R.string.common_delete)");
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.j.g(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        c1 c1Var = new c1(fragmentActivity, kotlin.collections.q.d(upperCase));
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.mContext.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: com.tplink.iot.view.smart.automation.f
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i12) {
                SmartAutomationAdapter.K(this.f57643a, i11, view2, i12);
            }
        });
        c1Var.j(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(SmartAutomationAdapter this$0, int i11, View view, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List<SmartInfo> automations = this$0.mActionViewModel.O();
        kotlin.jvm.internal.j.g(automations, "automations");
        this$0.v((SmartInfo) CollectionsKt___CollectionsKt.O(automations, i11));
    }

    private final void v(SmartInfo smartInfo) {
        if (smartInfo == null) {
            return;
        }
        if (!LocalSmartUtils.b(smartInfo)) {
            String id2 = smartInfo.getId();
            kotlin.jvm.internal.j.g(id2, "smartInfo.id");
            H(id2);
        } else {
            if (!LocalSmartUtils.a(smartInfo.getLocalEdgeThingName())) {
                LocalSmartUtils.c(this.mContext);
                return;
            }
            String id3 = smartInfo.getId();
            kotlin.jvm.internal.j.g(id3, "smartInfo.id");
            H(id3);
        }
    }

    private final void w(int i11) {
        r10.d.H0().k("new_smart_info", null);
        SmartActionDetailActivity.Companion.c(SmartActionDetailActivity.INSTANCE, this.mContext, i11 + this.mActionViewModel.f0().size(), 4, false, 8, null);
    }

    private final void x(final ViewHolder viewHolder) {
        ItemSmartAutomationBinding binding = viewHolder.getBinding();
        binding.f36711e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.automation.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartAutomationAdapter.y(this.f57634a, viewHolder, view);
            }
        });
        binding.f36711e.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.view.smart.automation.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SmartAutomationAdapter.z(this.f57636a, viewHolder, view);
            }
        });
        binding.f36712f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.view.smart.automation.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                SmartAutomationAdapter.A(this.f57638a, viewHolder, compoundButton, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(SmartAutomationAdapter this$0, ViewHolder it, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        this$0.w(it.getLayoutPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(SmartAutomationAdapter this$0, ViewHolder it, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        kotlin.jvm.internal.j.g(view, "view");
        this$0.J(view, it.getLayoutPosition());
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.m(this.mAutomationList.get(i11));
        if (i11 == 0) {
            if (this.mAutomationList.size() == 1) {
                com.tplink.libbaseui.base.utils.d.h(holder.itemView);
                return;
            } else {
                com.tplink.libbaseui.base.utils.d.j(holder.itemView);
                return;
            }
        }
        if (i11 == this.mAutomationList.size() - 1) {
            com.tplink.libbaseui.base.utils.d.c(holder.itemView);
        } else {
            com.tplink.libbaseui.base.utils.d.f(holder.itemView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemSmartAutomationBinding binding = (ItemSmartAutomationBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_smart_automation, parent, false);
        binding.setLifecycleOwner(this.mContext);
        binding.d(this.mActionViewModel);
        kotlin.jvm.internal.j.g(binding, "binding");
        ViewHolder viewHolder = new ViewHolder(this, binding);
        x(viewHolder);
        return viewHolder;
    }

    public final void G(List<? extends SmartInfo> automationList) {
        kotlin.jvm.internal.j.h(automationList, "automationList");
        this.mAutomationList = automationList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mAutomationList.size();
    }
}
