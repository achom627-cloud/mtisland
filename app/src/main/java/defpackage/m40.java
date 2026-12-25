package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m40 extends zg5 {
    public final ye Z;
    public final long a0;
    public int b0;
    public final long c0;
    public float d0;
    public o40 e0;

    public m40(ye yeVar, long j) {
        int i;
        this.Z = yeVar;
        this.a0 = j;
        this.b0 = 1;
        int i2 = (int) (j >> 32);
        if (i2 < 0 || (i = (int) (4294967295L & j)) < 0 || i2 > yeVar.a.getWidth() || i > yeVar.a.getHeight()) {
            ev2.o("Failed requirement.");
            throw null;
        }
        this.c0 = j;
        this.d0 = 1.0f;
    }

    @Override // defpackage.zg5
    public final boolean d(float f) {
        this.d0 = f;
        return true;
    }

    @Override // defpackage.zg5
    public final boolean e(o40 o40Var) {
        this.e0 = o40Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m40)) {
            return false;
        }
        m40 m40Var = (m40) obj;
        return oz3.d(this.Z, m40Var.Z) && lx3.b(0L, 0L) && tx3.a(this.a0, m40Var.a0) && this.b0 == m40Var.b0;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b0) + uq1.c(uq1.c(this.Z.hashCode() * 31, 31, 0L), 31, this.a0);
    }

    @Override // defpackage.zg5
    public final long i() {
        return m6a.f(this.c0);
    }

    @Override // defpackage.zg5
    public final void j(lj2 lj2Var) {
        int iRound = Math.round(Float.intBitsToFloat((int) (lj2Var.d() >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)));
        float f = this.d0;
        o40 o40Var = this.e0;
        int i = this.b0;
        lj2.Y(lj2Var, this.Z, this.a0, (((long) iRound) << 32) | (((long) iRound2) & 4294967295L), f, o40Var, i, 328);
    }

    public final String toString() {
        String str;
        String strE = lx3.e(0L);
        String strB = tx3.b(this.a0);
        int i = this.b0;
        if (i == 0) {
            str = "None";
        } else if (i == 1) {
            str = "Low";
        } else if (i == 2) {
            str = "Medium";
        } else {
            str = i == 3 ? "High" : "Unknown";
        }
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.Z);
        sb.append(", srcOffset=");
        sb.append(strE);
        sb.append(", srcSize=");
        return hi0.m(sb, strB, ", filterQuality=", str, ")");
    }

    public m40(ye yeVar) {
        this(yeVar, (((long) yeVar.a.getHeight()) & 4294967295L) | (((long) yeVar.a.getWidth()) << 32));
    }
}
