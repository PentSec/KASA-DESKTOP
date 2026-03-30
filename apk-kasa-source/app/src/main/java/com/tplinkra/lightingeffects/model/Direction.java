package com.tplinkra.lightingeffects.model;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.tplinkra.iot.exceptions.InvalidRequestException;

/* JADX INFO: loaded from: classes7.dex */
public enum Direction {
    FORWARD,
    BACKWARD,
    PINGPONG,
    RANDOM;

    public static final class DirectionDeserializer implements g<Direction> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public Direction deserialize(h hVar, java.lang.reflect.Type type, f fVar) throws JsonParseException {
            try {
                return Direction.valueOf(hVar.j().toUpperCase());
            } catch (Exception e11) {
                throw new InvalidRequestException(e11);
            }
        }
    }
}
