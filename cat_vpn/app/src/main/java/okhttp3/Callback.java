package okhttp3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface Callback {
    void onFailure(IOException iOException);

    void onResponse(Response response);
}
