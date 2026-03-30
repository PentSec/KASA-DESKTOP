package com.tplink.iot.mfa.accountsetting.view.trusteddevices;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.iot.databinding.ItemTrustedDevicesItemBinding;
import com.tplink.iot.mfa.accountsetting.view.o0;
import com.tplink.kasa_android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TrustedDevicesAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/trusteddevices/TrustedDevicesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/mfa/accountsetting/view/trusteddevices/TrustedDevicesAdapter$TrustedDevicesViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "trustedDeviceList", "q", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/iot/mfa/accountsetting/view/o0;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/o0;", "onDeviceItemClick", "c", "Ljava/util/List;", "Ljava/text/SimpleDateFormat;", "d", "Ljava/text/SimpleDateFormat;", "trustedDeviceLoginTimeFormatter", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/mfa/accountsetting/view/o0;)V", "TrustedDevicesViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TrustedDevicesAdapter extends RecyclerView.Adapter<TrustedDevicesViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 onDeviceItemClick;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<TerminalInfo> trustedDeviceList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat trustedDeviceLoginTimeFormatter;

    /* JADX INFO: compiled from: TrustedDevicesAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/trusteddevices/TrustedDevicesAdapter$TrustedDevicesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;", "a", "Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;", "k", "()Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;", "mItemBinding", "<init>", "(Lcom/tplink/iot/databinding/ItemTrustedDevicesItemBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class TrustedDevicesViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemTrustedDevicesItemBinding mItemBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrustedDevicesViewHolder(ItemTrustedDevicesItemBinding mItemBinding) {
            super(mItemBinding.getRoot());
            j.h(mItemBinding, "mItemBinding");
            this.mItemBinding = mItemBinding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemTrustedDevicesItemBinding getMItemBinding() {
            return this.mItemBinding;
        }
    }

    public TrustedDevicesAdapter(Context context, o0 onDeviceItemClick) {
        j.h(context, "context");
        j.h(onDeviceItemClick, "onDeviceItemClick");
        this.context = context;
        this.onDeviceItemClick = onDeviceItemClick;
        this.trustedDeviceList = new ArrayList();
        this.trustedDeviceLoginTimeFormatter = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(TrustedDevicesAdapter this$0, int i11, TerminalInfo trustedDevice, View view) {
        j.h(this$0, "this$0");
        j.h(trustedDevice, "$trustedDevice");
        this$0.onDeviceItemClick.Pg(i11, trustedDevice);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.trustedDeviceList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TrustedDevicesViewHolder holder, final int i11) {
        j.h(holder, "holder");
        final TerminalInfo terminalInfo = this.trustedDeviceList.get(i11);
        holder.getMItemBinding().f36808a.setText(terminalInfo.getTerminalName());
        if (i11 == 0) {
            holder.getMItemBinding().f36812e.setVisibility(0);
            holder.getMItemBinding().f36811d.setVisibility(8);
            holder.getMItemBinding().f36810c.setText(this.context.getString(R.string.text_active_now));
        } else {
            holder.getMItemBinding().f36812e.setVisibility(8);
            holder.getMItemBinding().f36811d.setVisibility(0);
            try {
                holder.getMItemBinding().f36810c.setText(this.context.getString(R.string.trusted_devices_last_login_time, this.trustedDeviceLoginTimeFormatter.format(terminalInfo.getLastLoginTimestamp())));
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
        holder.getMItemBinding().f36809b.setImageResource(jt.c.INSTANCE.d(terminalInfo.getTerminalMeta()));
        holder.getMItemBinding().f36811d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.trusteddevices.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TrustedDevicesAdapter.o(this.f46354a, i11, terminalInfo, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public TrustedDevicesViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemTrustedDevicesItemBinding itemTrustedDevicesItemBindingD = ItemTrustedDevicesItemBinding.d(LayoutInflater.from(this.context), parent, false);
        j.g(itemTrustedDevicesItemBindingD, "inflate(LayoutInflater.f…(context), parent, false)");
        return new TrustedDevicesViewHolder(itemTrustedDevicesItemBindingD);
    }

    public final void q(List<TerminalInfo> trustedDeviceList) {
        j.h(trustedDeviceList, "trustedDeviceList");
        this.trustedDeviceList = trustedDeviceList;
        notifyDataSetChanged();
    }
}
