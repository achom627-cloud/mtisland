package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nq5 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    public nq5(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nq5)) {
            return false;
        }
        nq5 nq5Var = (nq5) obj;
        return hg9.c(this.a, nq5Var.a) && this.b == nq5Var.b && p95.c(this.c, nq5Var.c) && p95.c(this.d, nq5Var.d) && this.e == nq5Var.e && Float.compare(this.f, nq5Var.f) == 0 && this.g == nq5Var.g && this.h == nq5Var.h && this.i.equals(nq5Var.i) && p95.c(this.j, nq5Var.j) && Float.compare(this.k, nq5Var.k) == 0 && p95.c(this.l, nq5Var.l) && p95.c(this.m, nq5Var.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + uq1.c(kq5.d(this.k, uq1.c((this.i.hashCode() + kq5.g(hi0.x(this.g, kq5.d(this.f, kq5.g(uq1.c(uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31), 31, this.h)) * 31, 31, this.j), 31), 31, this.l);
    }

    public final String toString() {
        String strF = hg9.f(this.a);
        String strJ = p95.j(this.c);
        String strJ2 = p95.j(this.d);
        String strA = tq5.a(this.g);
        String strJ3 = p95.j(this.j);
        String strJ4 = p95.j(this.l);
        String strJ5 = p95.j(this.m);
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append(strF);
        sb.append(", uptime=");
        sb.append(this.b);
        hi0.w(sb, ", positionOnScreen=", strJ, ", position=", strJ2);
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        sb.append(strA);
        sb.append(", activeHover=");
        sb.append(this.h);
        sb.append(", historical=");
        sb.append(this.i);
        sb.append(", scrollDelta=");
        sb.append(strJ3);
        sb.append(", scaleGestureFactor=");
        sb.append(this.k);
        sb.append(", panGestureOffset=");
        sb.append(strJ4);
        return kq5.r(sb, ", originalEventPosition=", strJ5, ")");
    }
}
