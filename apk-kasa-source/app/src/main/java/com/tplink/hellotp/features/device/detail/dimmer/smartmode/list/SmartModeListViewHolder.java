package com.tplink.hellotp.features.device.detail.dimmer.smartmode.list;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListAdapter;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListViewHolder;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import oc.SmartModeViewModel;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SmartModeListViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "m", "Loc/d;", "viewModel", "Lpf0/j;", "l", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "n", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "tvSmartModeDesc", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "b", "Lcom/tplink/hellotp/ui/SwitchWithProgressView;", "ivSwitchProgress", "c", "Loc/d;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartModeListViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView tvSmartModeDesc;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SwitchWithProgressView ivSwitchProgress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SmartModeViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartModeListViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        this.tvSmartModeDesc = (TextViewPlus) itemView.findViewById(i.text_smart_mode_dec);
        this.ivSwitchProgress = (SwitchWithProgressView) itemView.findViewById(i.smart_mode_switch_with_progress_view);
    }

    private final String m() {
        SmartMode smartMode;
        List<Routine> routineList;
        SmartMode smartMode2;
        List<Routine> routineList2;
        SmartModeViewModel smartModeViewModel = this.viewModel;
        if (smartModeViewModel == null) {
            return "";
        }
        if ((smartModeViewModel == null || (smartMode2 = smartModeViewModel.getSmartMode()) == null || (routineList2 = smartMode2.getRoutineList()) == null || routineList2.size() != 1) ? false : true) {
            String string = this.itemView.getContext().getString(p.one_effective_period, 1);
            j.g(string, "{\n                itemVi…_period, 1)\n            }");
            return string;
        }
        Context context = this.itemView.getContext();
        int i11 = p.more_than_one_effective_period;
        Object[] objArr = new Object[1];
        SmartModeViewModel smartModeViewModel2 = this.viewModel;
        objArr[0] = (smartModeViewModel2 == null || (smartMode = smartModeViewModel2.getSmartMode()) == null || (routineList = smartMode.getRoutineList()) == null) ? null : Integer.valueOf(routineList.size());
        String string2 = context.getString(i11, objArr);
        j.g(string2, "{\n                itemVi…List?.size)\n            }");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(SmartModeListViewHolder this$0, SmartModeListAdapter.b listener, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        j.h(listener, "$listener");
        SmartModeViewModel smartModeViewModel = this$0.viewModel;
        if (smartModeViewModel != null) {
            SwitchWithProgressView switchWithProgressView = this$0.ivSwitchProgress;
            if (switchWithProgressView != null) {
                switchWithProgressView.b();
            }
            listener.l2(smartModeViewModel, z11);
        }
    }

    public final void l(SmartModeViewModel viewModel) {
        j.h(viewModel, "viewModel");
        this.viewModel = viewModel;
        TextView textView = this.tvSmartModeDesc;
        if (textView != null) {
            textView.setText(m());
        }
        SmartMode smartMode = viewModel.getSmartMode();
        if (smartMode != null && smartMode.isEnable() == 1) {
            SwitchWithProgressView switchWithProgressView = this.ivSwitchProgress;
            if (switchWithProgressView != null) {
                switchWithProgressView.setEnableState(true, true);
                return;
            }
            return;
        }
        SwitchWithProgressView switchWithProgressView2 = this.ivSwitchProgress;
        if (switchWithProgressView2 != null) {
            switchWithProgressView2.setEnableState(false, true);
        }
    }

    public final void n(final SmartModeListAdapter.b listener) {
        j.h(listener, "listener");
        SwitchWithProgressView switchWithProgressView = this.ivSwitchProgress;
        if (switchWithProgressView != null) {
            switchWithProgressView.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qc.h
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    SmartModeListViewHolder.o(this.f87096a, listener, compoundButton, z11);
                }
            });
        }
    }
}
