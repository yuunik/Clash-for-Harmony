package rikka.preference;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceProvider extends ContentProvider implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final RemoteCallbackList mListeners = new RemoteCallbackList();
    public SharedPreferences mSharedPreferences;

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        SharedPreferences sharedPreferences = context.getSharedPreferences("store", 0);
        this.mSharedPreferences = sharedPreferences;
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        new Uri.Builder().scheme("content").authority(providerInfo.authority).build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle call(java.lang.String r5, java.lang.String r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rikka.preference.PreferenceProvider.call(java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public final Bundle edit(boolean z, Bundle bundle) {
        String str;
        Object obj;
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        ArrayList<String> stringArrayList = bundle.getStringArrayList("editor_actions");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("editor_keys");
        List list = (List) bundle.getSerializable("editor_values");
        Objects.requireNonNull(stringArrayList);
        Objects.requireNonNull(stringArrayList2);
        Objects.requireNonNull(list);
        for (int i = 0; i < stringArrayList.size(); i++) {
            String str2 = stringArrayList.get(i);
            str = stringArrayList2.get(i);
            obj = list.get(i);
            str2.getClass();
            switch (str2) {
                case "putStringSet":
                    editorEdit.putStringSet(str, (Set) obj);
                    break;
                case "putInt":
                    editorEdit.putInt(str, ((Integer) obj).intValue());
                    break;
                case "remove":
                    editorEdit.remove(str);
                    break;
                case "putString":
                    editorEdit.putString(str, (String) obj);
                    break;
                case "putLong":
                    editorEdit.putLong(str, ((Long) obj).longValue());
                    break;
                case "clear":
                    editorEdit.clear();
                    break;
                case "putBoolean":
                    editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
                    break;
                case "putFloat":
                    editorEdit.putFloat(str, ((Float) obj).floatValue());
                    break;
            }
        }
        if (!z) {
            editorEdit.apply();
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("result", editorEdit.commit());
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        RemoteCallbackList remoteCallbackList = this.mListeners;
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        while (iBeginBroadcast > 0) {
            iBeginBroadcast--;
            IMultiProcessPreferenceChangeListener iMultiProcessPreferenceChangeListener = (IMultiProcessPreferenceChangeListener) remoteCallbackList.getBroadcastItem(iBeginBroadcast);
            if (iMultiProcessPreferenceChangeListener != null) {
                try {
                    iMultiProcessPreferenceChangeListener.onPreferenceChanged(str);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
        remoteCallbackList.finishBroadcast();
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
