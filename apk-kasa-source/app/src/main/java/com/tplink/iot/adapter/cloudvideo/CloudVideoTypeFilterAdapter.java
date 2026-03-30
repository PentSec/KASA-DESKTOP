package com.tplink.iot.adapter.cloudvideo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.cloudvideo.CloudVideoTypeFilterAdapter;
import com.tplink.iot.databinding.ItemCloudVideoTypeFilterBinding;
import com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CloudVideoTypeFilterAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u00020\u0015B5\u0012\u0006\u0010-\u001a\u00020,\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0018j\b\u0012\u0004\u0012\u00020\u0014`\u0019¢\u0006\u0004\b.\u0010/J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001c\u0010\u0011\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0018j\b\u0012\u0004\u0012\u00020\u0014`\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0018j\b\u0012\u0004\u0012\u00020\u0014`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00061"}, d2 = {"Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter$MultiCheckViewHolder;", "", "mDeviceIdMD5", "Lpf0/j;", "r", "Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter$a;", "onItemClickedListener", "s", "Landroid/view/ViewGroup;", "parent", "", "viewType", "q", "holder", "position", "p", "getItemCount", "", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "a", "Ljava/util/List;", "allTypeList", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "b", "Ljava/util/HashSet;", "getSelectedSet", "()Ljava/util/HashSet;", "selectedSet", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "c", "Landroid/view/LayoutInflater;", "mLayoutInflater", "d", "mSelectedSet", "e", "Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter$a;", "mOnItemClickedListener", "f", "Ljava/lang/String;", "deviceIdMD5", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/util/HashSet;)V", "MultiCheckViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudVideoTypeFilterAdapter extends RecyclerView.Adapter<MultiCheckViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<EnumVideoEventType> allTypeList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final HashSet<EnumVideoEventType> selectedSet;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final HashSet<EnumVideoEventType> mSelectedSet;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a mOnItemClickedListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: compiled from: CloudVideoTypeFilterAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter$MultiCheckViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "eventType", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemCloudVideoTypeFilterBinding;", "a", "Lcom/tplink/iot/databinding/ItemCloudVideoTypeFilterBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter;Lcom/tplink/iot/databinding/ItemCloudVideoTypeFilterBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class MultiCheckViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemCloudVideoTypeFilterBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloudVideoTypeFilterAdapter f23789b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultiCheckViewHolder(CloudVideoTypeFilterAdapter cloudVideoTypeFilterAdapter, ItemCloudVideoTypeFilterBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f23789b = cloudVideoTypeFilterAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(CloudVideoTypeFilterAdapter this$0, EnumVideoEventType eventType, MultiCheckViewHolder this$1, View view) {
            j.h(this$0, "this$0");
            j.h(eventType, "$eventType");
            j.h(this$1, "this$1");
            if (this$0.mSelectedSet.contains(eventType)) {
                this$0.mSelectedSet.remove(eventType);
            } else {
                this$0.mSelectedSet.add(eventType);
            }
            this$1.mBinding.f36266a.setChecked(this$0.mSelectedSet.contains(eventType));
            a aVar = this$0.mOnItemClickedListener;
            if (aVar != null) {
                aVar.a(eventType);
            }
        }

        public final void l(final EnumVideoEventType eventType) {
            j.h(eventType, "eventType");
            this.mBinding.f36267b.setImageResource(qo.a.b(eventType.getValue()));
            this.mBinding.f36268c.setText(qo.a.c(eventType.getValue(), this.f23789b.deviceIdMD5));
            this.mBinding.f36266a.setChecked(this.f23789b.mSelectedSet.contains(eventType));
            View root = this.mBinding.getRoot();
            final CloudVideoTypeFilterAdapter cloudVideoTypeFilterAdapter = this.f23789b;
            root.setOnClickListener(new View.OnClickListener() { // from class: fp.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CloudVideoTypeFilterAdapter.MultiCheckViewHolder.m(cloudVideoTypeFilterAdapter, eventType, this, view);
                }
            });
        }
    }

    /* JADX INFO: compiled from: CloudVideoTypeFilterAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/adapter/cloudvideo/CloudVideoTypeFilterAdapter$a;", "", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "eventType", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(EnumVideoEventType enumVideoEventType);
    }

    public CloudVideoTypeFilterAdapter(Context context, List<EnumVideoEventType> allTypeList, HashSet<EnumVideoEventType> selectedSet) {
        j.h(context, "context");
        j.h(allTypeList, "allTypeList");
        j.h(selectedSet, "selectedSet");
        this.allTypeList = allTypeList;
        this.selectedSet = selectedSet;
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mSelectedSet = selectedSet;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.allTypeList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MultiCheckViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.allTypeList.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public MultiCheckViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemCloudVideoTypeFilterBinding itemCloudVideoTypeFilterBindingD = ItemCloudVideoTypeFilterBinding.d(this.mLayoutInflater, parent, false);
        j.g(itemCloudVideoTypeFilterBindingD, "inflate(mLayoutInflater, parent, false)");
        return new MultiCheckViewHolder(this, itemCloudVideoTypeFilterBindingD);
    }

    public final void r(String mDeviceIdMD5) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        this.deviceIdMD5 = mDeviceIdMD5;
    }

    public final void s(a onItemClickedListener) {
        j.h(onItemClickedListener, "onItemClickedListener");
        this.mOnItemClickedListener = onItemClickedListener;
    }
}
