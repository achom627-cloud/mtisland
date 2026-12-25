package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uh extends TextPaint {
    public sf a;
    public ga7 b;
    public int c;
    public io6 d;
    public ef1 e;
    public x80 f;
    public mc2 g;
    public ht6 h;
    public mj2 i;

    public final sf a() {
        sf sfVar = this.a;
        if (sfVar != null) {
            return sfVar;
        }
        sf sfVar2 = new sf(this);
        this.a = sfVar2;
        return sfVar2;
    }

    public final void b(int i) {
        if (i == this.c) {
            return;
        }
        a().g(i);
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    public final void c(x80 x80Var, long j, float f) {
        if (x80Var == null) {
            this.g = null;
            this.f = null;
            this.h = null;
            setShader(null);
            return;
        }
        if (x80Var instanceof ex6) {
            d(j9a.b(f, ((ex6) x80Var).a));
            return;
        }
        if (!(x80Var instanceof go6)) {
            ev2.m();
            return;
        }
        int i = 0;
        if (oz3.d(this.f, x80Var)) {
            ht6 ht6Var = this.h;
            if (!(ht6Var == null ? false : ht6.a(ht6Var.a, j))) {
                if (j != 9205357640488583168L) {
                    this.f = x80Var;
                    this.h = new ht6(j);
                    this.g = a5a.e(new th(i, j, x80Var));
                }
            }
        } else if (j != 9205357640488583168L) {
            this.f = x80Var;
            this.h = new ht6(j);
            this.g = a5a.e(new th(i, j, x80Var));
        }
        sf sfVarA = a();
        mc2 mc2Var = this.g;
        sfVarA.k(mc2Var != null ? (Shader) mc2Var.getValue() : null);
        this.e = null;
        o2a.b(this, f);
    }

    public final void d(long j) {
        ef1 ef1Var = this.e;
        if ((ef1Var == null ? false : ef1.d(ef1Var.a, j)) || j == 16) {
            return;
        }
        this.e = new ef1(j);
        setColor(hw4.j(j));
        this.g = null;
        this.f = null;
        this.h = null;
        setShader(null);
    }

    public final void e(mj2 mj2Var) {
        if (mj2Var == null || oz3.d(this.i, mj2Var)) {
            return;
        }
        this.i = mj2Var;
        if (mj2Var.equals(vz2.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(mj2Var instanceof a37)) {
            ev2.m();
            return;
        }
        a().o(1);
        a37 a37Var = (a37) mj2Var;
        a().n(a37Var.a);
        sf sfVarA = a();
        ((Paint) sfVarA.c).setStrokeMiter(a37Var.b);
        a().m(a37Var.d);
        a().l(a37Var.c);
        ((Paint) a().c).setPathEffect(null);
    }

    public final void f(io6 io6Var) {
        if (io6Var == null || oz3.d(this.d, io6Var)) {
            return;
        }
        this.d = io6Var;
        if (io6Var.equals(io6.d)) {
            clearShadowLayer();
            return;
        }
        io6 io6Var2 = this.d;
        float f = io6Var2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (io6Var2.b >> 32)), Float.intBitsToFloat((int) (this.d.b & 4294967295L)), hw4.j(this.d.a));
    }

    public final void g(ga7 ga7Var) {
        if (ga7Var == null || oz3.d(this.b, ga7Var)) {
            return;
        }
        this.b = ga7Var;
        int i = ga7Var.a;
        setUnderlineText((i | 1) == i);
        int i2 = this.b.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
