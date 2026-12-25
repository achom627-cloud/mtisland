package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fy6 {
    public final ji5 A;
    public final gr1 a;
    public final tw6 b;
    public final tw6 c;
    public int d;
    public final ArrayList e;
    public final ArrayList f;
    public dz6 g;
    public final ArrayList h;
    public final ArrayList i;
    public int j;
    public final ji5 k;
    public final ji5 l;
    public final ji5 m;
    public final lj n;
    public final fi5 o;
    public final RuntimeShader p;
    public final y80 q;
    public boolean r;
    public final ji5 s;
    public dz6 t;
    public dz6 u;
    public final lj v;
    public final ji5 w;
    public final p95[] x;
    public final long[] y;
    public int z;

    public fy6(gr1 gr1Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        RuntimeShader runtimeShaderB;
        gr1Var.getClass();
        this.a = gr1Var;
        this.b = new tw6();
        this.c = new tw6();
        y80 y80Var = null;
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList = new ArrayList(3);
            for (int i = 0; i < 3; i++) {
                vl2.g();
                arrayList.add(vl2.b(ay6.b));
            }
        } else {
            arrayList = null;
        }
        this.e = arrayList;
        if (Build.VERSION.SDK_INT < 33 || arrayList == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(ye1.r(arrayList, 10));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(new y80(vl2.a(obj)));
            }
        }
        this.f = arrayList2;
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList3 = new ArrayList(3);
            for (int i3 = 0; i3 < 3; i3++) {
                vl2.g();
                arrayList3.add(vl2.b(ay6.a));
            }
        } else {
            arrayList3 = null;
        }
        this.h = arrayList3;
        if (Build.VERSION.SDK_INT < 33 || arrayList3 == null) {
            arrayList4 = null;
        } else {
            arrayList4 = new ArrayList(ye1.r(arrayList3, 10));
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                arrayList4.add(new y80(vl2.a(obj2)));
            }
        }
        this.i = arrayList4;
        this.k = a5a.k(new p95(9205357640488583168L));
        this.l = a5a.k(new p95(9205357640488583168L));
        this.m = a5a.k(new p95(9205357640488583168L));
        this.n = pk4.a(0.0f);
        this.o = new fi5(0.0f);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33) {
            vl2.g();
            runtimeShaderB = vl2.b(ay6.b);
        } else {
            runtimeShaderB = null;
        }
        this.p = runtimeShaderB;
        if (i5 >= 33 && runtimeShaderB != null) {
            y80Var = new y80(runtimeShaderB);
        }
        this.q = y80Var;
        Boolean bool = Boolean.FALSE;
        this.s = a5a.k(bool);
        this.v = pk4.a(0.0f);
        this.w = a5a.k(bool);
        p95[] p95VarArr = new p95[4];
        for (int i6 = 0; i6 < 4; i6++) {
            p95VarArr[i6] = new p95(9205357640488583168L);
        }
        this.x = p95VarArr;
        this.y = new long[4];
        this.A = a5a.k(0L);
    }

    public final long a() {
        return ((p95) this.l.getValue()).a;
    }

    public final long b() {
        return ((p95) this.k.getValue()).a;
    }

    public final void c() {
        if (this.r) {
            int i = 0;
            this.r = false;
            this.s.setValue(Boolean.FALSE);
            dz6 dz6Var = this.u;
            rp1 rp1Var = null;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            this.u = t7a.e(this.a, null, null, new by6(this, rp1Var, i), 3);
        }
    }

    public final void d(long j, long j2) {
        int i = (this.z + 3) % 4;
        p95[] p95VarArr = this.x;
        boolean zC = p95.c(p95VarArr[i].a, 9205357640488583168L);
        long[] jArr = this.y;
        if (zC || j2 - jArr[i] >= 40) {
            p95VarArr[this.z] = new p95(b());
            int i2 = this.z;
            jArr[i2] = j2;
            this.z = (i2 + 1) % 4;
        }
        this.k.setValue(new p95(j));
    }

    public final void e(long j, long j2) {
        this.k.setValue(new p95(j));
        this.l.setValue(new p95(j));
        this.m.setValue(new p95(j));
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            this.x[i2] = new p95(9205357640488583168L);
        }
        bt.u(this.y, j2);
        this.r = true;
        this.s.setValue(Boolean.TRUE);
        this.w.setValue(Boolean.FALSE);
        dz6 dz6Var = this.u;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        dz6 dz6Var2 = this.t;
        if (dz6Var2 != null) {
            dz6Var2.m(null);
        }
        this.t = t7a.e(this.a, null, null, new dy6(this, rp1Var, i), 3);
    }
}
