package com.tplink.iot.robot.setting.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRobotLanguageBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoicePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: RobotLanguageAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\u001c\u0010\u000b\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tJ\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u001c\u0010\u0014\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotLanguageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/setting/adapter/RobotLanguageAdapter$ViewHolder;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackage;", "items", "Lpf0/j;", "s", "Lkotlin/Function1;", "", "itemClickListener", "t", "newPosition", "u", "Landroid/view/ViewGroup;", "parent", "viewType", "r", "holder", "position", "q", "getItemCount", "a", "Ljava/util/List;", "voicePackageList", "b", "Lyf0/l;", "c", "I", "selectedPosition", "<init>", "()V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotLanguageAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, j> itemClickListener;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<VoicePackage> voicePackageList = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition = -1;

    /* JADX INFO: compiled from: RobotLanguageAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotLanguageAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "", "position", "Lpf0/j;", "k", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/databinding/ItemRobotLanguageBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotLanguageBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemRobotLanguageBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/setting/adapter/RobotLanguageAdapter;Lcom/tplink/iot/databinding/ItemRobotLanguageBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotLanguageBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotLanguageAdapter f47910b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RobotLanguageAdapter robotLanguageAdapter, ItemRobotLanguageBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f47910b = robotLanguageAdapter;
            this.binding = binding;
        }

        public final void k(int i11) {
            ItemRobotLanguageBinding itemRobotLanguageBinding = this.binding;
            RobotLanguageAdapter robotLanguageAdapter = this.f47910b;
            itemRobotLanguageBinding.d((VoicePackage) robotLanguageAdapter.voicePackageList.get(i11));
            if (robotLanguageAdapter.selectedPosition == i11) {
                itemRobotLanguageBinding.f36577b.setVisibility(0);
            } else {
                itemRobotLanguageBinding.f36577b.setVisibility(4);
            }
            itemRobotLanguageBinding.getRoot().setOnClickListener(this);
            itemRobotLanguageBinding.executePendingBindings();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            if (bindingAdapterPosition != this.f47910b.selectedPosition) {
                this.f47910b.selectedPosition = bindingAdapterPosition;
                l lVar = this.f47910b.itemClickListener;
                if (lVar != null) {
                    lVar.invoke(Integer.valueOf(bindingAdapterPosition));
                }
                this.f47910b.notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.voicePackageList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemRobotLanguageBinding binding = (ItemRobotLanguageBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_robot_language, parent, false);
        kotlin.jvm.internal.j.g(binding, "binding");
        return new ViewHolder(this, binding);
    }

    public final void s(List<VoicePackage> list) {
        this.voicePackageList.clear();
        if (list != null) {
            this.voicePackageList.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void t(l<? super Integer, j> lVar) {
        this.itemClickListener = lVar;
    }

    public final void u(int i11) {
        if (i11 != this.selectedPosition) {
            boolean z11 = false;
            if (i11 >= 0 && i11 < this.voicePackageList.size()) {
                z11 = true;
            }
            if (z11) {
                notifyItemChanged(this.selectedPosition);
                notifyItemChanged(i11);
                this.selectedPosition = i11;
            }
        }
    }
}
