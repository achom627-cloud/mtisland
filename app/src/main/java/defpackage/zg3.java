package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zg3 extends dr7 {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = ef1.j;
    public List f;
    public boolean g;
    public zf h;
    public z83 i;
    public final ip1 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public zg3() {
        int i = as7.a;
        this.f = kr2.U;
        this.g = true;
        this.j = new ip1(18, this);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // defpackage.dr7
    public final void a(lj2 lj2Var) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = mn4.a();
                this.b = fArrA;
            } else {
                mn4.d(fArrA);
            }
            mn4.i(fArrA, this.q + this.m, this.r + this.n);
            mn4.e(fArrA, this.l);
            mn4.f(fArrA, this.o, this.p);
            mn4.i(fArrA, -this.m, -this.n);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                zf zfVarA = this.h;
                if (zfVarA == null) {
                    zfVarA = bg.a();
                    this.h = zfVarA;
                }
                h99.h(this.f, zfVarA);
            }
            this.g = false;
        }
        ic1 ic1VarJ = lj2Var.J();
        long jY = ic1VarJ.y();
        ic1VarJ.q().m();
        try {
            i36 i36Var = (i36) ic1VarJ.V;
            float[] fArr = this.b;
            if (fArr != null) {
                ((ic1) i36Var.V).q().r(fArr);
            }
            zf zfVar = this.h;
            if (!this.f.isEmpty() && zfVar != null) {
                i36Var.E(zfVar, 1);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((dr7) arrayList.get(i)).a(lj2Var);
            }
        } finally {
            uq1.r(ic1VarJ, jY);
        }
    }

    @Override // defpackage.dr7
    public final z83 b() {
        return this.i;
    }

    @Override // defpackage.dr7
    public final void d(ip1 ip1Var) {
        this.i = ip1Var;
    }

    public final void e(int i, dr7 dr7Var) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, dr7Var);
        } else {
            arrayList.add(dr7Var);
        }
        g(dr7Var);
        dr7Var.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            int i = as7.a;
            if (ef1.i(j2) == ef1.i(j) && ef1.h(j2) == ef1.h(j) && ef1.f(j2) == ef1.f(j)) {
                return;
            }
            this.d = false;
            this.e = ef1.j;
        }
    }

    public final void g(dr7 dr7Var) {
        if (!(dr7Var instanceof cj5)) {
            if (dr7Var instanceof zg3) {
                zg3 zg3Var = (zg3) dr7Var;
                if (zg3Var.d && this.d) {
                    f(zg3Var.e);
                    return;
                } else {
                    this.d = false;
                    this.e = ef1.j;
                    return;
                }
            }
            return;
        }
        cj5 cj5Var = (cj5) dr7Var;
        x80 x80Var = cj5Var.b;
        if (this.d && x80Var != null) {
            if (x80Var instanceof ex6) {
                f(((ex6) x80Var).a);
            } else {
                this.d = false;
                this.e = ef1.j;
            }
        }
        x80 x80Var2 = cj5Var.g;
        if (this.d && x80Var2 != null) {
            if (x80Var2 instanceof ex6) {
                f(((ex6) x80Var2).a);
            } else {
                this.d = false;
                this.e = ef1.j;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            dr7 dr7Var = (dr7) arrayList.get(i);
            sb.append("\t");
            sb.append(dr7Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
