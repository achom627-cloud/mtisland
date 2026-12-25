package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iv3 implements yl {
    public final sk2 a;
    public final c46 b;
    public final long c;

    public iv3(sk2 sk2Var, c46 c46Var, long j) {
        this.a = sk2Var;
        this.b = c46Var;
        this.c = j;
        if (sk2Var instanceof lj7) {
            lj7 lj7Var = (lj7) sk2Var;
            if (lj7Var.a != 0 || lj7Var.b != 0) {
                return;
            }
        } else if (sk2Var instanceof cw6) {
            if (((cw6) sk2Var).a != 0) {
                return;
            }
        } else if (!(sk2Var instanceof r44) || ((r44) sk2Var).a.a != 0) {
            return;
        }
        ev2.o("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // defpackage.yl
    public final es7 a(oj7 oj7Var) {
        return new h16(this.a.a(oj7Var), this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iv3) {
            iv3 iv3Var = (iv3) obj;
            if (iv3Var.a.equals(this.a) && iv3Var.b == this.b && iv3Var.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
