package com.tplink.iot.view.smart.actionsetup.conditiondevice.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemTriggerMultiChoiceBinding;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerMultiChoiceAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceTriggerMultiChoiceAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001d4B\u000f\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u001c\u0010\u0012\u001a\u00020\t2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\u0016\u0010\u0016\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0007J\u0016\u0010\u0019\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014H\u0007J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00065"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$TriggerChoiceViewHolder;", "Lcom/tplink/iot/model/smart/a;", "", "p", "bean", "", "pos", "Lpf0/j;", "u", "q", "Landroid/view/ViewGroup;", "parent", "viewType", "s", "holder", "position", "r", "getItemCount", "", "newChoices", "v", "", "selectedChoiceIds", "w", "o", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "a", "Landroid/view/LayoutInflater;", "mLayoutInflater", "", "b", "Ljava/util/List;", "mChoices", "", "c", "Ljava/util/Map;", "mSelectedChoices", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$a;", "d", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$a;", "getCallback", "()Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$a;", "t", "(Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$a;)V", "callback", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "TriggerChoiceViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceTriggerMultiChoiceAdapter extends RecyclerView.Adapter<TriggerChoiceViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<DeviceTriggerSingleChoiceBean> mChoices;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, DeviceTriggerSingleChoiceBean> mSelectedChoices;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a callback;

    /* JADX INFO: compiled from: DeviceTriggerMultiChoiceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$TriggerChoiceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/model/smart/a;", "bean", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemTriggerMultiChoiceBinding;", "a", "Lcom/tplink/iot/databinding/ItemTriggerMultiChoiceBinding;", "getMBinding", "()Lcom/tplink/iot/databinding/ItemTriggerMultiChoiceBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter;Lcom/tplink/iot/databinding/ItemTriggerMultiChoiceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TriggerChoiceViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemTriggerMultiChoiceBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceTriggerMultiChoiceAdapter f57225b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TriggerChoiceViewHolder(DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter, ItemTriggerMultiChoiceBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f57225b = deviceTriggerMultiChoiceAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(DeviceTriggerMultiChoiceAdapter this$0, DeviceTriggerSingleChoiceBean bean, TriggerChoiceViewHolder this$1, View view) {
            j.h(this$0, "this$0");
            j.h(bean, "$bean");
            j.h(this$1, "this$1");
            this$0.u(bean, this$1.getBindingAdapterPosition());
        }

        public final void l(final DeviceTriggerSingleChoiceBean bean) {
            j.h(bean, "bean");
            ItemTriggerMultiChoiceBinding itemTriggerMultiChoiceBinding = this.mBinding;
            DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter = this.f57225b;
            itemTriggerMultiChoiceBinding.f36801b.setImageResource(bean.getTriggerIconId());
            itemTriggerMultiChoiceBinding.f36803d.setText(bean.getTriggerText());
            ImageView ivCheck = itemTriggerMultiChoiceBinding.f36800a;
            j.g(ivCheck, "ivCheck");
            ivCheck.setVisibility(deviceTriggerMultiChoiceAdapter.p(bean) ? 0 : 8);
            itemTriggerMultiChoiceBinding.f36802c.setText(bean.getSubTitle());
            TextView tvSubtitle = itemTriggerMultiChoiceBinding.f36802c;
            j.g(tvSubtitle, "tvSubtitle");
            String subTitle = bean.getSubTitle();
            tvSubtitle.setVisibility((subTitle == null || subTitle.length() == 0) ^ true ? 0 : 8);
            View view = this.itemView;
            final DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter2 = this.f57225b;
            view.setEnabled(bean.getEnabled());
            view.setAlpha(bean.getEnabled() ? 1.0f : 0.5f);
            view.setOnClickListener(new View.OnClickListener() { // from class: wx.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DeviceTriggerMultiChoiceAdapter.TriggerChoiceViewHolder.m(deviceTriggerMultiChoiceAdapter2, bean, this, view2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: DeviceTriggerMultiChoiceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$a;", "", "", "selectedCount", "Lpf0/j;", "vc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void vc(int i11);
    }

    public DeviceTriggerMultiChoiceAdapter(Context context) {
        j.h(context, "context");
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mChoices = new ArrayList();
        this.mSelectedChoices = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean) {
        return this.mSelectedChoices.containsKey(deviceTriggerSingleChoiceBean.getTriggerId());
    }

    private final void q() {
        a aVar = this.callback;
        if (aVar != null) {
            aVar.vc(this.mSelectedChoices.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean, int i11) {
        if (p(deviceTriggerSingleChoiceBean)) {
            this.mSelectedChoices.remove(deviceTriggerSingleChoiceBean.getTriggerId());
        } else {
            this.mSelectedChoices.put(deviceTriggerSingleChoiceBean.getTriggerId(), deviceTriggerSingleChoiceBean);
        }
        notifyItemChanged(i11);
        q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mChoices.size();
    }

    public final List<DeviceTriggerSingleChoiceBean> o() {
        List<DeviceTriggerSingleChoiceBean> list = this.mChoices;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (p((DeviceTriggerSingleChoiceBean) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TriggerChoiceViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.mChoices.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public TriggerChoiceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemTriggerMultiChoiceBinding itemTriggerMultiChoiceBindingD = ItemTriggerMultiChoiceBinding.d(this.mLayoutInflater, parent, false);
        j.g(itemTriggerMultiChoiceBindingD, "inflate(mLayoutInflater, parent, false)");
        return new TriggerChoiceViewHolder(this, itemTriggerMultiChoiceBindingD);
    }

    public final void t(a aVar) {
        this.callback = aVar;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void v(List<DeviceTriggerSingleChoiceBean> newChoices) {
        j.h(newChoices, "newChoices");
        this.mChoices.clear();
        this.mChoices.addAll(newChoices);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<DeviceTriggerSingleChoiceBean> it = newChoices.iterator();
        while (it.hasNext()) {
            String triggerId = it.next().getTriggerId();
            if (this.mSelectedChoices.containsKey(triggerId)) {
                DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean = this.mSelectedChoices.get(triggerId);
                j.e(deviceTriggerSingleChoiceBean);
                linkedHashMap.put(triggerId, deviceTriggerSingleChoiceBean);
            }
        }
        this.mSelectedChoices.clear();
        this.mSelectedChoices.putAll(linkedHashMap);
        notifyDataSetChanged();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void w(List<String> selectedChoiceIds) {
        Object next;
        j.h(selectedChoiceIds, "selectedChoiceIds");
        this.mSelectedChoices.clear();
        for (String str : selectedChoiceIds) {
            Iterator<T> it = this.mChoices.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (j.c(((DeviceTriggerSingleChoiceBean) next).getTriggerId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean = (DeviceTriggerSingleChoiceBean) next;
            if (deviceTriggerSingleChoiceBean != null) {
                this.mSelectedChoices.put(str, deviceTriggerSingleChoiceBean);
            }
        }
        q();
        notifyDataSetChanged();
    }
}
