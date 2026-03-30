package org.apache.commons.lang3.concurrent;

import androidx.lifecycle.c;
import java.beans.PropertyChangeSupport;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractCircuitBreaker<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicReference<State> f84743a = new AtomicReference<>(State.CLOSED);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PropertyChangeSupport f84744b = new PropertyChangeSupport(this);

    protected enum State {
        CLOSED { // from class: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.State.1
            @Override // org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.State
            public State oppositeState() {
                return State.OPEN;
            }
        },
        OPEN { // from class: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.State.2
            @Override // org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.State
            public State oppositeState() {
                return State.CLOSED;
            }
        };

        public abstract State oppositeState();
    }

    protected static boolean b(State state) {
        return state == State.OPEN;
    }

    protected void a(State state) {
        if (c.a(this.f84743a, state.oppositeState(), state)) {
            this.f84744b.firePropertyChange("open", !b(state), b(state));
        }
    }
}
