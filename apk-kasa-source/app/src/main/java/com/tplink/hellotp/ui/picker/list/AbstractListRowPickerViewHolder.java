package com.tplink.hellotp.ui.picker.list;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.hellotp.ui.CheckableImageView;
import u7.i;
import un.b;
import wn.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractListRowPickerViewHolder<VM extends b> extends AbstractPickerViewHolder<VM> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    protected ImageView f22651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private TextView f22652g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private CheckableImageView f22653i;

    public AbstractListRowPickerViewHolder(View view, a aVar) {
        super(view, aVar);
        ImageView imageView = (ImageView) view.findViewById(i.image_row_start);
        this.f22651f = imageView;
        imageView.setActivated(true);
        this.f22652g = (TextView) view.findViewById(i.text_control_name);
        this.f22653i = (CheckableImageView) view.findViewById(i.checkable);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    public void b(boolean z11) {
        this.f22653i.setChecked(z11);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    public boolean c() {
        return this.f22653i.isChecked();
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    public void g(VM vm2) {
        this.f22652g.setText(vm2.getName());
        this.f22653i.b(vm2.getIsRowSelected());
        this.f22653i.setVisibility(vm2.getIsRowSelectable() ? 0 : 4);
    }
}
