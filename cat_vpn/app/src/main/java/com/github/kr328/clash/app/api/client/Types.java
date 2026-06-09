package com.github.kr328.clash.app.api.client;

import java.util.regex.Pattern;
import kotlin.UInt;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes.dex */
public abstract class Types {
    public static final MediaType Json;

    static {
        Pattern pattern = MediaType.TYPE_SUBTYPE;
        Json = UInt.Companion.get("application/json");
    }
}
