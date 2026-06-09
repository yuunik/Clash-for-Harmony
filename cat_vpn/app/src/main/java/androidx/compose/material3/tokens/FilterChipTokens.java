package androidx.compose.material3.tokens;

/* JADX INFO: loaded from: classes.dex */
public abstract class FilterChipTokens {
    public static final int ContainerShape = 11;
    public static final int DisabledIconColor;
    public static final int DisabledLabelTextColor = 14;
    public static final float FlatContainerElevation;
    public static final int FlatDisabledSelectedContainerColor;
    public static final int FlatDisabledUnselectedOutlineColor;
    public static final int FlatSelectedContainerColor;
    public static final float FlatSelectedFocusContainerElevation;
    public static final float FlatSelectedHoverContainerElevation;
    public static final float FlatSelectedOutlineWidth;
    public static final float FlatSelectedPressedContainerElevation;
    public static final int FlatUnselectedOutlineColor;
    public static final float FlatUnselectedOutlineWidth;
    public static final int LabelTextFont;
    public static final int SelectedIconColor;
    public static final int SelectedLabelTextColor;
    public static final int UnselectedIconColor;
    public static final int UnselectedLabelTextColor;
    public static final float ContainerHeight = (float) 32.0d;
    public static final float DraggedContainerElevation = ElevationTokens.Level4;

    static {
        float f = ElevationTokens.Level0;
        FlatContainerElevation = f;
        FlatDisabledSelectedContainerColor = 14;
        FlatDisabledUnselectedOutlineColor = 14;
        FlatSelectedContainerColor = 24;
        FlatSelectedFocusContainerElevation = f;
        FlatSelectedHoverContainerElevation = ElevationTokens.Level1;
        FlatSelectedOutlineWidth = (float) 0.0d;
        FlatSelectedPressedContainerElevation = f;
        FlatUnselectedOutlineColor = 18;
        FlatUnselectedOutlineWidth = (float) 1.0d;
        LabelTextFont = 10;
        SelectedLabelTextColor = 13;
        UnselectedLabelTextColor = 15;
        DisabledIconColor = 14;
        SelectedIconColor = 13;
        UnselectedIconColor = 15;
    }
}
