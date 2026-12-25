package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j44 {
    public static final j44 d = new j44(0, 0, 127);
    public final int a;
    public final int b;
    public final int c;

    public j44(int i, int i2, int i3) {
        i = (i3 & 1) != 0 ? -1 : i;
        int i4 = (i3 & 4) != 0 ? 0 : 3;
        i2 = (i3 & 8) != 0 ? -1 : i2;
        this.a = i;
        this.b = i4;
        this.c = i2;
    }

    public final qt3 a(boolean z) {
        pt3 pt3Var;
        int i = this.a;
        i44 i44Var = new i44(i);
        if (i == -1) {
            i44Var = null;
        }
        int i2 = i44Var != null ? i44Var.a : 0;
        int i3 = this.b;
        k44 k44Var = new k44(i3);
        if (i3 == 0) {
            k44Var = null;
            pt3Var = null;
        } else {
            pt3Var = null;
        }
        int i4 = k44Var != null ? k44Var.a : 1;
        int i5 = this.c;
        pt3 pt3Var2 = new pt3(i5);
        if (i5 != -1) {
            pt3Var = pt3Var2;
        }
        return new qt3(z, i2, true, i4, pt3Var != null ? pt3Var.a : 1, kf4.W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j44)) {
            return false;
        }
        j44 j44Var = (j44) obj;
        return this.a == j44Var.a && this.b == j44Var.b && this.c == j44Var.c;
    }

    public final int hashCode() {
        return hi0.x(this.c, hi0.x(this.b, Integer.hashCode(this.a) * 961, 31), 29791);
    }

    public final String toString() {
        String strA = i44.a(this.a);
        String strA2 = k44.a(this.b);
        return kq5.q(uq1.o("KeyboardOptions(capitalization=", strA, ", autoCorrectEnabled=null, keyboardType=", strA2, ", imeAction="), pt3.a(this.c), ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)");
    }
}
