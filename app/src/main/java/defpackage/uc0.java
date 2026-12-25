package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uc0 {
    public final rc7 a;

    public uc0(rc7 rc7Var) {
        this.a = rc7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc0)) {
            return false;
        }
        rc7 rc7Var = this.a;
        nm nmVar = rc7Var.a;
        rc7 rc7Var2 = ((uc0) obj).a;
        return oz3.d(nmVar, rc7Var2.a) && rc7Var.b.c(rc7Var2.b) && oz3.d(rc7Var.c, rc7Var2.c) && rc7Var.d == rc7Var2.d && rc7Var.e == rc7Var2.e && rc7Var.f == rc7Var2.f && oz3.d(rc7Var.g, rc7Var2.g) && rc7Var.h == rc7Var2.h && rc7Var.i == rc7Var2.i && in1.b(rc7Var.j, rc7Var2.j);
    }

    public final int hashCode() {
        rc7 rc7Var = this.a;
        int iHashCode = rc7Var.a.hashCode() * 31;
        hd7 hd7Var = rc7Var.b;
        px6 px6Var = hd7Var.a;
        long j = px6Var.b;
        ld7[] ld7VarArr = kd7.b;
        int iHashCode2 = Long.hashCode(j) * 31;
        n63 n63Var = px6Var.c;
        int i = (iHashCode2 + (n63Var != null ? n63Var.U : 0)) * 31;
        j63 j63Var = px6Var.d;
        int iHashCode3 = (i + (j63Var != null ? Integer.hashCode(j63Var.a) : 0)) * 31;
        k63 k63Var = px6Var.e;
        int iHashCode4 = (iHashCode3 + (k63Var != null ? Integer.hashCode(k63Var.a) : 0)) * 31;
        n53 n53Var = px6Var.f;
        int iHashCode5 = (iHashCode4 + (n53Var != null ? n53Var.hashCode() : 0)) * 31;
        String str = px6Var.g;
        int iC = uq1.c((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, px6Var.h);
        v10 v10Var = px6Var.i;
        int iHashCode6 = (iC + (v10Var != null ? Float.hashCode(v10Var.a) : 0)) * 31;
        dc7 dc7Var = px6Var.j;
        int iHashCode7 = (iHashCode6 + (dc7Var != null ? dc7Var.hashCode() : 0)) * 31;
        kf4 kf4Var = px6Var.k;
        int iHashCode8 = (iHashCode7 + (kf4Var != null ? kf4Var.U.hashCode() : 0)) * 31;
        long j2 = px6Var.l;
        int i2 = ef1.k;
        int iC2 = uq1.c(iHashCode8, 31, j2);
        jm5 jm5Var = px6Var.o;
        int iHashCode9 = (hd7Var.b.hashCode() + ((iC2 + (jm5Var != null ? jm5Var.hashCode() : 0)) * 31)) * 31;
        om5 om5Var = hd7Var.c;
        return Long.hashCode(rc7Var.j) + ((rc7Var.i.hashCode() + ((rc7Var.h.hashCode() + ((rc7Var.g.hashCode() + hi0.x(rc7Var.f, kq5.g((uq1.d(rc7Var.c, (iHashCode9 + (om5Var != null ? om5Var.hashCode() : 0) + iHashCode) * 31, 31) + rc7Var.d) * 31, 31, rc7Var.e), 31)) * 31)) * 31)) * 31);
    }
}
