package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rd3 {
    public final bd3 a;
    public final bd3 b;
    public final bd3 c;
    public final bd3 d;
    public final bd3 e;

    public rd3(bd3 bd3Var, bd3 bd3Var2, bd3 bd3Var3, bd3 bd3Var4, bd3 bd3Var5) {
        this.a = bd3Var;
        this.b = bd3Var2;
        this.c = bd3Var3;
        this.d = bd3Var4;
        this.e = bd3Var5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rd3)) {
            return false;
        }
        rd3 rd3Var = (rd3) obj;
        return oz3.d(this.a, rd3Var.a) && oz3.d(this.b, rd3Var.b) && oz3.d(this.c, rd3Var.c) && oz3.d(this.d, rd3Var.d) && oz3.d(this.e, rd3Var.e);
    }

    public final int hashCode() {
        bd3 bd3Var = this.a;
        int iHashCode = (bd3Var == null ? 0 : bd3Var.hashCode()) * 31;
        bd3 bd3Var2 = this.b;
        int iHashCode2 = (iHashCode + (bd3Var2 == null ? 0 : bd3Var2.hashCode())) * 31;
        bd3 bd3Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (bd3Var3 == null ? 0 : bd3Var3.hashCode())) * 31;
        bd3 bd3Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (bd3Var4 == null ? 0 : bd3Var4.hashCode())) * 31;
        bd3 bd3Var5 = this.e;
        return iHashCode4 + (bd3Var5 != null ? bd3Var5.hashCode() : 0);
    }

    public final String toString() {
        return "GesturesWidgets(tap=" + this.a + ", doubleTap=" + this.b + ", longPress=" + this.c + ", swipeLeft=" + this.d + ", swipeRight=" + this.e + ")";
    }
}
