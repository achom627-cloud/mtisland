package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lq5 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;
    public final float k;
    public final long l;
    public final ArrayList m;
    public final long n;
    public boolean o;
    public boolean p;
    public lq5 q;

    public lq5(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.k = f2;
        this.l = j7;
        this.n = 0L;
        this.o = z3;
        this.p = z3;
    }

    public final void a() {
        lq5 lq5Var = this.q;
        if (lq5Var == null) {
            this.o = true;
            this.p = true;
        } else if (lq5Var != null) {
            lq5Var.a();
        }
    }

    public final List b() {
        ArrayList arrayList = this.m;
        return arrayList == null ? kr2.U : arrayList;
    }

    public final boolean c() {
        lq5 lq5Var = this.q;
        if (lq5Var != null) {
            return lq5Var.c();
        }
        return this.o || this.p;
    }

    public final String toString() {
        String strF = hg9.f(this.a);
        String strJ = p95.j(this.c);
        String strJ2 = p95.j(this.g);
        boolean zC = c();
        String strA = tq5.a(this.i);
        List listB = b();
        String strJ3 = p95.j(this.j);
        String strJ4 = p95.j(this.l);
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append(strF);
        sb.append(", uptimeMillis=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(strJ);
        sb.append(", pressed=");
        sb.append(this.d);
        sb.append(", pressure=");
        sb.append(this.e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f);
        sb.append(", previousPosition=");
        sb.append(strJ2);
        sb.append(", previousPressed=");
        sb.append(this.h);
        sb.append(", isConsumed=");
        sb.append(zC);
        sb.append(", type=");
        sb.append(strA);
        sb.append(", historical=");
        sb.append(listB);
        sb.append(", scrollDelta=");
        sb.append(strJ3);
        sb.append(", scaleFactor=");
        sb.append(this.k);
        return kq5.r(sb, ", panOffset=", strJ4, ")");
    }

    public lq5(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, ArrayList arrayList, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6, f2, j7);
        this.m = arrayList;
        this.n = j8;
    }
}
