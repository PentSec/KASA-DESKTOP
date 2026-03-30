package com.tplink.iot.kasadevices.kasaswitch.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.databinding.ItemConfiguredSmartActionBinding;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartActionAvailability;
import com.tplink.libtpnetwork.enumerate.EnumSmartAvailability;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.q;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: ConfiguredSmartActionAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001.B\u001f\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\u0006\u0010$\u001a\u00020\r\u0012\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0014\u0010\u0011\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\u001c\u0010\u0019\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\u0014\u0010\u001d\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/adapter/ConfiguredSmartActionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/ConfiguredSmartActionAdapter$ViewHolder;", "", "position", "Lpf0/j;", "w", "Landroid/view/View;", "view", "J", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "v", "", "smartInfoId", "H", "holder", "x", "", "on", "D", "Landroid/view/ViewGroup;", "parent", "viewType", "F", ExifInterface.LONGITUDE_EAST, "getItemCount", "", "automationList", "G", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "mContext", "b", "Ljava/lang/String;", "mDeviceMd5", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "c", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mActionViewModel", "d", "Ljava/util/List;", "mAutomationList", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ConfiguredSmartActionAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentActivity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceMd5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SmartActionViewModel mActionViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> mAutomationList;

    /* JADX INFO: compiled from: ConfiguredSmartActionAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/adapter/ConfiguredSmartActionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartActionAvailability;", "smartAvailability", "", "l", "Lpf0/j;", "m", "Lcom/tplink/iot/databinding/ItemConfiguredSmartActionBinding;", "a", "Lcom/tplink/iot/databinding/ItemConfiguredSmartActionBinding;", "k", "()Lcom/tplink/iot/databinding/ItemConfiguredSmartActionBinding;", "binding", "<init>", "(Lcom/tplink/iot/kasadevices/kasaswitch/adapter/ConfiguredSmartActionAdapter;Lcom/tplink/iot/databinding/ItemConfiguredSmartActionBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemConfiguredSmartActionBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConfiguredSmartActionAdapter f42837b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ConfiguredSmartActionAdapter configuredSmartActionAdapter, ItemConfiguredSmartActionBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.f42837b = configuredSmartActionAdapter;
            this.binding = binding;
        }

        @ColorInt
        private final int l(SmartInfo smartInfo, SmartActionAvailability smartAvailability) {
            if (LocalSmartUtils.b(smartInfo)) {
                return ContextCompat.getColor(this.f42837b.mContext, R.color.common_iot_light_black);
            }
            return !smartAvailability.isAvailable() || smartAvailability.getActionAvailability() == EnumSmartAvailability.PART_AVAILABLE ? ContextCompat.getColor(this.f42837b.mContext, R.color.common_iot_orange) : ContextCompat.getColor(this.f42837b.mContext, R.color.common_iot_light_black);
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemConfiguredSmartActionBinding getBinding() {
            return this.binding;
        }

        public final void m(SmartInfo smartInfo) {
            j.h(smartInfo, "smartInfo");
            ItemConfiguredSmartActionBinding itemConfiguredSmartActionBinding = this.binding;
            itemConfiguredSmartActionBinding.e(smartInfo);
            itemConfiguredSmartActionBinding.executePendingBindings();
            SmartActionAvailability smartAvailability = this.f42837b.mActionViewModel.j0(smartInfo.getId());
            boolean zIsAvailable = smartAvailability.isAvailable();
            TPSwitchCompat tPSwitchCompat = this.binding.f36278f;
            tPSwitchCompat.setEnabled(zIsAvailable);
            tPSwitchCompat.setChecked(smartInfo.isEnabled());
            String strH = this.f42837b.mActionViewModel.H(smartInfo, smartAvailability);
            TextViewPlus textViewPlus = this.binding.f36279g;
            textViewPlus.setText(strH);
            j.g(smartAvailability, "smartAvailability");
            textViewPlus.setTextColor(l(smartInfo, smartAvailability));
        }
    }

    public ConfiguredSmartActionAdapter(FragmentActivity mContext, String mDeviceMd5, SmartActionViewModel mActionViewModel) {
        j.h(mContext, "mContext");
        j.h(mDeviceMd5, "mDeviceMd5");
        j.h(mActionViewModel, "mActionViewModel");
        this.mContext = mContext;
        this.mDeviceMd5 = mDeviceMd5;
        this.mActionViewModel = mActionViewModel;
        ArrayList arrayList = new ArrayList();
        List<SmartInfo> value = mActionViewModel.Q().getValue();
        for (SmartInfo automation : value == null ? new ArrayList<>() : value) {
            if (automation.getTriggerSetting().getThings() != null) {
                Iterator<SmartThingTrigger> it = automation.getTriggerSetting().getThings().iterator();
                while (true) {
                    if (it.hasNext()) {
                        SmartThingTrigger next = it.next();
                        if (next.getThingName() != null && j.c(ac0.a.h(next.getThingName()), this.mDeviceMd5)) {
                            j.g(automation, "automation");
                            arrayList.add(automation);
                            break;
                        }
                    }
                }
            }
        }
        this.mAutomationList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(final ConfiguredSmartActionAdapter this$0, final ViewHolder it, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        j.h(it, "$it");
        final SmartInfo smartInfo = this$0.mAutomationList.get(it.getLayoutPosition());
        if (smartInfo.isEnabled() != z11) {
            final boolean zIsEnabled = smartInfo.isEnabled();
            smartInfo.setEnabled(z11);
            ze0.a aVarL = this$0.mActionViewModel.y(smartInfo).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.d
                @Override // df0.a
                public final void run() {
                    ConfiguredSmartActionAdapter.B(this.f42848a, smartInfo);
                }
            });
            final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.ConfiguredSmartActionAdapter$initListener$1$1$3$2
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
            aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.e
                @Override // df0.g
                public final void accept(Object obj) {
                    ConfiguredSmartActionAdapter.C(lVar, obj);
                }
            }).C();
            this$0.D(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(ConfiguredSmartActionAdapter this$0, SmartInfo automation) {
        j.h(this$0, "this$0");
        j.h(automation, "$automation");
        GeofenceTriggerManager.INSTANCE.a(this$0.mContext).t(automation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void D(boolean z11) {
        zo.a.w(z11);
    }

    private final void H(final String str) {
        new TPMaterialDialogV2.Builder(this.mContext).j(this.mContext.getString(R.string.smart_action_delete_automation)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.g
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                ConfiguredSmartActionAdapter.I(this.f42853a, str, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(ConfiguredSmartActionAdapter this$0, String smartInfoId, View view) {
        j.h(this$0, "this$0");
        j.h(smartInfoId, "$smartInfoId");
        f0.w(this$0.mContext);
        this$0.mActionViewModel.w(smartInfoId);
    }

    private final void J(View view, final int i11) {
        FragmentActivity fragmentActivity = this.mContext;
        String string = fragmentActivity.getString(R.string.common_delete);
        j.g(string, "mContext.getString(R.string.common_delete)");
        Locale locale = Locale.getDefault();
        j.g(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        c1 c1Var = new c1(fragmentActivity, q.d(upperCase));
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.mContext.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.f
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i12) {
                ConfiguredSmartActionAdapter.K(this.f42851a, i11, view2, i12);
            }
        });
        c1Var.j(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(ConfiguredSmartActionAdapter this$0, int i11, View view, int i12) {
        j.h(this$0, "this$0");
        this$0.v((SmartInfo) CollectionsKt___CollectionsKt.O(this$0.mAutomationList, i11));
    }

    private final void v(SmartInfo smartInfo) {
        if (smartInfo == null) {
            return;
        }
        if (!LocalSmartUtils.b(smartInfo)) {
            String id2 = smartInfo.getId();
            j.g(id2, "smartInfo.id");
            H(id2);
        } else {
            if (!LocalSmartUtils.a(smartInfo.getLocalEdgeThingName())) {
                LocalSmartUtils.c(this.mContext);
                return;
            }
            String id3 = smartInfo.getId();
            j.g(id3, "smartInfo.id");
            H(id3);
        }
    }

    private final void w(int i11) {
        this.mContext.startActivity(SmartActionDetailActivity.INSTANCE.f(this.mContext, 4, this.mAutomationList.get(i11), false));
    }

    private final void x(final ViewHolder viewHolder) {
        ItemConfiguredSmartActionBinding binding = viewHolder.getBinding();
        binding.f36277e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfiguredSmartActionAdapter.y(this.f42842a, viewHolder, view);
            }
        });
        binding.f36277e.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ConfiguredSmartActionAdapter.z(this.f42844a, viewHolder, view);
            }
        });
        binding.f36278f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.adapter.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                ConfiguredSmartActionAdapter.A(this.f42846a, viewHolder, compoundButton, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(ConfiguredSmartActionAdapter this$0, ViewHolder it, View view) {
        j.h(this$0, "this$0");
        j.h(it, "$it");
        this$0.w(it.getLayoutPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(ConfiguredSmartActionAdapter this$0, ViewHolder it, View view) {
        j.h(this$0, "this$0");
        j.h(it, "$it");
        j.g(view, "view");
        this$0.J(view, it.getLayoutPosition());
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        j.h(holder, "holder");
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
        j.h(parent, "parent");
        ItemConfiguredSmartActionBinding binding = (ItemConfiguredSmartActionBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_configured_smart_action, parent, false);
        binding.setLifecycleOwner(this.mContext);
        binding.d(this.mActionViewModel);
        j.g(binding, "binding");
        ViewHolder viewHolder = new ViewHolder(this, binding);
        x(viewHolder);
        return viewHolder;
    }

    public final void G(List<? extends SmartInfo> automationList) {
        j.h(automationList, "automationList");
        this.mAutomationList = automationList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mAutomationList.size();
    }
}
