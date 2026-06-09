package com.github.kr328.clash.compat;

import com.github.kr328.clash.app.core.CoreManager$Shizuku$State;

/* JADX INFO: loaded from: classes.dex */
public final class ShizukuState implements CoreManager$Shizuku$State {
    public final boolean isGranted;
    public final boolean isRoot;
    public final boolean isRunning;
    public final boolean isSupported;

    public ShizukuState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.isRunning = z;
        this.isSupported = z2;
        this.isRoot = z3;
        this.isGranted = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShizukuState)) {
            return false;
        }
        ShizukuState shizukuState = (ShizukuState) obj;
        return this.isRunning == shizukuState.isRunning && this.isSupported == shizukuState.isSupported && this.isRoot == shizukuState.isRoot && this.isGranted == shizukuState.isGranted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final int hashCode() {
        boolean z = this.isRunning;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = r1 * 31;
        boolean z2 = this.isSupported;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.isRoot;
        ?? r22 = z3;
        if (z3) {
            r22 = 1;
        }
        int i3 = (i2 + r22) * 31;
        boolean z4 = this.isGranted;
        return i3 + (z4 ? 1 : z4);
    }

    public final String toString() {
        return "ShizukuState(isRunning=" + this.isRunning + ", isSupported=" + this.isSupported + ", isRoot=" + this.isRoot + ", isGranted=" + this.isGranted + ")";
    }
}
