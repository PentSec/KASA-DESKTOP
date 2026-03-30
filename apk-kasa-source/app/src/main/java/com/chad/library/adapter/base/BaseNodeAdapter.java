package com.chad.library.adapter.base;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BaseNodeAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0014J\u0018\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007H\u0016J\"\u0010\u0011\u001a\u00020\r2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0012j\b\u0012\u0004\u0012\u00020\n`\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/chad/library/adapter/base/BaseNodeAdapter;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lz0/b;", "", "list", "", "isExpanded", "", "H0", "(Ljava/util/Collection;Ljava/lang/Boolean;)Ljava/util/List;", "", "type", ExifInterface.LONGITUDE_WEST, "Lpf0/j;", "p0", "Ljava/lang/Runnable;", "commitCallback", "j0", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "H", "Ljava/util/HashSet;", "fullSpanNodeTypeSet", "nodeList", "<init>", "(Ljava/util/List;)V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public abstract class BaseNodeAdapter extends BaseProviderMultiAdapter<z0.b> {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final HashSet<Integer> fullSpanNodeTypeSet;

    public BaseNodeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<z0.b> H0(Collection<? extends z0.b> list, Boolean isExpanded) {
        z0.b bVarA;
        ArrayList arrayList = new ArrayList();
        for (z0.b bVar : list) {
            arrayList.add(bVar);
            if (bVar instanceof z0.a) {
                if (j.c(isExpanded, Boolean.TRUE) || ((z0.a) bVar).getIsExpanded()) {
                    List<z0.b> listA = bVar.a();
                    if (!(listA == null || listA.isEmpty())) {
                        arrayList.addAll(H0(listA, isExpanded));
                    }
                }
                if (isExpanded != null) {
                    ((z0.a) bVar).c(isExpanded.booleanValue());
                }
            } else {
                List<z0.b> listA2 = bVar.a();
                if (!(listA2 == null || listA2.isEmpty())) {
                    arrayList.addAll(H0(listA2, isExpanded));
                }
            }
            if ((bVar instanceof z0.c) && (bVarA = ((z0.c) bVar).a()) != null) {
                arrayList.add(bVarA);
            }
        }
        return arrayList;
    }

    static /* synthetic */ List I0(BaseNodeAdapter baseNodeAdapter, Collection collection, Boolean bool, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
        }
        if ((i11 & 2) != 0) {
            bool = null;
        }
        return baseNodeAdapter.H0(collection, bool);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected boolean W(int type) {
        return super.W(type) || this.fullSpanNodeTypeSet.contains(Integer.valueOf(type));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void j0(List<z0.b> list, Runnable runnable) {
        if (T()) {
            p0(list);
        } else {
            super.j0(I0(this, list == null ? new ArrayList() : list, null, 2, null), runnable);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void p0(List<z0.b> list) {
        super.p0(I0(this, list == null ? new ArrayList() : list, null, 2, null));
    }

    public /* synthetic */ BaseNodeAdapter(List list, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? null : list);
    }

    public BaseNodeAdapter(List<z0.b> list) {
        super(null);
        this.fullSpanNodeTypeSet = new HashSet<>();
        List<z0.b> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        z().addAll(I0(this, list2, null, 2, null));
    }
}
