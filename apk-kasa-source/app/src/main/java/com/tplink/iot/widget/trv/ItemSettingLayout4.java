package com.tplink.iot.widget.trv;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.BindingAdapter;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ItemSettingLayout4.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\b¢\u0006\u0004\b$\u0010%J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006'"}, d2 = {"Lcom/tplink/iot/widget/trv/ItemSettingLayout4;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "text", "Lpf0/j;", "setTitleHint", "setLeftInfo", "setRightAnnotation", "", "drawableResId", "setRightArrowDrawable", "", "isVisible", "setRightAnnotationVisibility", "setLeftInfoVisibility", "Lcom/tplink/hellotp/ui/TextViewPlus;", "a", "Lcom/tplink/hellotp/ui/TextViewPlus;", "itemTitleHint", "b", "itemLeftInfoTv", "c", "rightAnnotationTv", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "rightArrow", "Landroid/view/View;", "e", "Landroid/view/View;", "bottomDivider", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ItemSettingLayout4 extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextViewPlus itemTitleHint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextViewPlus itemLeftInfoTv;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextViewPlus rightAnnotationTv;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ImageView rightArrow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final View bottomDivider;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f63719f;

    /* JADX INFO: renamed from: com.tplink.iot.widget.trv.ItemSettingLayout4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ItemSettingLayout4.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0007J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0007¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/widget/trv/ItemSettingLayout4$a;", "", "Lcom/tplink/iot/widget/trv/ItemSettingLayout4;", "view", "", "text", "Lpf0/j;", "f", "a", "c", "", "drawableResId", "e", "", "isVisible", "d", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        @BindingAdapter({"leftInfo"})
        public final void a(ItemSettingLayout4 view, CharSequence charSequence) {
            kotlin.jvm.internal.j.h(view, "view");
            if (charSequence == null) {
                charSequence = "";
            }
            view.setLeftInfo(charSequence);
        }

        @BindingAdapter({"leftInfoVisibility"})
        public final void b(ItemSettingLayout4 view, boolean z11) {
            kotlin.jvm.internal.j.h(view, "view");
            view.setLeftInfoVisibility(z11);
        }

        @BindingAdapter({"rightAnnotation"})
        public final void c(ItemSettingLayout4 view, CharSequence charSequence) {
            kotlin.jvm.internal.j.h(view, "view");
            if (charSequence == null) {
                charSequence = "";
            }
            view.setRightAnnotation(charSequence);
        }

        @BindingAdapter({"rightAnnotationVisibility"})
        public final void d(ItemSettingLayout4 view, boolean z11) {
            kotlin.jvm.internal.j.h(view, "view");
            view.setRightAnnotationVisibility(z11);
        }

        @BindingAdapter({"rightArrowDrawable"})
        public final void e(ItemSettingLayout4 view, int i11) {
            kotlin.jvm.internal.j.h(view, "view");
            view.setRightArrowDrawable(i11);
        }

        @BindingAdapter({"titleHint"})
        public final void f(ItemSettingLayout4 view, CharSequence charSequence) {
            kotlin.jvm.internal.j.h(view, "view");
            if (charSequence == null) {
                charSequence = "";
            }
            view.setTitleHint(charSequence);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSettingLayout4(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    @BindingAdapter({"leftInfo"})
    public static final void setLeftInfo(ItemSettingLayout4 itemSettingLayout4, CharSequence charSequence) {
        INSTANCE.a(itemSettingLayout4, charSequence);
    }

    @BindingAdapter({"leftInfoVisibility"})
    public static final void setLeftInfoVisibility(ItemSettingLayout4 itemSettingLayout4, boolean z11) {
        INSTANCE.b(itemSettingLayout4, z11);
    }

    @BindingAdapter({"rightAnnotation"})
    public static final void setRightAnnotation(ItemSettingLayout4 itemSettingLayout4, CharSequence charSequence) {
        INSTANCE.c(itemSettingLayout4, charSequence);
    }

    @BindingAdapter({"rightAnnotationVisibility"})
    public static final void setRightAnnotationVisibility(ItemSettingLayout4 itemSettingLayout4, boolean z11) {
        INSTANCE.d(itemSettingLayout4, z11);
    }

    @BindingAdapter({"rightArrowDrawable"})
    public static final void setRightArrowDrawable(ItemSettingLayout4 itemSettingLayout4, int i11) {
        INSTANCE.e(itemSettingLayout4, i11);
    }

    @BindingAdapter({"titleHint"})
    public static final void setTitleHint(ItemSettingLayout4 itemSettingLayout4, CharSequence charSequence) {
        INSTANCE.f(itemSettingLayout4, charSequence);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSettingLayout4(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void setLeftInfo(CharSequence text) {
        kotlin.jvm.internal.j.h(text, "text");
        this.itemLeftInfoTv.setText(text);
    }

    public final void setLeftInfoVisibility(boolean z11) {
        this.itemLeftInfoTv.setVisibility(z11 ? 0 : 8);
    }

    public final void setRightAnnotation(CharSequence text) {
        kotlin.jvm.internal.j.h(text, "text");
        this.rightAnnotationTv.setText(text);
    }

    public final void setRightAnnotationVisibility(boolean z11) {
        this.rightAnnotationTv.setVisibility(z11 ? 0 : 8);
    }

    public final void setRightArrowDrawable(int i11) {
        this.rightArrow.setImageResource(i11);
    }

    public final void setTitleHint(CharSequence text) {
        kotlin.jvm.internal.j.h(text, "text");
        this.itemTitleHint.setText(text);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemSettingLayout4(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63719f = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.view_item_setting_title_layout4, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.item_title_hint);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.item_title_hint)");
        TextViewPlus textViewPlus = (TextViewPlus) viewFindViewById;
        this.itemTitleHint = textViewPlus;
        View viewFindViewById2 = findViewById(R.id.item_left_info_tv);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.item_left_info_tv)");
        TextViewPlus textViewPlus2 = (TextViewPlus) viewFindViewById2;
        this.itemLeftInfoTv = textViewPlus2;
        View viewFindViewById3 = findViewById(R.id.right_annotation_tv);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.right_annotation_tv)");
        TextViewPlus textViewPlus3 = (TextViewPlus) viewFindViewById3;
        this.rightAnnotationTv = textViewPlus3;
        View viewFindViewById4 = findViewById(R.id.right_arrow);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.right_arrow)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.rightArrow = imageView;
        View viewFindViewById5 = findViewById(R.id.bottom_divider);
        kotlin.jvm.internal.j.g(viewFindViewById5, "findViewById(R.id.bottom_divider)");
        this.bottomDivider = viewFindViewById5;
        int i12 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, oo.b.ItemSettingLayout4, 0, 0);
        kotlin.jvm.internal.j.g(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…ItemSettingLayout4, 0, 0)");
        try {
            textViewPlus.setText(typedArrayObtainStyledAttributes.getString(5));
            textViewPlus2.setText(typedArrayObtainStyledAttributes.getString(0));
            textViewPlus3.setText(typedArrayObtainStyledAttributes.getString(2));
            imageView.setImageResource(typedArrayObtainStyledAttributes.getResourceId(4, R.drawable.trv_arrow_right));
            textViewPlus3.setVisibility(typedArrayObtainStyledAttributes.getBoolean(3, true) ? 0 : 8);
            if (!typedArrayObtainStyledAttributes.getBoolean(1, false)) {
                i12 = 8;
            }
            textViewPlus2.setVisibility(i12);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ ItemSettingLayout4(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
