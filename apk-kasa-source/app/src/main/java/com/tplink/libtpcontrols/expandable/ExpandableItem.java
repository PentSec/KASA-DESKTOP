package com.tplink.libtpcontrols.expandable;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class ExpandableItem extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f68687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView f68688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExpandableSubItemsAdapter f68689d;

    public ExpandableItem(Context context) {
        this(context, null, 0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.ExpandableItem);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.ExpandableItem_ei_headerLayout, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.ExpandableItem_ei_contentLayout, -1);
        if (resourceId == -1 || resourceId2 == -1) {
            throw new IllegalArgumentException("HeaderLayout and ContentLayout cannot be null!");
        }
        if (isInEditMode()) {
            return;
        }
        this.f68686a = typedArrayObtainStyledAttributes.getInt(n.ExpandableItem_ei_duration, 3000);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(j.expandable_item, this);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(i.expandable_item_header);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(i.expandable_item_content);
        View viewInflate2 = View.inflate(context, resourceId, null);
        this.f68687b = viewInflate2;
        viewInflate2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        viewGroup.addView(this.f68687b);
        RecyclerView recyclerView = (RecyclerView) View.inflate(context, resourceId2, null);
        this.f68688c = recyclerView;
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        viewGroup2.addView(this.f68688c);
        this.f68688c.setLayoutManager(new LinearLayoutManager(context));
        this.f68688c.setItemAnimator(new DefaultItemAnimator());
    }

    public RecyclerView getContentView() {
        return this.f68688c;
    }

    public View getHeader() {
        return this.f68687b;
    }

    public void setContentViewAdapter(RecyclerView.Adapter adapter) {
        ExpandableSubItemsAdapter expandableSubItemsAdapter = new ExpandableSubItemsAdapter(adapter);
        this.f68689d = expandableSubItemsAdapter;
        this.f68688c.setAdapter(expandableSubItemsAdapter);
    }

    public ExpandableItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ExpandableItem(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a(context, attributeSet);
    }
}
