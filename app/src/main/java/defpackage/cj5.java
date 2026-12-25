package defpackage;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cj5 extends dr7 {
    public x80 b;
    public float c = 1.0f;
    public List d;
    public float e;
    public float f;
    public x80 g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public a37 q;
    public final zf r;
    public zf s;
    public zf t;
    public final m74 u;

    public cj5() {
        int i = as7.a;
        this.d = kr2.U;
        this.e = 1.0f;
        this.h = 0;
        this.i = 0;
        this.j = 4.0f;
        this.l = 1.0f;
        this.n = true;
        this.o = true;
        zf zfVarA = bg.a();
        this.r = zfVarA;
        this.s = zfVarA;
        this.u = u8a.d(ya4.V, new ba5(8));
    }

    @Override // defpackage.dr7
    public final void a(lj2 lj2Var) {
        lj2 lj2Var2;
        a37 a37Var;
        if (this.n) {
            h99.h(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        x80 x80Var = this.b;
        if (x80Var != null) {
            lj2Var2 = lj2Var;
            lj2.w(lj2Var2, this.s, x80Var, this.c, null, 56);
        } else {
            lj2Var2 = lj2Var;
        }
        x80 x80Var2 = this.g;
        if (x80Var2 != null) {
            a37 a37Var2 = this.q;
            if (this.o || a37Var2 == null) {
                a37 a37Var3 = new a37(this.f, this.j, this.h, this.i, 16);
                this.q = a37Var3;
                this.o = false;
                a37Var = a37Var3;
            } else {
                a37Var = a37Var2;
            }
            lj2.w(lj2Var2, this.s, x80Var2, this.e, a37Var, 48);
        }
    }

    public final void e() {
        float f = this.k;
        zf zfVar = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = zfVar;
            return;
        }
        if (oz3.d(this.s, zfVar)) {
            this.s = bg.a();
        } else {
            Path.FillType fillType = this.s.a.getFillType();
            Path.FillType fillType2 = Path.FillType.EVEN_ODD;
            boolean z = fillType == fillType2;
            this.s.l();
            Path path = this.s.a;
            if (!z) {
                fillType2 = Path.FillType.WINDING;
            }
            path.setFillType(fillType2);
        }
        m74 m74Var = this.u;
        ((ag) m74Var.getValue()).b(zfVar, false);
        float length = ((ag) m74Var.getValue()).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((ag) m74Var.getValue()).a(f4, f5, this.s, true);
            return;
        }
        zf zfVarA = this.t;
        if (zfVarA == null) {
            zfVarA = bg.a();
            this.t = zfVarA;
        }
        zfVarA.k();
        ((ag) m74Var.getValue()).a(f4, length, zfVarA, true);
        zf.a(this.s, zfVarA);
        zfVarA.k();
        ((ag) m74Var.getValue()).a(0.0f, f5, zfVarA, true);
        zf.a(this.s, zfVarA);
    }

    public final String toString() {
        return this.r.toString();
    }
}
