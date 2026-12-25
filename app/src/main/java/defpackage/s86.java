package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s86 implements mo6 {
    public final qq1 a;
    public final qq1 b;
    public final qq1 c;
    public final qq1 d;

    public s86(qq1 qq1Var, qq1 qq1Var2, qq1 qq1Var3, qq1 qq1Var4) {
        this.a = qq1Var;
        this.b = qq1Var2;
        this.c = qq1Var3;
        this.d = qq1Var4;
    }

    public static s86 b(s86 s86Var, qq1 qq1Var, qq1 qq1Var2, qq1 qq1Var3, qq1 qq1Var4, int i) {
        if ((i & 1) != 0) {
            qq1Var = s86Var.a;
        }
        if ((i & 2) != 0) {
            qq1Var2 = s86Var.b;
        }
        if ((i & 4) != 0) {
            qq1Var3 = s86Var.c;
        }
        if ((i & 8) != 0) {
            qq1Var4 = s86Var.d;
        }
        s86Var.getClass();
        return new s86(qq1Var, qq1Var2, qq1Var3, qq1Var4);
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        float fA = this.a.a(j, dc2Var);
        float fA2 = this.b.a(j, dc2Var);
        float fA3 = this.c.a(j, dc2Var);
        float fA4 = this.d.a(j, dc2Var);
        float fD = ht6.d(j);
        float f = fA + fA4;
        if (f > fD) {
            float f2 = fD / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fD) {
            float f4 = fD / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            StringBuilder sbP = hi0.p("Corner size in Px can't be negative(topStart = ", fA, ", topEnd = ", fA2, ", bottomEnd = ");
            sbP.append(fA3);
            sbP.append(", bottomStart = ");
            sbP.append(fA4);
            sbP.append(")!");
            yv3.a(sbP.toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new de5(nv9.c(0L, j));
        }
        x16 x16VarC = nv9.c(0L, j);
        d64 d64Var2 = d64.U;
        float f5 = d64Var == d64Var2 ? fA : fA2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (((long) Float.floatToRawIntBits(f5)) << 32);
        if (d64Var == d64Var2) {
            fA = fA2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) & 4294967295L) | (((long) Float.floatToRawIntBits(fA)) << 32);
        float f6 = d64Var == d64Var2 ? fA3 : fA4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (d64Var != d64Var2) {
            fA4 = fA3;
        }
        return new ee5(py9.b(x16VarC, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fA4)) << 32) | (((long) Float.floatToRawIntBits(fA4)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s86)) {
            return false;
        }
        s86 s86Var = (s86) obj;
        return oz3.d(this.a, s86Var.a) && oz3.d(this.b, s86Var.b) && oz3.d(this.c, s86Var.c) && oz3.d(this.d, s86Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ")";
    }
}
