package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w54 {
    public final List a;
    public final ji4 b;
    public final String c;
    public final long d;
    public final int e;
    public final long f;
    public final String g;
    public final List h;
    public final sj i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final mj q;
    public final fw3 r;
    public final nj s;
    public final List t;
    public final int u;
    public final boolean v;
    public final i36 w;
    public final kf1 x;
    public final int y;

    public w54(List list, ji4 ji4Var, String str, long j, int i, long j2, String str2, List list2, sj sjVar, int i2, int i3, int i4, float f, float f2, float f3, float f4, mj mjVar, fw3 fw3Var, List list3, int i5, nj njVar, boolean z, i36 i36Var, kf1 kf1Var, int i6) {
        this.a = list;
        this.b = ji4Var;
        this.c = str;
        this.d = j;
        this.e = i;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = sjVar;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = mjVar;
        this.r = fw3Var;
        this.t = list3;
        this.u = i5;
        this.s = njVar;
        this.v = z;
        this.w = i36Var;
        this.x = kf1Var;
        this.y = i6;
    }

    public final String a(String str) {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(this.c);
        sb.append("\n");
        long j = this.f;
        ji4 ji4Var = this.b;
        w54 w54Var = (w54) ji4Var.i.c(j);
        if (w54Var != null) {
            sb.append("\t\tParents: ");
            sb.append(w54Var.c);
            for (w54 w54Var2 = (w54) ji4Var.i.c(w54Var.f); w54Var2 != null; w54Var2 = (w54) ji4Var.i.c(w54Var2.f)) {
                sb.append("->");
                sb.append(w54Var2.c);
            }
            sb.append(str);
            sb.append("\n");
        }
        List list = this.h;
        if (!list.isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(list.size());
            sb.append("\n");
        }
        int i2 = this.j;
        if (i2 != 0 && (i = this.k) != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.l)));
        }
        List list2 = this.a;
        if (!list2.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (Object obj : list2) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public final String toString() {
        return a("");
    }
}
