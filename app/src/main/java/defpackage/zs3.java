package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zs3 {
    public final Context a;
    public at3 b;
    public Object c;
    public j87 d;
    public final Map e;
    public xq1 f;
    public xq1 g;
    public xq1 h;
    public final z83 i;
    public final z83 j;
    public final z83 k;
    public pt6 l;
    public kb6 m;
    public rr5 n;
    public Object o;

    public zs3(ct3 ct3Var, Context context) {
        this.a = context;
        this.b = ct3Var.t;
        this.c = ct3Var.b;
        this.d = ct3Var.c;
        this.e = ct3Var.d;
        bt3 bt3Var = ct3Var.s;
        this.f = bt3Var.a;
        this.g = bt3Var.b;
        this.h = bt3Var.c;
        this.i = bt3Var.d;
        this.j = bt3Var.e;
        this.k = bt3Var.f;
        this.l = bt3Var.g;
        this.m = bt3Var.h;
        this.n = bt3Var.i;
        this.o = ct3Var.r;
    }

    public final ct3 a() {
        zx2 zx2Var;
        Object obj = this.c;
        if (obj == null) {
            obj = q85.a;
        }
        Object obj2 = obj;
        j87 j87Var = this.d;
        Boolean bool = Boolean.FALSE;
        Map mapG = this.e;
        if (oz3.d(mapG, bool)) {
            mapG.getClass();
            mapG = n09.g(qj7.e(mapG));
        } else if (mapG == null) {
            throw new AssertionError();
        }
        Map map = mapG;
        map.getClass();
        at3 at3Var = this.b;
        tz2 tz2Var = at3Var.a;
        qc0 qc0Var = at3Var.e;
        qc0 qc0Var2 = at3Var.f;
        qc0 qc0Var3 = at3Var.g;
        xq1 xq1Var = this.f;
        if (xq1Var == null) {
            xq1Var = at3Var.b;
        }
        xq1 xq1Var2 = xq1Var;
        xq1 xq1Var3 = this.g;
        if (xq1Var3 == null) {
            xq1Var3 = at3Var.c;
        }
        xq1 xq1Var4 = xq1Var3;
        xq1 xq1Var5 = this.h;
        if (xq1Var5 == null) {
            xq1Var5 = at3Var.d;
        }
        xq1 xq1Var6 = xq1Var5;
        z83 z83Var = this.i;
        if (z83Var == null) {
            z83Var = at3Var.h;
        }
        z83 z83Var2 = z83Var;
        z83 z83Var3 = this.j;
        if (z83Var3 == null) {
            z83Var3 = at3Var.i;
        }
        z83 z83Var4 = z83Var3;
        z83 z83Var5 = this.k;
        if (z83Var5 == null) {
            z83Var5 = at3Var.j;
        }
        z83 z83Var6 = z83Var5;
        pt6 pt6Var = this.l;
        if (pt6Var == null) {
            pt6Var = at3Var.k;
        }
        pt6 pt6Var2 = pt6Var;
        kb6 kb6Var = this.m;
        if (kb6Var == null) {
            kb6Var = at3Var.l;
        }
        kb6 kb6Var2 = kb6Var;
        rr5 rr5Var = this.n;
        if (rr5Var == null) {
            rr5Var = at3Var.m;
        }
        rr5 rr5Var2 = rr5Var;
        Object obj3 = this.o;
        if (obj3 instanceof xx2) {
            zx2Var = new zx2(n09.g(((xx2) obj3).a));
        } else {
            if (!(obj3 instanceof zx2)) {
                throw new AssertionError();
            }
            zx2Var = (zx2) obj3;
        }
        return new ct3(this.a, obj2, j87Var, map, tz2Var, xq1Var2, xq1Var4, xq1Var6, qc0Var, qc0Var2, qc0Var3, z83Var2, z83Var4, z83Var6, pt6Var2, kb6Var2, rr5Var2, zx2Var, new bt3(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n), this.b);
    }

    public zs3(Context context) {
        this.a = context;
        this.b = at3.o;
        this.c = null;
        this.d = null;
        this.e = lr2.U;
        this.f = null;
        this.g = null;
        this.h = null;
        mg mgVar = mg.l0;
        this.i = mgVar;
        this.j = mgVar;
        this.k = mgVar;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = zx2.b;
    }
}
