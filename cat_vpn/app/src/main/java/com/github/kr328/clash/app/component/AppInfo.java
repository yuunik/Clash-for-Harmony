package com.github.kr328.clash.app.component;

import android.R;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppInfo {

    public final class Installed extends AppInfo {
        public final ApplicationInfo applicationInfo;
        public Drawable cachedIcon;
        public String cachedLabel;

        public Installed(ApplicationInfo applicationInfo) {
            this.applicationInfo = applicationInfo;
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final String getPackageName() {
            return this.applicationInfo.packageName;
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final boolean isSystemApp() {
            return (this.applicationInfo.flags & 1) != 0;
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final Drawable loadIcon(Context context) {
            Drawable drawableLoadIcon;
            synchronized (this) {
                drawableLoadIcon = this.cachedIcon;
                if (drawableLoadIcon == null) {
                    drawableLoadIcon = this.applicationInfo.loadIcon(context.getPackageManager());
                    this.cachedIcon = drawableLoadIcon;
                }
            }
            return drawableLoadIcon;
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final String loadLabel(Context context) {
            String string;
            synchronized (this) {
                string = this.cachedLabel;
                if (string == null) {
                    string = this.applicationInfo.loadLabel(context.getPackageManager()).toString();
                    this.cachedLabel = string;
                }
            }
            return string;
        }
    }

    public final class Uninstalled extends AppInfo {
        public final String packageName;

        public Uninstalled(String str) {
            this.packageName = str;
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final String getPackageName() {
            return this.packageName;
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final boolean isSystemApp() {
            return false;
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final Drawable loadIcon(Context context) {
            return context.getDrawable(R.drawable.sym_def_app_icon);
        }

        @Override // com.github.kr328.clash.app.component.AppInfo
        public final String loadLabel(Context context) {
            return context.getString(com.github.kr328.clash.R.string.i18n_components_packages_picker_app_uninstalled, this.packageName);
        }
    }

    public abstract String getPackageName();

    public abstract boolean isSystemApp();

    public abstract Drawable loadIcon(Context context);

    public abstract String loadLabel(Context context);
}
