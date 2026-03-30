package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003H\u0086\u0002\u001a\u0015\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003H\u0086\n\u001a\r\u0010\n\u001a\u00020\u0006*\u00020\u0000H\u0086\b\u001a\r\u0010\u000b\u001a\u00020\u0006*\u00020\u0000H\u0086\b\u001a$\u0010\u000e\u001a\u00020\b*\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\fH\u0086\bø\u0001\u0000\u001a*\u0010\u0010\u001a\u00020\b*\u00020\u00002\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u000fH\u0086\bø\u0001\u0000\u001a\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011*\u00020\u0000H\u0086\u0002\u001a\u0015\u0010\u0013\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\b\"\u0016\u0010\u0016\u001a\u00020\u0001*\u00020\u00008Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, d2 = {"Landroid/view/Menu;", "", FirebaseAnalytics.Param.INDEX, "Landroid/view/MenuItem;", "get", "item", "", "contains", "Lpf0/j;", "minusAssign", "isEmpty", "isNotEmpty", "Lkotlin/Function1;", "action", "forEach", "Lkotlin/Function2;", "forEachIndexed", "", "iterator", "removeItemAt", "getSize", "(Landroid/view/Menu;)I", "size", "Lkotlin/sequences/g;", "getChildren", "(Landroid/view/Menu;)Lkotlin/sequences/g;", "children", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class MenuKt {

    /* JADX INFO: renamed from: androidx.core.view.MenuKt$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0003H\u0096\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0096\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/core/view/MenuKt$iterator$1", "", "Landroid/view/MenuItem;", "", "hasNext", "next", "Lpf0/j;", "remove", "", FirebaseAnalytics.Param.INDEX, "I", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass1 implements Iterator<MenuItem>, zf0.a {
        final /* synthetic */ Menu $this_iterator;
        private int index;

        AnonymousClass1(Menu menu) {
            this.$this_iterator = menu;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_iterator.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            pf0.j jVar;
            Menu menu = this.$this_iterator;
            int i11 = this.index - 1;
            this.index = i11;
            MenuItem item = menu.getItem(i11);
            if (item != null) {
                kotlin.jvm.internal.j.g(item, "getItem(index)");
                menu.removeItem(item.getItemId());
                jVar = pf0.j.f86523a;
            } else {
                jVar = null;
            }
            if (jVar == null) {
                throw new IndexOutOfBoundsException();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MenuItem next() {
            Menu menu = this.$this_iterator;
            int i11 = this.index;
            this.index = i11 + 1;
            MenuItem item = menu.getItem(i11);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static final boolean contains(Menu menu, MenuItem item) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        kotlin.jvm.internal.j.h(item, "item");
        int size = menu.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (kotlin.jvm.internal.j.c(menu.getItem(i11), item)) {
                return true;
            }
        }
        return false;
    }

    public static final void forEach(Menu menu, yf0.l<? super MenuItem, pf0.j> action) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        int size = menu.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = menu.getItem(i11);
            kotlin.jvm.internal.j.g(item, "getItem(index)");
            action.invoke(item);
        }
    }

    public static final void forEachIndexed(Menu menu, yf0.p<? super Integer, ? super MenuItem, pf0.j> action) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        int size = menu.size();
        for (int i11 = 0; i11 < size; i11++) {
            Integer numValueOf = Integer.valueOf(i11);
            MenuItem item = menu.getItem(i11);
            kotlin.jvm.internal.j.g(item, "getItem(index)");
            action.mo6invoke(numValueOf, item);
        }
    }

    public static final MenuItem get(Menu menu, int i11) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        MenuItem item = menu.getItem(i11);
        kotlin.jvm.internal.j.g(item, "getItem(index)");
        return item;
    }

    public static final kotlin.sequences.g<MenuItem> getChildren(final Menu menu) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        return new kotlin.sequences.g<MenuItem>() { // from class: androidx.core.view.MenuKt$children$1
            @Override // kotlin.sequences.g
            public Iterator<MenuItem> iterator() {
                return MenuKt.iterator(menu);
            }
        };
    }

    public static final int getSize(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        return menu.size();
    }

    public static final boolean isEmpty(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        return menu.size() == 0;
    }

    public static final boolean isNotEmpty(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        return menu.size() != 0;
    }

    public static final Iterator<MenuItem> iterator(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        return new AnonymousClass1(menu);
    }

    public static final void minusAssign(Menu menu, MenuItem item) {
        kotlin.jvm.internal.j.h(menu, "<this>");
        kotlin.jvm.internal.j.h(item, "item");
        menu.removeItem(item.getItemId());
    }

    public static final void removeItemAt(Menu menu, int i11) {
        pf0.j jVar;
        kotlin.jvm.internal.j.h(menu, "<this>");
        MenuItem item = menu.getItem(i11);
        if (item != null) {
            menu.removeItem(item.getItemId());
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            throw new IndexOutOfBoundsException();
        }
    }
}
