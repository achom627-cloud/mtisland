package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ri7 extends qu4 {
    public final bg7 b;
    public final nx4 c;
    public final ru3 d;
    public final boolean e;
    public final y76 f;
    public final x83 g;

    public ri7(bg7 bg7Var, nx4 nx4Var, v76 v76Var, boolean z, y76 y76Var, x83 x83Var) {
        this.b = bg7Var;
        this.c = nx4Var;
        this.d = v76Var;
        this.e = z;
        this.f = y76Var;
        this.g = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        si7 si7Var = new si7(this.c, this.d, false, this.e, null, this.f, this.g);
        si7Var.G0 = this.b;
        return si7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ri7.class != obj.getClass()) {
            return false;
        }
        ri7 ri7Var = (ri7) obj;
        return this.b == ri7Var.b && oz3.d(this.c, ri7Var.c) && oz3.d(this.d, ri7Var.d) && this.e == ri7Var.e && this.f.equals(ri7Var.f) && this.g == ri7Var.g;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        si7 si7Var = (si7) ku4Var;
        bg7 bg7Var = si7Var.G0;
        bg7 bg7Var2 = this.b;
        if (bg7Var != bg7Var2) {
            si7Var.G0 = bg7Var2;
            o1a.c(si7Var);
        }
        si7Var.n1(this.c, this.d, false, this.e, null, this.f, this.g);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        nx4 nx4Var = this.c;
        int iHashCode2 = (iHashCode + (nx4Var != null ? nx4Var.hashCode() : 0)) * 31;
        ru3 ru3Var = this.d;
        return this.g.hashCode() + hi0.x(this.f.a, kq5.g(kq5.g((iHashCode2 + (ru3Var != null ? ru3Var.hashCode() : 0)) * 31, 31, false), 31, this.e), 31);
    }
}
