package com.chad.library.adapter.base;

import androidx.exifinterface.media.ExifInterface;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import y0.b;

/* JADX INFO: compiled from: BaseSectionQuickAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/chad/library/adapter/base/BaseSectionQuickAdapter;", "Ly0/b;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "VH", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "helper", "item", "Lpf0/j;", "u0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ly0/b;)V", "", "", "payloads", "v0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ly0/b;Ljava/util/List;)V", "", "type", "", ExifInterface.LONGITUDE_WEST, "holder", "position", "Z", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "a0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;ILjava/util/List;)V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public abstract class BaseSectionQuickAdapter<T extends y0.b, VH extends BaseViewHolder> extends BaseMultiItemQuickAdapter<T, VH> {
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected boolean W(int type) {
        return super.W(type) || type == -99;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: Z */
    public void onBindViewHolder(VH holder, int position) {
        j.h(holder, "holder");
        if (holder.getItemViewType() == -99) {
            u0(holder, getItem(position - G()));
        } else {
            super.onBindViewHolder(holder, position);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a0 */
    public void onBindViewHolder(VH holder, int position, List<Object> payloads) {
        j.h(holder, "holder");
        j.h(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        } else if (holder.getItemViewType() == -99) {
            v0(holder, getItem(position - G()), payloads);
        } else {
            super.onBindViewHolder(holder, position, payloads);
        }
    }

    protected abstract void u0(VH helper, T item);

    protected void v0(VH helper, T item, List<Object> payloads) {
        j.h(helper, "helper");
        j.h(item, "item");
        j.h(payloads, "payloads");
    }
}
