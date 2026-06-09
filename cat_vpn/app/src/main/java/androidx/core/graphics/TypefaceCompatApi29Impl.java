package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.core.view.WindowInsetsCompat$Impl29$$ExternalSyntheticApiModelOutline0;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.ConnectionPool;

/* JADX INFO: loaded from: classes.dex */
public final class TypefaceCompatApi29Impl extends ConnectionPool {
    public TypefaceCompatApi29Impl() {
        super(10, (Object) null);
    }

    public static Font findBaseFont(FontFamily fontFamily, int i) {
        Insets$$ExternalSyntheticApiModelOutline0.m();
        FontStyle fontStyleM = WindowInsetsCompat$Impl29$$ExternalSyntheticApiModelOutline0.m((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int matchScore = getMatchScore(fontStyleM, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int matchScore2 = getMatchScore(fontStyleM, font2.getStyle());
            if (matchScore2 < matchScore) {
                font = font2;
                matchScore = matchScore2;
            }
        }
        return font;
    }

    public static int getMatchScore(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // okhttp3.ConnectionPool
    public final Typeface createFromFontInfo(Context context, FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr, int i) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builderM = null;
            for (FontsContractCompat$FontInfo fontsContractCompat$FontInfo : fontsContractCompat$FontInfoArr) {
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(fontsContractCompat$FontInfo.mUri, "r", null);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Insets$$ExternalSyntheticApiModelOutline0.m$2();
                        Font fontBuild = Insets$$ExternalSyntheticApiModelOutline0.m(parcelFileDescriptorOpenFileDescriptor).setWeight(fontsContractCompat$FontInfo.mWeight).setSlant(fontsContractCompat$FontInfo.mItalic ? 1 : 0).setTtcIndex(fontsContractCompat$FontInfo.mTtcIndex).build();
                        if (builderM == null) {
                            Insets$$ExternalSyntheticApiModelOutline0.m$3();
                            builderM = Insets$$ExternalSyntheticApiModelOutline0.m(fontBuild);
                        } else {
                            builderM.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            if (builderM == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builderM.build();
            Insets$$ExternalSyntheticApiModelOutline0.m$1();
            return Insets$$ExternalSyntheticApiModelOutline0.m(fontFamilyBuild).setStyle(findBaseFont(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // okhttp3.ConnectionPool
    public final Typeface createFromInputStream(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // okhttp3.ConnectionPool
    public final FontsContractCompat$FontInfo findBestInfo(int i, FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
