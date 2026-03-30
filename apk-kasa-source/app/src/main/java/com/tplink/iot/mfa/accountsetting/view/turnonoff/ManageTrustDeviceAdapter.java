package com.tplink.iot.mfa.accountsetting.view.turnonoff;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ItemTrustedDevicesItemBinding;
import com.tplink.kasa_android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import jt.c;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManageTrustDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u001f\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0003R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010 \u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/ManageTrustDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/ManageTrustDeviceAdapter$CandidateDeviceViewHolder;", "Lpf0/j;", "u", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "holder", "position", "q", "getItemCount", "", "Lcom/tplink/cloud/bean/mfa/result/CandidateTerminalInfo;", "o", "", "p", "t", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "context", "", "b", "Ljava/util/List;", "candidateDeviceList", "c", "selectedCandidateDevices", "d", "Z", "hasShowDialog", "Ljava/text/SimpleDateFormat;", "e", "Ljava/text/SimpleDateFormat;", "trustedDeviceLoginTimeFormatter", "<init>", "(Landroid/app/Activity;Ljava/util/List;)V", "CandidateDeviceViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ManageTrustDeviceAdapter extends RecyclerView.Adapter<CandidateDeviceViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Activity context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<CandidateTerminalInfo> candidateDeviceList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<CandidateTerminalInfo> selectedCandidateDevices;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean hasShowDialog;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat trustedDeviceLoginTimeFormatter;

    /* JADX INFO: compiled from: ManageTrustDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/ManageTrustDeviceAdapter$CandidateDeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;", "a", "Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;", "k", "()Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class CandidateDeviceViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemTrustedDevicesItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CandidateDeviceViewHolder(ItemTrustedDevicesItemBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemTrustedDevicesItemBinding getBinding() {
            return this.binding;
        }
    }

    public ManageTrustDeviceAdapter(Activity context, List<CandidateTerminalInfo> candidateDeviceList) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(candidateDeviceList, "candidateDeviceList");
        this.selectedCandidateDevices = new ArrayList();
        this.trustedDeviceLoginTimeFormatter = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        this.context = context;
        this.candidateDeviceList = candidateDeviceList;
        this.selectedCandidateDevices.clear();
        this.selectedCandidateDevices.addAll(candidateDeviceList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(CandidateDeviceViewHolder holder, ManageTrustDeviceAdapter this$0, CandidateTerminalInfo candidateDeviceInfo, View view) {
        kotlin.jvm.internal.j.h(holder, "$holder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(candidateDeviceInfo, "$candidateDeviceInfo");
        if (holder.getBinding().f36811d.getVisibility() != 0) {
            holder.getBinding().f36811d.setVisibility(0);
            this$0.selectedCandidateDevices.add(candidateDeviceInfo);
            return;
        }
        holder.getBinding().f36811d.setVisibility(4);
        this$0.selectedCandidateDevices.remove(candidateDeviceInfo);
        if (this$0.hasShowDialog) {
            return;
        }
        this$0.hasShowDialog = true;
        this$0.u();
    }

    private final void u() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this.context);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        Activity activity = this.context;
        c.Companion companion = jt.c.INSTANCE;
        builder.q(activity.getString(R.string.unselect_candidate_terminal_title, activity.getString(companion.c()), this.context.getString(companion.c()))).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.b
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                ManageTrustDeviceAdapter.v(tPLongMaterialDialogV2Create, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(TPLongMaterialDialogV2 mUnselectDialog, View view) {
        kotlin.jvm.internal.j.h(mUnselectDialog, "$mUnselectDialog");
        mUnselectDialog.dismiss();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.candidateDeviceList.size();
    }

    public final List<CandidateTerminalInfo> o() {
        return this.selectedCandidateDevices;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getHasShowDialog() {
        return this.hasShowDialog;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final CandidateDeviceViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        final CandidateTerminalInfo candidateTerminalInfo = this.candidateDeviceList.get(i11);
        TextView textView = holder.getBinding().f36808a;
        String terminalName = candidateTerminalInfo.getTerminalName();
        if (terminalName == null) {
            terminalName = this.context.getString(R.string.text_unknown);
        }
        textView.setText(terminalName);
        holder.getBinding().f36809b.setImageResource(jt.c.INSTANCE.d(candidateTerminalInfo.getTerminalMeta()));
        if (kotlin.jvm.internal.j.c(com.tplink.libbaseui.base.core.h.f64140b, candidateTerminalInfo.getTerminalUUID())) {
            holder.getBinding().f36812e.setVisibility(0);
            holder.getBinding().f36811d.setVisibility(8);
            holder.getBinding().f36810c.setText(this.context.getString(R.string.text_active_now));
        } else {
            holder.getBinding().f36812e.setVisibility(8);
            holder.getBinding().f36811d.setVisibility(0);
            holder.getBinding().f36810c.setText(this.context.getString(R.string.trusted_devices_last_login_time, this.trustedDeviceLoginTimeFormatter.format(candidateTerminalInfo.getLastLoginTimestamp())));
        }
        holder.getBinding().f36811d.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.mipmap.checkbox_select_kasa : R.mipmap.checkbox_select2);
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManageTrustDeviceAdapter.r(holder, this, candidateTerminalInfo, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public CandidateDeviceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemTrustedDevicesItemBinding itemTrustedDevicesItemBindingD = ItemTrustedDevicesItemBinding.d(LayoutInflater.from(this.context), parent, false);
        kotlin.jvm.internal.j.g(itemTrustedDevicesItemBindingD, "inflate(LayoutInflater.f…(context), parent, false)");
        return new CandidateDeviceViewHolder(itemTrustedDevicesItemBindingD);
    }

    public final void t() {
        this.hasShowDialog = true;
    }
}
