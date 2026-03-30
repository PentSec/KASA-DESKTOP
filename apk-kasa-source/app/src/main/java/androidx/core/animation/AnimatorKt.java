package androidx.core.animation;

import android.animation.Animator;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: Animator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a&\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a&\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a&\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a&\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a \u0010\n\u001a\u00020\t*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0007\u001a \u0010\u000b\u001a\u00020\t*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0007\u001ah\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0006\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000\u001a8\u0010\u0013\u001a\u00020\t*\u00020\u00002\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"Landroid/animation/Animator;", "Lkotlin/Function1;", "Lpf0/j;", "action", "Landroid/animation/Animator$AnimatorListener;", "doOnEnd", "doOnStart", "doOnCancel", "doOnRepeat", "Landroid/animation/Animator$AnimatorPauseListener;", "doOnResume", "doOnPause", "onEnd", "onStart", "onCancel", "onRepeat", "addListener", "onResume", "onPause", "addPauseListener", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class AnimatorKt {
    public static final Animator.AnimatorListener addListener(Animator animator, l<? super Animator, j> onEnd, l<? super Animator, j> onStart, l<? super Animator, j> onCancel, l<? super Animator, j> onRepeat) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(onEnd, "onEnd");
        kotlin.jvm.internal.j.h(onStart, "onStart");
        kotlin.jvm.internal.j.h(onCancel, "onCancel");
        kotlin.jvm.internal.j.h(onRepeat, "onRepeat");
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(onRepeat, onEnd, onCancel, onStart);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    public static /* synthetic */ Animator.AnimatorListener addListener$default(Animator animator, l onEnd, l onStart, l onCancel, l onRepeat, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            onEnd = new l<Animator, j>() { // from class: androidx.core.animation.AnimatorKt.addListener.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Animator animator2) {
                    invoke2(animator2);
                    return j.f86523a;
                }
            };
        }
        if ((i11 & 2) != 0) {
            onStart = new l<Animator, j>() { // from class: androidx.core.animation.AnimatorKt.addListener.2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Animator animator2) {
                    invoke2(animator2);
                    return j.f86523a;
                }
            };
        }
        if ((i11 & 4) != 0) {
            onCancel = new l<Animator, j>() { // from class: androidx.core.animation.AnimatorKt.addListener.3
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Animator animator2) {
                    invoke2(animator2);
                    return j.f86523a;
                }
            };
        }
        if ((i11 & 8) != 0) {
            onRepeat = new l<Animator, j>() { // from class: androidx.core.animation.AnimatorKt.addListener.4
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Animator animator2) {
                    invoke2(animator2);
                    return j.f86523a;
                }
            };
        }
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(onEnd, "onEnd");
        kotlin.jvm.internal.j.h(onStart, "onStart");
        kotlin.jvm.internal.j.h(onCancel, "onCancel");
        kotlin.jvm.internal.j.h(onRepeat, "onRepeat");
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(onRepeat, onEnd, onCancel, onStart);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener addPauseListener(Animator animator, final l<? super Animator, j> onResume, final l<? super Animator, j> onPause) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(onResume, "onResume");
        kotlin.jvm.internal.j.h(onPause, "onPause");
        Animator.AnimatorPauseListener animatorPauseListener = new Animator.AnimatorPauseListener() { // from class: androidx.core.animation.AnimatorKt$addPauseListener$listener$1
            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
                onPause.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
                onResume.invoke(animator2);
            }
        };
        Api19Impl.addPauseListener(animator, animatorPauseListener);
        return animatorPauseListener;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener addPauseListener$default(Animator animator, l lVar, l lVar2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = new l<Animator, j>() { // from class: androidx.core.animation.AnimatorKt.addPauseListener.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Animator animator2) {
                    invoke2(animator2);
                    return j.f86523a;
                }
            };
        }
        if ((i11 & 2) != 0) {
            lVar2 = new l<Animator, j>() { // from class: androidx.core.animation.AnimatorKt.addPauseListener.2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Animator animator2) {
                    invoke2(animator2);
                    return j.f86523a;
                }
            };
        }
        return addPauseListener(animator, lVar, lVar2);
    }

    public static final Animator.AnimatorListener doOnCancel(Animator animator, final l<? super Animator, j> action) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
                action.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final Animator.AnimatorListener doOnEnd(Animator animator, final l<? super Animator, j> action) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
                action.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener doOnPause(Animator animator, l<? super Animator, j> action) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        return addPauseListener$default(animator, null, action, 1, null);
    }

    public static final Animator.AnimatorListener doOnRepeat(Animator animator, final l<? super Animator, j> action) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
                action.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener doOnResume(Animator animator, l<? super Animator, j> action) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        return addPauseListener$default(animator, action, null, 2, null);
    }

    public static final Animator.AnimatorListener doOnStart(Animator animator, final l<? super Animator, j> action) {
        kotlin.jvm.internal.j.h(animator, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                kotlin.jvm.internal.j.h(animator2, "animator");
                action.invoke(animator2);
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }
}
