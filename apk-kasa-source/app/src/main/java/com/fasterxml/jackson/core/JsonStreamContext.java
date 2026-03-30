package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.CharTypes;
import io.netty.util.internal.StringUtil;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes.dex */
public abstract class JsonStreamContext {
    protected int _index;
    protected int _type;

    protected JsonStreamContext() {
    }

    public final int getCurrentIndex() {
        int i11 = this._index;
        if (i11 < 0) {
            return 0;
        }
        return i11;
    }

    public abstract String getCurrentName();

    public abstract Object getCurrentValue();

    public final int getEntryCount() {
        return this._index + 1;
    }

    public abstract JsonStreamContext getParent();

    public final boolean inArray() {
        return this._type == 1;
    }

    public final boolean inObject() {
        return this._type == 2;
    }

    public final boolean inRoot() {
        return this._type == 0;
    }

    public abstract void setCurrentValue(Object obj);

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        int i11 = this._type;
        if (i11 == 0) {
            sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        } else if (i11 != 1) {
            sb2.append('{');
            String currentName = getCurrentName();
            if (currentName != null) {
                sb2.append(StringUtil.DOUBLE_QUOTE);
                CharTypes.appendQuoted(sb2, currentName);
                sb2.append(StringUtil.DOUBLE_QUOTE);
            } else {
                sb2.append('?');
            }
            sb2.append('}');
        } else {
            sb2.append('[');
            sb2.append(getCurrentIndex());
            sb2.append(']');
        }
        return sb2.toString();
    }

    public String typeDesc() {
        int i11 = this._type;
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? "?" : "Object" : "Array" : "root";
    }

    protected JsonStreamContext(JsonStreamContext jsonStreamContext) {
        this._type = jsonStreamContext._type;
        this._index = jsonStreamContext._index;
    }

    protected JsonStreamContext(int i11, int i12) {
        this._type = i11;
        this._index = i12;
    }
}
