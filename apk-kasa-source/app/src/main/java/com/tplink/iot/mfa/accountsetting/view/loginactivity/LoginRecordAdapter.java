package com.tplink.iot.mfa.accountsetting.view.loginactivity;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.iot.databinding.LoginRecordItemBinding;
import com.tplink.iot.mfa.accountsetting.view.o0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LoginRecordAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordAdapter$LoginRecordViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "loginRecordList", "q", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/iot/mfa/accountsetting/view/o0;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/o0;", "onDeviceItemClick", "c", "Ljava/util/List;", "Ljava/text/SimpleDateFormat;", "d", "Ljava/text/SimpleDateFormat;", "simpleDateFormat", "e", "simple24hDateFormat", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/mfa/accountsetting/view/o0;)V", "LoginRecordViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LoginRecordAdapter extends RecyclerView.Adapter<LoginRecordViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 onDeviceItemClick;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<TerminalInfo> loginRecordList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat simpleDateFormat;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat simple24hDateFormat;

    /* JADX INFO: compiled from: LoginRecordAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordAdapter$LoginRecordViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/LoginRecordItemBinding;", "a", "Lcom/tplink/iot/databinding/LoginRecordItemBinding;", "k", "()Lcom/tplink/iot/databinding/LoginRecordItemBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/LoginRecordItemBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class LoginRecordViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LoginRecordItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginRecordViewHolder(LoginRecordItemBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final LoginRecordItemBinding getBinding() {
            return this.binding;
        }
    }

    public LoginRecordAdapter(Context context, o0 onDeviceItemClick) {
        j.h(context, "context");
        j.h(onDeviceItemClick, "onDeviceItemClick");
        this.context = context;
        this.onDeviceItemClick = onDeviceItemClick;
        this.loginRecordList = new ArrayList();
        this.simpleDateFormat = new SimpleDateFormat("yy/MM/dd, hh:mma");
        this.simple24hDateFormat = new SimpleDateFormat("yy/MM/dd, HH:mm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(LoginRecordAdapter this$0, int i11, TerminalInfo loginRecord, View view) {
        j.h(this$0, "this$0");
        j.h(loginRecord, "$loginRecord");
        this$0.onDeviceItemClick.Pg(i11, loginRecord);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.loginRecordList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(LoginRecordViewHolder holder, final int i11) {
        j.h(holder, "holder");
        final TerminalInfo terminalInfo = this.loginRecordList.get(i11);
        TextView textView = holder.getBinding().f38542a;
        String terminalName = terminalInfo.getTerminalName();
        if (terminalName == null) {
            terminalName = this.context.getString(R.string.text_unknown);
        }
        textView.setText(terminalName);
        holder.getBinding().f38543b.setImageResource(jt.c.INSTANCE.d(terminalInfo.getTerminalMeta()));
        String lastLoginRegion = terminalInfo.getLastLoginRegion();
        boolean z11 = true;
        if (lastLoginRegion == null || lastLoginRegion.length() == 0) {
            String lastLoginIp = terminalInfo.getLastLoginIp();
            if (lastLoginIp != null && lastLoginIp.length() != 0) {
                z11 = false;
            }
            if (z11) {
                holder.getBinding().f38544c.setText("-");
            } else {
                holder.getBinding().f38544c.setText(terminalInfo.getLastLoginIp());
            }
        } else {
            holder.getBinding().f38544c.setText(terminalInfo.getLastLoginRegion());
        }
        if (com.tplink.libbaseui.base.core.h.f64140b.equals(terminalInfo.getTerminalUUID())) {
            holder.getBinding().f38545d.setText(this.context.getString(R.string.text_active_now));
            holder.getBinding().f38545d.setTextColor(this.context.getResources().getColor(R.color.common_iot_main_blue));
            holder.getBinding().f38546e.setVisibility(8);
            holder.getBinding().getRoot().setOnClickListener(null);
            return;
        }
        holder.getBinding().f38545d.setText(y.u(this.context) ? this.simple24hDateFormat.format(terminalInfo.getLastLoginTimestamp()) : this.simpleDateFormat.format(terminalInfo.getLastLoginTimestamp()));
        holder.getBinding().f38545d.setTextColor(this.context.getResources().getColor(R.color.color_661D2529));
        holder.getBinding().f38546e.setVisibility(0);
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRecordAdapter.o(this.f46321a, i11, terminalInfo, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public LoginRecordViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        LoginRecordItemBinding loginRecordItemBindingD = LoginRecordItemBinding.d(LayoutInflater.from(this.context), parent, false);
        j.g(loginRecordItemBindingD, "inflate(LayoutInflater.f…(context), parent, false)");
        return new LoginRecordViewHolder(loginRecordItemBindingD);
    }

    public final void q(List<TerminalInfo> loginRecordList) {
        j.h(loginRecordList, "loginRecordList");
        this.loginRecordList = loginRecordList;
        notifyDataSetChanged();
    }
}
