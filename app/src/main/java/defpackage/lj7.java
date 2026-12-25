package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lj7 implements sk2 {
    public final int a;
    public final int b;
    public final km2 c;

    public lj7(int i, km2 km2Var, int i2) {
        this((i2 & 1) != 0 ? 300 : i, 0, (i2 & 4) != 0 ? nm2.a : km2Var);
    }

    @Override // defpackage.yl
    public final es7 a(oj7 oj7Var) {
        return new y30(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lj7) {
            lj7 lj7Var = (lj7) obj;
            if (lj7Var.a == this.a && lj7Var.b == this.b && oz3.d(lj7Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.sk2, defpackage.yl
    public final gs7 a(oj7 oj7Var) {
        return new y30(this.a, this.b, this.c);
    }

    public lj7(int i, int i2, km2 km2Var) {
        this.a = i;
        this.b = i2;
        this.c = km2Var;
    }
}
