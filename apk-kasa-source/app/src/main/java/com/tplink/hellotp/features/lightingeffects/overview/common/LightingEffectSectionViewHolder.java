package com.tplink.hellotp.features.lightingeffects.overview.common;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import bd.d;
import com.bumptech.glide.c;
import com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.f;
import u7.h;
import u7.i;
import u7.p;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: LightingEffectSectionViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u0004\u0018\u00010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b\u001c\u0010 \"\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectSectionViewHolder;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerViewHolder;", "Lyh/a;", "viewModel", "Lpf0/j;", "s", "q", "r", "", "c", "selected", "b", "n", "Landroid/animation/Animator;", "p", "Lwn/a;", "f", "Lwn/a;", "multiSelector", "Landroid/widget/ImageView;", "g", "Landroid/widget/ImageView;", "iconBorderImageView", "i", "iconImageView", "k", "iconSelectedIndicatorView", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "nameTextView", "Lyh/a;", "()Lyh/a;", "setViewModel", "(Lyh/a;)V", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;Lwn/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectSectionViewHolder extends AbstractPickerViewHolder<LightingEffectItemViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final wn.a multiSelector;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ImageView iconBorderImageView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImageView iconImageView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ImageView iconSelectedIndicatorView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView nameTextView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private LightingEffectItemViewModel viewModel;

    /* JADX INFO: compiled from: LightingEffectSectionViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectSectionViewHolder$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationStart", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f18230a;

        a(TextView textView) {
            this.f18230a = textView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationStart(animation);
            this.f18230a.setTextColor(ContextCompat.getColor(this.f18230a.getContext(), f.selector_lighting_effect_icon_text_color));
        }
    }

    /* JADX INFO: compiled from: LightingEffectSectionViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectSectionViewHolder$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationStart", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f18231a;

        b(ImageView imageView) {
            this.f18231a = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationStart(animation);
            this.f18231a.setAlpha(1.0f);
        }
    }

    public LightingEffectSectionViewHolder(View view, wn.a aVar) {
        super(view, aVar);
        this.multiSelector = aVar;
        this.iconBorderImageView = view != null ? (ImageView) view.findViewById(i.image_icon_border) : null;
        this.iconImageView = view != null ? (ImageView) view.findViewById(i.image_icon) : null;
        this.iconSelectedIndicatorView = view != null ? (ImageView) view.findViewById(i.image_icon_selected_indicator) : null;
        this.nameTextView = view != null ? (TextView) view.findViewById(i.text_name) : null;
    }

    private final void q(LightingEffectItemViewModel lightingEffectItemViewModel) {
        if (lightingEffectItemViewModel.k()) {
            ImageView imageView = this.iconImageView;
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), h.ic_create_new));
                return;
            }
            return;
        }
        if (!(lightingEffectItemViewModel.getLightingEffect() instanceof CustomizedEffect)) {
            ImageView imageView2 = this.iconImageView;
            if (imageView2 != null) {
                com.bumptech.glide.h<Drawable> hVarV = c.u(imageView2.getContext()).v(lightingEffectItemViewModel.getImageUrl());
                int i11 = h.camera_preset_placeholder;
                hVarV.n(i11).g0(i11).I0(imageView2);
                return;
            }
            return;
        }
        List<Integer> listI = com.tplink.hellotp.domain.lightingeffects.c.i((CustomizedEffect) lightingEffectItemViewModel.getLightingEffect());
        ImageView imageView3 = this.iconImageView;
        if (imageView3 != null) {
            com.bumptech.glide.h<Drawable> hVarT = c.u(imageView3.getContext()).t(Integer.valueOf(h.lighting_effect_transparent_image));
            int i12 = h.camera_preset_placeholder;
            com.bumptech.glide.h hVarG0 = hVarT.n(i12).g0(i12);
            Context context = imageView3.getContext();
            j.g(context, "it.context");
            hVarG0.s0(new d(context, listI, com.tplink.hellotp.domain.lightingeffects.c.j(lightingEffectItemViewModel.getLightingEffect()))).I0(imageView3);
        }
    }

    private final void r(LightingEffectItemViewModel lightingEffectItemViewModel) {
        ImageView imageView;
        ImageView imageView2;
        wn.a aVar = this.multiSelector;
        if (aVar != null && (imageView2 = this.iconSelectedIndicatorView) != null) {
            imageView2.setVisibility((aVar.e() && lightingEffectItemViewModel.getIsSelectable() && lightingEffectItemViewModel.getIndicatorImageRes() != 0) ? 0 : 8);
        }
        if (lightingEffectItemViewModel.getIndicatorImageRes() != 0 && (imageView = this.iconSelectedIndicatorView) != null) {
            imageView.setImageResource(lightingEffectItemViewModel.getIndicatorImageRes());
        }
        ImageView imageView3 = this.iconSelectedIndicatorView;
        if (imageView3 == null) {
            return;
        }
        imageView3.setActivated(lightingEffectItemViewModel.getIsSelected());
    }

    private final void s(LightingEffectItemViewModel lightingEffectItemViewModel) {
        if (lightingEffectItemViewModel.k()) {
            TextView textView = this.nameTextView;
            if (textView != null) {
                textView.setText(textView.getContext().getResources().getString(p.text_create_new));
                return;
            }
            return;
        }
        TextView textView2 = this.nameTextView;
        if (textView2 == null) {
            return;
        }
        textView2.setText(lightingEffectItemViewModel.name);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    public void b(boolean z11) {
        LightingEffectItemViewModel lightingEffectItemViewModel = this.viewModel;
        if (lightingEffectItemViewModel == null) {
            return;
        }
        lightingEffectItemViewModel.b(z11);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    public boolean c() {
        LightingEffectItemViewModel lightingEffectItemViewModel = this.viewModel;
        if (lightingEffectItemViewModel != null) {
            return lightingEffectItemViewModel.getIsSelected();
        }
        return false;
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void g(LightingEffectItemViewModel viewModel) {
        j.h(viewModel, "viewModel");
        this.viewModel = viewModel;
        s(viewModel);
        q(viewModel);
        r(viewModel);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final LightingEffectItemViewModel getViewModel() {
        return this.viewModel;
    }

    public final Animator p() {
        ImageView imageView = this.iconBorderImageView;
        TextView textView = this.nameTextView;
        if (imageView == null || textView == null) {
            return null;
        }
        gn.c cVarA = gn.c.c(imageView).b(0.0f).i(new DecelerateInterpolator()).h(1000L).a(new b(imageView));
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(textView, "textColor", ContextCompat.getColor(textView.getContext(), f.lighting_effect_icon_text_selected), ContextCompat.getColor(textView.getContext(), f.lighting_effect_icon_text));
        objectAnimatorOfInt.addListener(new a(textView));
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(cVarA.d(), objectAnimatorOfInt);
        return animatorSet;
    }
}
