package com.tplink.libbaseui.base.widget.effect.elasticscale;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.FloatRange;
import com.google.android.material.math.MathUtils;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: ElasticScaleEffect.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0003\u0014\u001a\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0004J:\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fJ\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0004J:\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fJ\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect;", "", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b;", "params", "", "factor", "g", "h", "i", "Landroid/view/View;", "view", "Lpf0/j;", "j", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lkotlin/Function1;", "Landroid/view/ViewPropertyAnimator;", "animatorConfigure", "c", "e", "a", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$Direction;", "direction", "f", "<init>", "()V", "Direction", "b", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class ElasticScaleEffect {

    /* JADX INFO: compiled from: ElasticScaleEffect.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$Direction;", "", "(Ljava/lang/String;I)V", "UPWARDS", "DOWNWARDS", "LEFTWARDS", "RIGHTWARDS", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Direction {
        UPWARDS,
        DOWNWARDS,
        LEFTWARDS,
        RIGHTWARDS
    }

    /* JADX INFO: compiled from: ElasticScaleEffect.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\b&\u0018\u0000 \u00032\u00020\u0001:\u0005\u0003\b\f\u0006\nB\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b;", "", "", "a", "()F", "originScaleX", "d", "targetScaleX", "b", "originScaleY", "e", "targetScaleY", "c", "originTranslation", "f", "targetTranslation", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {

        /* JADX INFO: renamed from: com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ElasticScaleEffect.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$b;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b;", "", "b", "F", "a", "()F", "originScaleX", "c", "d", "targetScaleX", "originScaleY", "e", "targetScaleY", "f", "originTranslation", "g", "targetTranslation", "<init>", "()V", "h", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static class C0403b extends b {

            /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
            private final float originTranslation;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final float originScaleX = 1.0f;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleX = 0.96f;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
            private final float originScaleY = 1.0f;

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleY = 1.04f;

            /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
            private final float targetTranslation = 36.0f;

            /* JADX INFO: renamed from: com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect$b$b$a, reason: from kotlin metadata */
            /* JADX INFO: compiled from: ElasticScaleEffect.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$b$a;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$b;", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class Companion extends C0403b {
                public /* synthetic */ Companion(f fVar) {
                    this();
                }

                private Companion() {
                }
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: a, reason: from getter */
            public float getOriginScaleX() {
                return this.originScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public float getOriginScaleY() {
                return this.originScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: c, reason: from getter */
            public float getOriginTranslation() {
                return this.originTranslation;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: d, reason: from getter */
            public float getTargetScaleX() {
                return this.targetScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: e, reason: from getter */
            public float getTargetScaleY() {
                return this.targetScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: f, reason: from getter */
            public float getTargetTranslation() {
                return this.targetTranslation;
            }
        }

        /* JADX INFO: compiled from: ElasticScaleEffect.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$c;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b;", "", "b", "F", "a", "()F", "originScaleX", "c", "d", "targetScaleX", "originScaleY", "e", "targetScaleY", "f", "originTranslation", "g", "targetTranslation", "<init>", "()V", "h", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static class c extends b {

            /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
            private final float originTranslation;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final float originScaleX = 1.0f;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleX = 1.04f;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
            private final float originScaleY = 1.0f;

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleY = 0.96f;

            /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
            private final float targetTranslation = -36.0f;

            /* JADX INFO: renamed from: com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect$b$c$a, reason: from kotlin metadata */
            /* JADX INFO: compiled from: ElasticScaleEffect.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$c$a;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$c;", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class Companion extends c {
                public /* synthetic */ Companion(f fVar) {
                    this();
                }

                private Companion() {
                }
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: a, reason: from getter */
            public float getOriginScaleX() {
                return this.originScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public float getOriginScaleY() {
                return this.originScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: c, reason: from getter */
            public float getOriginTranslation() {
                return this.originTranslation;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: d, reason: from getter */
            public float getTargetScaleX() {
                return this.targetScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: e, reason: from getter */
            public float getTargetScaleY() {
                return this.targetScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: f, reason: from getter */
            public float getTargetTranslation() {
                return this.targetTranslation;
            }
        }

        /* JADX INFO: compiled from: ElasticScaleEffect.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$d;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b;", "", "b", "F", "a", "()F", "originScaleX", "c", "d", "targetScaleX", "originScaleY", "e", "targetScaleY", "f", "originTranslation", "g", "targetTranslation", "<init>", "()V", "h", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static class d extends b {

            /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final float originScaleX;

            /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
            private final float originTranslation;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleX = 1.04f;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
            private final float originScaleY = 1.0f;

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleY = 0.96f;

            /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
            private final float targetTranslation = 36.0f;

            /* JADX INFO: renamed from: com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect$b$d$a, reason: from kotlin metadata */
            /* JADX INFO: compiled from: ElasticScaleEffect.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$d$a;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$d;", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class Companion extends d {
                public /* synthetic */ Companion(f fVar) {
                    this();
                }

                private Companion() {
                }
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: a, reason: from getter */
            public float getOriginScaleX() {
                return this.originScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public float getOriginScaleY() {
                return this.originScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: c, reason: from getter */
            public float getOriginTranslation() {
                return this.originTranslation;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: d, reason: from getter */
            public float getTargetScaleX() {
                return this.targetScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: e, reason: from getter */
            public float getTargetScaleY() {
                return this.targetScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: f, reason: from getter */
            public float getTargetTranslation() {
                return this.targetTranslation;
            }
        }

        /* JADX INFO: compiled from: ElasticScaleEffect.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$e;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b;", "", "b", "F", "a", "()F", "originScaleX", "c", "d", "targetScaleX", "originScaleY", "e", "targetScaleY", "f", "originTranslation", "g", "targetTranslation", "<init>", "()V", "h", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static class e extends b {

            /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
            private final float originTranslation;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final float originScaleX = 1.0f;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleX = 0.96f;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
            private final float originScaleY = 1.0f;

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            private final float targetScaleY = 1.04f;

            /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
            private final float targetTranslation = -36.0f;

            /* JADX INFO: renamed from: com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect$b$e$a, reason: from kotlin metadata */
            /* JADX INFO: compiled from: ElasticScaleEffect.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$e$a;", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect$b$e;", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class Companion extends e {
                public /* synthetic */ Companion(f fVar) {
                    this();
                }

                private Companion() {
                }
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: a, reason: from getter */
            public float getOriginScaleX() {
                return this.originScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public float getOriginScaleY() {
                return this.originScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: c, reason: from getter */
            public float getOriginTranslation() {
                return this.originTranslation;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: d, reason: from getter */
            public float getTargetScaleX() {
                return this.targetScaleX;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: e, reason: from getter */
            public float getTargetScaleY() {
                return this.targetScaleY;
            }

            @Override // com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect.b
            /* JADX INFO: renamed from: f, reason: from getter */
            public float getTargetTranslation() {
                return this.targetTranslation;
            }
        }

        /* JADX INFO: renamed from: a */
        public abstract float getOriginScaleX();

        /* JADX INFO: renamed from: b */
        public abstract float getOriginScaleY();

        /* JADX INFO: renamed from: c */
        public abstract float getOriginTranslation();

        /* JADX INFO: renamed from: d */
        public abstract float getTargetScaleX();

        /* JADX INFO: renamed from: e */
        public abstract float getTargetScaleY();

        /* JADX INFO: renamed from: f */
        public abstract float getTargetTranslation();
    }

    /* JADX INFO: compiled from: ElasticScaleEffect.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65125a;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.UPWARDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.DOWNWARDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Direction.LEFTWARDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Direction.RIGHTWARDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f65125a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(ElasticScaleEffect elasticScaleEffect, View view, float f11, long j11, l lVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateDownwards");
        }
        if ((i11 & 4) != 0) {
            j11 = 300;
        }
        long j12 = j11;
        if ((i11 & 8) != 0) {
            lVar = null;
        }
        elasticScaleEffect.a(view, f11, j12, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(ElasticScaleEffect elasticScaleEffect, View view, float f11, long j11, l lVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateUpwards");
        }
        if ((i11 & 4) != 0) {
            j11 = 300;
        }
        long j12 = j11;
        if ((i11 & 8) != 0) {
            lVar = null;
        }
        elasticScaleEffect.c(view, f11, j12, lVar);
    }

    private final float g(b params, @FloatRange(from = 0.0d, to = 1.0d) float factor) {
        return MathUtils.lerp(params.getOriginScaleX(), params.getTargetScaleX(), factor);
    }

    private final float h(b params, @FloatRange(from = 0.0d, to = 1.0d) float factor) {
        return MathUtils.lerp(params.getOriginScaleY(), params.getTargetScaleY(), factor);
    }

    private final float i(b params, @FloatRange(from = 0.0d, to = 1.0d) float factor) {
        return MathUtils.lerp(params.getOriginTranslation(), params.getTargetTranslation(), factor);
    }

    public final void a(View view, @FloatRange(from = 0.0d, to = 1.0d) float f11, long j11, l<? super ViewPropertyAnimator, j> lVar) {
        kotlin.jvm.internal.j.h(view, "view");
        b bVarF = f(Direction.DOWNWARDS);
        view.setPivotY(0.0f);
        ViewPropertyAnimator it = view.animate().scaleX(g(bVarF, f11)).scaleY(h(bVarF, f11)).translationY(i(bVarF, f11)).setDuration(j11);
        if (lVar != null) {
            kotlin.jvm.internal.j.g(it, "it");
            lVar.invoke(it);
        }
        it.start();
    }

    public final void c(View view, @FloatRange(from = 0.0d, to = 1.0d) float f11, long j11, l<? super ViewPropertyAnimator, j> lVar) {
        kotlin.jvm.internal.j.h(view, "view");
        b bVarF = f(Direction.UPWARDS);
        view.setPivotY(view.getHeight());
        ViewPropertyAnimator it = view.animate().scaleX(g(bVarF, f11)).scaleY(h(bVarF, f11)).translationY(i(bVarF, f11)).setDuration(j11);
        if (lVar != null) {
            kotlin.jvm.internal.j.g(it, "it");
            lVar.invoke(it);
        }
        it.start();
    }

    public final void e(View view, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        kotlin.jvm.internal.j.h(view, "view");
        b bVarF = f(Direction.DOWNWARDS);
        view.setPivotY(0.0f);
        view.setScaleX(g(bVarF, f11));
        view.setScaleY(h(bVarF, f11));
        view.setTranslationY(i(bVarF, f11));
    }

    public b f(Direction direction) {
        kotlin.jvm.internal.j.h(direction, "direction");
        int i11 = c.f65125a[direction.ordinal()];
        if (i11 == 1) {
            return b.e.INSTANCE;
        }
        if (i11 == 2) {
            return b.C0403b.INSTANCE;
        }
        if (i11 == 3) {
            return b.c.INSTANCE;
        }
        if (i11 == 4) {
            return b.d.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void j(View view, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        kotlin.jvm.internal.j.h(view, "view");
        b bVarF = f(Direction.UPWARDS);
        view.setPivotY(view.getHeight());
        view.setScaleX(g(bVarF, f11));
        view.setScaleY(h(bVarF, f11));
        view.setTranslationY(i(bVarF, f11));
    }
}
