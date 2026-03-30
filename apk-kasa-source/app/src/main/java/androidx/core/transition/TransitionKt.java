package androidx.core.transition;

import android.annotation.SuppressLint;
import android.transition.Transition;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a&\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0087\bø\u0001\u0000\u001a&\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0087\bø\u0001\u0000\u001a&\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0087\bø\u0001\u0000\u001a&\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0087\bø\u0001\u0000\u001a&\u0010\t\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0087\bø\u0001\u0000\u001a~\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0006\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0006\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0087\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"Landroid/transition/Transition;", "Lkotlin/Function1;", "Lpf0/j;", "action", "Landroid/transition/Transition$TransitionListener;", "doOnEnd", "doOnStart", "doOnCancel", "doOnResume", "doOnPause", "onEnd", "onStart", "onCancel", "onResume", "onPause", "addListener", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
@SuppressLint({"ClassVerificationFailure"})
public final class TransitionKt {
    @RequiresApi(19)
    public static final Transition.TransitionListener addListener(Transition transition, l<? super Transition, j> onEnd, l<? super Transition, j> onStart, l<? super Transition, j> onCancel, l<? super Transition, j> onResume, l<? super Transition, j> onPause) {
        kotlin.jvm.internal.j.h(transition, "<this>");
        kotlin.jvm.internal.j.h(onEnd, "onEnd");
        kotlin.jvm.internal.j.h(onStart, "onStart");
        kotlin.jvm.internal.j.h(onCancel, "onCancel");
        kotlin.jvm.internal.j.h(onResume, "onResume");
        kotlin.jvm.internal.j.h(onPause, "onPause");
        TransitionKt$addListener$listener$1 transitionKt$addListener$listener$1 = new TransitionKt$addListener$listener$1(onEnd, onResume, onPause, onCancel, onStart);
        transition.addListener(transitionKt$addListener$listener$1);
        return transitionKt$addListener$listener$1;
    }

    public static /* synthetic */ Transition.TransitionListener addListener$default(Transition transition, l onEnd, l lVar, l lVar2, l onResume, l onPause, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            onEnd = new l<Transition, j>() { // from class: androidx.core.transition.TransitionKt.addListener.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Transition transition2) {
                    invoke2(transition2);
                    return j.f86523a;
                }
            };
        }
        if ((i11 & 2) != 0) {
            lVar = new l<Transition, j>() { // from class: androidx.core.transition.TransitionKt.addListener.2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Transition transition2) {
                    invoke2(transition2);
                    return j.f86523a;
                }
            };
        }
        l onStart = lVar;
        if ((i11 & 4) != 0) {
            lVar2 = new l<Transition, j>() { // from class: androidx.core.transition.TransitionKt.addListener.3
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Transition transition2) {
                    invoke2(transition2);
                    return j.f86523a;
                }
            };
        }
        l onCancel = lVar2;
        if ((i11 & 8) != 0) {
            onResume = new l<Transition, j>() { // from class: androidx.core.transition.TransitionKt.addListener.4
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Transition transition2) {
                    invoke2(transition2);
                    return j.f86523a;
                }
            };
        }
        if ((i11 & 16) != 0) {
            onPause = new l<Transition, j>() { // from class: androidx.core.transition.TransitionKt.addListener.5
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Transition transition2) {
                    invoke2(transition2);
                    return j.f86523a;
                }
            };
        }
        kotlin.jvm.internal.j.h(transition, "<this>");
        kotlin.jvm.internal.j.h(onEnd, "onEnd");
        kotlin.jvm.internal.j.h(onStart, "onStart");
        kotlin.jvm.internal.j.h(onCancel, "onCancel");
        kotlin.jvm.internal.j.h(onResume, "onResume");
        kotlin.jvm.internal.j.h(onPause, "onPause");
        TransitionKt$addListener$listener$1 transitionKt$addListener$listener$1 = new TransitionKt$addListener$listener$1(onEnd, onResume, onPause, onCancel, onStart);
        transition.addListener(transitionKt$addListener$listener$1);
        return transitionKt$addListener$listener$1;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnCancel(Transition transition, final l<? super Transition, j> action) {
        kotlin.jvm.internal.j.h(transition, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
                action.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnEnd(Transition transition, final l<? super Transition, j> action) {
        kotlin.jvm.internal.j.h(transition, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
                action.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnPause(Transition transition, final l<? super Transition, j> action) {
        kotlin.jvm.internal.j.h(transition, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnPause$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
                action.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnResume(Transition transition, final l<? super Transition, j> action) {
        kotlin.jvm.internal.j.h(transition, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnResume$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
                action.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnStart(Transition transition, final l<? super Transition, j> action) {
        kotlin.jvm.internal.j.h(transition, "<this>");
        kotlin.jvm.internal.j.h(action, "action");
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnStart$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                kotlin.jvm.internal.j.h(transition2, "transition");
                action.invoke(transition2);
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }
}
