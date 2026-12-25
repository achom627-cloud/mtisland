package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rt0 {
    public final pq3 A;
    public final long B;
    public final long C;
    public final xr0 D;
    public final ur0 E;
    public final long F;
    public final long G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final boolean K;
    public final boolean a;
    public final c85 b;
    public final boolean c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final er3 g;
    public final long h;
    public final p11 i;
    public final boolean j;
    public final int k;
    public final h21 l;
    public final boolean m;
    public final long n;
    public final long o;
    public final boolean p;
    public final boolean q;
    public final long r;
    public final long s;
    public final boolean t;
    public final boolean u;
    public final er3 v;
    public final er3 w;
    public final gr3 x;
    public final gr3 y;
    public final pq3 z;

    public rt0(boolean z, c85 c85Var, boolean z2, long j, boolean z3, boolean z4, er3 er3Var, long j2, p11 p11Var, boolean z5, int i, h21 h21Var, boolean z6, long j3, long j4, boolean z7, boolean z8, long j5, long j6, boolean z9, boolean z10, er3 er3Var2, er3 er3Var3, gr3 gr3Var, gr3 gr3Var2, pq3 pq3Var, pq3 pq3Var2, long j7, long j8, xr0 xr0Var, ur0 ur0Var, long j9, long j10, boolean z11, boolean z12, boolean z13, boolean z14) {
        c85Var.getClass();
        er3Var.getClass();
        p11Var.getClass();
        h21Var.getClass();
        er3Var2.getClass();
        er3Var3.getClass();
        gr3Var.getClass();
        gr3Var2.getClass();
        pq3Var.getClass();
        pq3Var2.getClass();
        xr0Var.getClass();
        ur0Var.getClass();
        this.a = z;
        this.b = c85Var;
        this.c = z2;
        this.d = j;
        this.e = z3;
        this.f = z4;
        this.g = er3Var;
        this.h = j2;
        this.i = p11Var;
        this.j = z5;
        this.k = i;
        this.l = h21Var;
        this.m = z6;
        this.n = j3;
        this.o = j4;
        this.p = z7;
        this.q = z8;
        this.r = j5;
        this.s = j6;
        this.t = z9;
        this.u = z10;
        this.v = er3Var2;
        this.w = er3Var3;
        this.x = gr3Var;
        this.y = gr3Var2;
        this.z = pq3Var;
        this.A = pq3Var2;
        this.B = j7;
        this.C = j8;
        this.D = xr0Var;
        this.E = ur0Var;
        this.F = j9;
        this.G = j10;
        this.H = z11;
        this.I = z12;
        this.J = z13;
        this.K = z14;
    }

    public final long a(boolean z, boolean z2, pg1 pg1Var) {
        pg1Var.getClass();
        return this.m ? hw4.b(pg1Var.c(Boolean.valueOf(c(z, z2)), Long.valueOf(b(z, z2))).b) : pg1Var.d(Long.valueOf(this.h)).c(z2);
    }

    public final long b(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.o : this.n;
        }
        return z2 ? this.s : this.r;
    }

    public final boolean c(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.q : this.p;
        }
        return z2 ? this.u : this.t;
    }

    public final long d(boolean z, pg1 pg1Var) {
        pg1Var.getClass();
        return hw4.b(pg1Var.c(Boolean.valueOf(z ? this.I : this.H), Long.valueOf(z ? this.G : this.F)).b);
    }

    public final long e(boolean z, boolean z2, pg1 pg1Var, Integer num) {
        pg1Var.getClass();
        if (this.m) {
            if ((z ? this.J : this.K) && num != null) {
                return hw4.b(num.intValue());
            }
        }
        return a(z, z2, pg1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt0)) {
            return false;
        }
        rt0 rt0Var = (rt0) obj;
        return this.a == rt0Var.a && this.b == rt0Var.b && this.c == rt0Var.c && this.d == rt0Var.d && this.e == rt0Var.e && this.f == rt0Var.f && this.g == rt0Var.g && this.h == rt0Var.h && this.i == rt0Var.i && this.j == rt0Var.j && this.k == rt0Var.k && this.l == rt0Var.l && this.m == rt0Var.m && this.n == rt0Var.n && this.o == rt0Var.o && this.p == rt0Var.p && this.q == rt0Var.q && this.r == rt0Var.r && this.s == rt0Var.s && this.t == rt0Var.t && this.u == rt0Var.u && this.v == rt0Var.v && this.w == rt0Var.w && this.x == rt0Var.x && this.y == rt0Var.y && this.z == rt0Var.z && this.A == rt0Var.A && this.B == rt0Var.B && this.C == rt0Var.C && this.D == rt0Var.D && this.E == rt0Var.E && this.F == rt0Var.F && this.G == rt0Var.G && this.H == rt0Var.H && this.I == rt0Var.I && this.J == rt0Var.J && this.K == rt0Var.K;
    }

    public final dm1 f(boolean z) {
        long j;
        Object obj = null;
        boolean z2 = this.m;
        if (z) {
            j = z2 ? this.B : -1L;
            List listL = qz8.l(new dm1(0L, R.drawable.ic_android_mini_24, iu0.m0, 0, 0, null, null, 4088), new dm1(1L, R.drawable.ic_capsule_text_app, iu0.H0, 0, 0, null, null, 4088));
            long jL = q39.l(j, listL);
            for (Object obj2 : listL) {
                if (((dm1) obj2).a == jL) {
                    obj = obj2;
                    break;
                }
            }
            dm1 dm1Var = (dm1) obj;
            return dm1Var == null ? (dm1) df1.F(listL) : dm1Var;
        }
        j = z2 ? this.C : -1L;
        List listH = u59.h();
        long jL2 = q39.l(j, listH);
        for (Object obj3 : listH) {
            if (((dm1) obj3).a == jL2) {
                obj = obj3;
                break;
            }
        }
        dm1 dm1Var2 = (dm1) obj;
        return dm1Var2 == null ? (dm1) df1.F(listH) : dm1Var2;
    }

    public final gr3 g(boolean z) {
        if (this.m) {
            return z ? this.x : this.y;
        }
        return gr3.V;
    }

    public final er3 h(boolean z) {
        if (this.m) {
            return z ? this.v : this.w;
        }
        return er3.Z;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.K) + kq5.g(kq5.g(kq5.g(uq1.c(uq1.c((this.E.hashCode() + ((this.D.hashCode() + uq1.c(uq1.c(hi0.b(this.A, hi0.b(this.z, (this.y.hashCode() + ((this.x.hashCode() + ((this.w.hashCode() + ((this.v.hashCode() + kq5.g(kq5.g(uq1.c(uq1.c(kq5.g(kq5.g(uq1.c(uq1.c(kq5.g((this.l.hashCode() + hi0.x(this.k, kq5.g((this.i.hashCode() + uq1.c((this.g.hashCode() + kq5.g(kq5.g(uq1.c(kq5.g((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f)) * 31, 31, this.h)) * 31, 31, this.j), 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u)) * 31)) * 31)) * 31)) * 31, 31), 31), 31, this.B), 31, this.C)) * 31)) * 31, 31, this.F), 31, this.G), 31, this.H), 31, this.I), 31, this.J);
    }

    public final rt0 i() {
        if (this.m) {
            boolean zH = taa.h(f(true).c);
            boolean zH2 = taa.h(f(false).c);
            if (zH || zH2) {
                long j = zH ? 0L : this.B;
                long j2 = zH2 ? 0L : this.C;
                c85 c85Var = this.b;
                c85Var.getClass();
                er3 er3Var = this.g;
                er3Var.getClass();
                p11 p11Var = this.i;
                p11Var.getClass();
                h21 h21Var = this.l;
                h21Var.getClass();
                er3 er3Var2 = this.v;
                er3Var2.getClass();
                er3 er3Var3 = this.w;
                er3Var3.getClass();
                gr3 gr3Var = this.x;
                gr3Var.getClass();
                gr3 gr3Var2 = this.y;
                gr3Var2.getClass();
                pq3 pq3Var = this.z;
                pq3Var.getClass();
                pq3 pq3Var2 = this.A;
                pq3Var2.getClass();
                xr0 xr0Var = this.D;
                xr0Var.getClass();
                ur0 ur0Var = this.E;
                ur0Var.getClass();
                return new rt0(this.a, c85Var, this.c, this.d, this.e, this.f, er3Var, this.h, p11Var, this.j, this.k, h21Var, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, er3Var2, er3Var3, gr3Var, gr3Var2, pq3Var, pq3Var2, j, j2, xr0Var, ur0Var, this.F, this.G, this.H, this.I, this.J, this.K);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CapsuleNotificationSettings(isEnabled=");
        sb.append(this.a);
        sb.append(", notificationMode=");
        sb.append(this.b);
        sb.append(", isRemoveAfterViewEnabled=");
        sb.append(this.c);
        sb.append(", collapsingDelay=");
        sb.append(this.d);
        sb.append(", showOnLockscreen=");
        sb.append(this.e);
        sb.append(", isGlowEnabled=");
        sb.append(this.f);
        sb.append(", cardLeftShape=");
        sb.append(this.g);
        sb.append(", cardColorCombinationId=");
        sb.append(this.h);
        sb.append(", cardButtonStyle=");
        sb.append(this.i);
        sb.append(", showAppIcon=");
        sb.append(this.j);
        sb.append(", textSize=");
        sb.append(this.k);
        sb.append(", cardDesign=");
        sb.append(this.l);
        sb.append(", minimizedUseOwnSettings=");
        sb.append(this.m);
        kq5.A(sb, ", minimizedLeftColorIdDay=", this.n, ", minimizedLeftColorIdNight=");
        sb.append(this.o);
        sb.append(", minimizedLeftColorIsDefaultDay=");
        sb.append(this.p);
        sb.append(", minimizedLeftColorIsDefaultNight=");
        sb.append(this.q);
        sb.append(", minimizedRightColorIdDay=");
        sb.append(this.r);
        kq5.A(sb, ", minimizedRightColorIdNight=", this.s, ", minimizedRightColorIsDefaultDay=");
        sb.append(this.t);
        sb.append(", minimizedRightColorIsDefaultNight=");
        sb.append(this.u);
        sb.append(", minimizedLeftShape=");
        sb.append(this.v);
        sb.append(", minimizedRightShape=");
        sb.append(this.w);
        sb.append(", minimizedLeftIconStyle=");
        sb.append(this.x);
        sb.append(", minimizedRightIconStyle=");
        sb.append(this.y);
        sb.append(", minimizedLeftEffect=");
        sb.append(this.z);
        sb.append(", minimizedRightEffect=");
        sb.append(this.A);
        sb.append(", minimizedLeftContentId=");
        sb.append(this.B);
        kq5.A(sb, ", minimizedRightContentId=", this.C, ", minimizedCapsuleEffect=");
        sb.append(this.D);
        sb.append(", minimizedCapsuleEffectColorSource=");
        sb.append(this.E);
        sb.append(", minimizedCapsuleEffectColorIdDay=");
        sb.append(this.F);
        kq5.A(sb, ", minimizedCapsuleEffectColorIdNight=", this.G, ", minimizedCapsuleEffectColorIsDefaultDay=");
        sb.append(this.H);
        sb.append(", minimizedCapsuleEffectColorIsDefaultNight=");
        sb.append(this.I);
        sb.append(", minimizedLeftUseAppColor=");
        sb.append(this.J);
        sb.append(", minimizedRightUseAppColor=");
        sb.append(this.K);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ rt0() {
        c85 c85Var = c85.U;
        er3 er3Var = er3.W;
        p11 p11Var = p11.U;
        h21 h21Var = h21.V;
        er3 er3Var2 = er3.Z;
        gr3 gr3Var = gr3.V;
        pq3 pq3Var = pq3.U;
        this(false, c85Var, false, 3000L, true, false, er3Var, 0L, p11Var, true, 0, h21Var, false, 1L, 1L, true, true, 1L, 1L, true, true, er3Var2, er3Var2, gr3Var, gr3Var, pq3Var, pq3Var, -1L, -1L, xr0.U, ur0.U, 1L, 1L, true, true, true, true);
    }
}
