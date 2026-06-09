package androidx.core.app;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat$BigTextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationCompat$Builder {
    public final boolean mAllowSystemGeneratedContextualActions;
    public final String mChannelId;
    public PendingIntent mContentIntent;
    public CharSequence mContentText;
    public CharSequence mContentTitle;
    public final Context mContext;
    public Bundle mExtras;
    public final Notification mNotification;
    public final ArrayList mPeople;
    public NotificationCompat$BigTextStyle mStyle;
    public CharSequence mSubText;
    public final ArrayList mActions = new ArrayList();
    public final ArrayList mPersonList = new ArrayList();
    public final ArrayList mInvisibleActions = new ArrayList();
    public boolean mShowWhen = true;
    public int mColor = 0;

    public NotificationCompat$Builder(Context context, String str) {
        Notification notification = new Notification();
        this.mNotification = notification;
        this.mContext = context;
        this.mChannelId = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.mPeople = new ArrayList();
        this.mAllowSystemGeneratedContextualActions = true;
    }

    public static CharSequence limitCharSequenceLength(String str) {
        return str.length() > 5120 ? str.subSequence(0, 5120) : str;
    }

    public final Notification build() {
        Bundle bundle;
        new ArrayList();
        Bundle bundle2 = new Bundle();
        int i = Build.VERSION.SDK_INT;
        Context context = this.mContext;
        String str = this.mChannelId;
        Notification.Builder builderCreateBuilder = i >= 26 ? NotificationCompatBuilder$Api26Impl.createBuilder(context, str) : new Notification.Builder(context);
        Notification notification = this.mNotification;
        builderCreateBuilder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.mContentTitle).setContentText(this.mContentText).setContentInfo(null).setContentIntent(this.mContentIntent).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        NotificationCompatBuilder$Api16Impl.setPriority(NotificationCompatBuilder$Api16Impl.setUsesChronometer(NotificationCompatBuilder$Api16Impl.setSubText(builderCreateBuilder, this.mSubText), false), 0);
        Iterator it = this.mActions.iterator();
        if (it.hasNext()) {
            _BOUNDARY$$ExternalSyntheticOutline0.m(it.next());
            throw null;
        }
        Bundle bundle3 = this.mExtras;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        NotificationCompatBuilder$Api17Impl.setShowWhen(builderCreateBuilder, this.mShowWhen);
        NotificationCompatBuilder$Api20Impl.setLocalOnly(builderCreateBuilder, false);
        NotificationCompatBuilder$Api20Impl.setGroup(builderCreateBuilder, null);
        NotificationCompatBuilder$Api20Impl.setSortKey(builderCreateBuilder, null);
        NotificationCompatBuilder$Api20Impl.setGroupSummary(builderCreateBuilder, false);
        NotificationCompatBuilder$Api21Impl.setCategory(builderCreateBuilder, null);
        NotificationCompatBuilder$Api21Impl.setColor(builderCreateBuilder, this.mColor);
        NotificationCompatBuilder$Api21Impl.setVisibility(builderCreateBuilder, 0);
        NotificationCompatBuilder$Api21Impl.setPublicVersion(builderCreateBuilder, null);
        NotificationCompatBuilder$Api21Impl.setSound(builderCreateBuilder, notification.sound, notification.audioAttributes);
        ArrayList arrayList = this.mPersonList;
        ArrayList arrayList2 = this.mPeople;
        List listCombineLists = arrayList2;
        if (i < 28) {
            listCombineLists = Okio.combineLists(Okio.getPeople(arrayList), arrayList2);
        }
        if (listCombineLists != null && !listCombineLists.isEmpty()) {
            Iterator it2 = listCombineLists.iterator();
            while (it2.hasNext()) {
                NotificationCompatBuilder$Api21Impl.addPerson(builderCreateBuilder, (String) it2.next());
            }
        }
        ArrayList arrayList3 = this.mInvisibleActions;
        if (arrayList3.size() > 0) {
            Bundle bundle4 = getExtras().getBundle("android.car.EXTENSIONS");
            if (bundle4 == null) {
                bundle4 = new Bundle();
            }
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            if (arrayList3.size() > 0) {
                Integer.toString(0);
                _BOUNDARY$$ExternalSyntheticOutline0.m(arrayList3.get(0));
                Object obj = NotificationCompatJellybean.sExtrasLock;
                new Bundle();
                throw null;
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            getExtras().putBundle("android.car.EXTENSIONS", bundle4);
            bundle2.putBundle("android.car.EXTENSIONS", bundle5);
        }
        int i2 = Build.VERSION.SDK_INT;
        NotificationCompatBuilder$Api19Impl.setExtras(builderCreateBuilder, this.mExtras);
        NotificationCompatBuilder$Api24Impl.setRemoteInputHistory(builderCreateBuilder, null);
        if (i2 >= 26) {
            NotificationCompatBuilder$Api26Impl.setBadgeIconType(builderCreateBuilder, 0);
            NotificationCompatBuilder$Api26Impl.setSettingsText(builderCreateBuilder, null);
            NotificationCompatBuilder$Api26Impl.setShortcutId(builderCreateBuilder, null);
            NotificationCompatBuilder$Api26Impl.setTimeoutAfter(builderCreateBuilder, 0L);
            NotificationCompatBuilder$Api26Impl.setGroupAlertBehavior(builderCreateBuilder, 0);
            if (!TextUtils.isEmpty(str)) {
                builderCreateBuilder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i2 >= 28) {
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                _BOUNDARY$$ExternalSyntheticOutline0.m(it3.next());
                throw null;
            }
        }
        if (i2 >= 29) {
            NotificationCompatBuilder$Api29Impl.setAllowSystemGeneratedContextualActions(builderCreateBuilder, this.mAllowSystemGeneratedContextualActions);
            NotificationCompatBuilder$Api29Impl.setBubbleMetadata(builderCreateBuilder, null);
        }
        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = this.mStyle;
        if (notificationCompat$BigTextStyle != null) {
            NotificationCompat$BigTextStyle.Api16Impl.bigText(NotificationCompat$BigTextStyle.Api16Impl.setBigContentTitle(NotificationCompat$BigTextStyle.Api16Impl.createBigTextStyle(builderCreateBuilder), null), notificationCompat$BigTextStyle.mBigText);
        }
        Notification notificationBuild = NotificationCompatBuilder$Api16Impl.build(builderCreateBuilder);
        if (notificationCompat$BigTextStyle != null) {
            this.mStyle.getClass();
        }
        if (notificationCompat$BigTextStyle != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return notificationBuild;
    }

    public final Bundle getExtras() {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        return this.mExtras;
    }

    public final void setStyle(NotificationCompat$BigTextStyle notificationCompat$BigTextStyle) {
        if (this.mStyle != notificationCompat$BigTextStyle) {
            this.mStyle = notificationCompat$BigTextStyle;
            if (notificationCompat$BigTextStyle.mBuilder != this) {
                notificationCompat$BigTextStyle.mBuilder = this;
                setStyle(notificationCompat$BigTextStyle);
            }
        }
    }
}
