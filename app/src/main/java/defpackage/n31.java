package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n31 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final int h;
    public final Integer i;

    public n31(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, int i2, Integer num) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = i;
        this.h = i2;
        this.i = num;
    }

    public static n31 a(n31 n31Var, boolean z, boolean z2, boolean z3, int i, int i2, Integer num, int i3) {
        boolean z4 = (i3 & 1) != 0 ? n31Var.a : true;
        if ((i3 & 2) != 0) {
            z = n31Var.b;
        }
        boolean z5 = z;
        n31Var.getClass();
        n31Var.getClass();
        n31Var.getClass();
        if ((i3 & 32) != 0) {
            z2 = n31Var.c;
        }
        boolean z6 = z2;
        boolean z7 = (i3 & 64) != 0 ? n31Var.d : z3;
        boolean z8 = (i3 & 128) != 0 ? n31Var.e : false;
        n31Var.getClass();
        n31Var.getClass();
        n31Var.getClass();
        boolean z9 = (i3 & 2048) != 0 ? n31Var.f : true;
        int i4 = (i3 & 4096) != 0 ? n31Var.g : i;
        int i5 = (i3 & 8192) != 0 ? n31Var.h : i2;
        Integer num2 = (i3 & 16384) != 0 ? n31Var.i : num;
        n31Var.getClass();
        return new n31(z4, z5, z6, z7, z8, z9, i4, i5, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n31)) {
            return false;
        }
        n31 n31Var = (n31) obj;
        return this.a == n31Var.a && this.b == n31Var.b && this.c == n31Var.c && this.d == n31Var.d && this.e == n31Var.e && this.f == n31Var.f && this.g == n31Var.g && this.h == n31Var.h && oz3.d(this.i, n31Var.i);
    }

    public final int hashCode() {
        int iX = hi0.x(this.h, hi0.x(this.g, kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(Boolean.hashCode(this.a) * 31, 31, this.b), 31, false), 31, false), 31, false), 31, this.c), 31, this.d), 31, this.e), 31, false), 31, false), 31, false), 31, this.f), 31), 31);
        Integer num = this.i;
        return iX + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "CardScreenUiState(isPreviewChangeEnabled=" + this.a + ", isNightPreview=" + this.b + ", isGesturePopupVisible=false, isUnifyIconsDialogVisible=false, isDeleteShortcutDialogVisible=false, isAddShortcutDialogVisible=" + this.c + ", isShortcutsControlDialogVisible=" + this.d + ", isColorsControlDialogVisible=" + this.e + ", isCreatePaletteSheetVisible=false, isDisableDurationDialogVisible=false, isDynamicFlashlight=false, cardWasLoaded=" + this.f + ", selectedElementId=" + this.g + ", minimizedTab=" + this.h + ", minimizedCapsulePage=" + this.i + ")";
    }
}
