package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a01 {
    public final iu0 a;
    public final long b;
    public final er3 c;
    public final gr3 d;
    public final pq3 e;
    public final int f;
    public final int g;
    public final Integer h;
    public final Integer i;
    public final float j;
    public final boolean k;
    public final ch2 l;
    public final hs1 m;

    public a01(iu0 iu0Var, long j, er3 er3Var, gr3 gr3Var, pq3 pq3Var, int i, int i2, Integer num, float f, int i3) {
        this(iu0Var, j, er3Var, gr3Var, pq3Var, (i3 & 32) != 0 ? R.drawable.ic_android_medium : i, (i3 & 64) != 0 ? 344 : i2, null, (i3 & 256) != 0 ? null : num, (i3 & 512) != 0 ? 1.0f : f, false, new ch2(20.0f), j69.a);
    }

    public static a01 a(a01 a01Var, int i, int i2) {
        iu0 iu0Var = (i2 & 1) != 0 ? a01Var.a : iu0.U;
        long j = a01Var.b;
        er3 er3Var = a01Var.c;
        gr3 gr3Var = a01Var.d;
        pq3 pq3Var = a01Var.e;
        int i3 = a01Var.f;
        int i4 = (i2 & 64) != 0 ? a01Var.g : i;
        Integer num = a01Var.h;
        Integer num2 = a01Var.i;
        float f = a01Var.j;
        boolean z = a01Var.k;
        ch2 ch2Var = a01Var.l;
        hs1 hs1Var = a01Var.m;
        iu0Var.getClass();
        er3Var.getClass();
        gr3Var.getClass();
        pq3Var.getClass();
        hs1Var.getClass();
        return new a01(iu0Var, j, er3Var, gr3Var, pq3Var, i3, i4, num, num2, f, z, ch2Var, hs1Var);
    }

    public final long b(ef1 ef1Var) {
        gr3 gr3Var = this.d;
        gr3 gr3Var2 = gr3.V;
        long j = this.b;
        if (gr3Var != gr3Var2) {
            return ef1Var != null ? ef1Var.a : j;
        }
        if (ef1Var != null) {
            j = ef1Var.a;
        }
        float f = gn1.a;
        return ef1.b(0.44f, j);
    }

    public final long c(ef1 ef1Var) {
        er3 er3Var = this.c;
        er3 er3Var2 = er3.U;
        long j = this.b;
        if (er3Var == er3Var2 || this.d == gr3.V) {
            return ef1Var != null ? ef1Var.a : j;
        }
        if (ef1Var != null) {
            j = ef1Var.a;
        }
        float f = gn1.a;
        return oj9.f(j);
    }

    public final bu1 d(ra3 ra3Var) {
        er3 er3Var = er3.U;
        er3 er3Var2 = this.c;
        if (er3Var2 == er3Var) {
            ra3Var.a0(-226832865);
            ra3Var.p(false);
            return null;
        }
        ra3Var.a0(-838601967);
        bu1 bu1VarB = wd5.b(er3Var2, ra3Var, 0);
        ra3Var.p(false);
        return bu1VarB;
    }

    public final boolean e() {
        if (!this.k) {
            iu0 iu0Var = this.a;
            iu0Var.getClass();
            int iOrdinal = iu0Var.ordinal();
            if (iOrdinal != 1 && iOrdinal != 6) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a01)) {
            return false;
        }
        a01 a01Var = (a01) obj;
        return this.a == a01Var.a && ef1.d(this.b, a01Var.b) && this.c == a01Var.c && this.d == a01Var.d && this.e == a01Var.e && this.f == a01Var.f && this.g == a01Var.g && oz3.d(this.h, a01Var.h) && oz3.d(this.i, a01Var.i) && Float.compare(this.j, a01Var.j) == 0 && this.k == a01Var.k && oz3.d(this.l, a01Var.l) && this.m == a01Var.m;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = ef1.k;
        int iX = hi0.x(this.g, hi0.x(this.f, hi0.b(this.e, (this.d.hashCode() + ((this.c.hashCode() + uq1.c(iHashCode, 31, this.b)) * 31)) * 31, 31), 31), 31);
        Integer num = this.h;
        int iHashCode2 = (iX + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.i;
        int iG = kq5.g(kq5.d(this.j, (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31), 31, this.k);
        ch2 ch2Var = this.l;
        return this.m.hashCode() + ((iG + (ch2Var != null ? Float.hashCode(ch2Var.U) : 0)) * 31);
    }

    public final String toString() {
        return "CapsuleSubContent(type=" + this.a + ", color=" + ef1.j(this.b) + ", shape=" + this.c + ", style=" + this.d + ", effect=" + this.e + ", iconResourceId=" + this.f + ", lottieResourceId=" + this.g + ", number=" + this.h + ", textResource=" + this.i + ", animSpeed=" + this.j + ", crossed=" + this.k + ", crossLength=" + this.l + ", crossCutout=" + this.m + ")";
    }

    public a01(iu0 iu0Var, long j, er3 er3Var, gr3 gr3Var, pq3 pq3Var, int i, int i2, Integer num, Integer num2, float f, boolean z, ch2 ch2Var, hs1 hs1Var) {
        iu0Var.getClass();
        gr3Var.getClass();
        pq3Var.getClass();
        hs1Var.getClass();
        this.a = iu0Var;
        this.b = j;
        this.c = er3Var;
        this.d = gr3Var;
        this.e = pq3Var;
        this.f = i;
        this.g = i2;
        this.h = num;
        this.i = num2;
        this.j = f;
        this.k = z;
        this.l = ch2Var;
        this.m = hs1Var;
    }
}
