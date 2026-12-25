package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e46 implements xj2, dj5, yg3, w00, f44 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final ti4 c;
    public final a10 d;
    public final String e;
    public final boolean f;
    public final g13 g;
    public final g13 h;
    public final ph7 i;
    public fo1 j;

    public e46(ti4 ti4Var, a10 a10Var, b26 b26Var) {
        this.c = ti4Var;
        this.d = a10Var;
        this.e = b26Var.b;
        this.f = b26Var.d;
        g13 g13VarE = b26Var.c.e();
        this.g = g13VarE;
        a10Var.d(g13VarE);
        g13VarE.a(this);
        g13 g13VarE2 = ((nj) b26Var.e).e();
        this.h = g13VarE2;
        a10Var.d(g13VarE2);
        g13VarE2.a(this);
        sj sjVar = (sj) b26Var.f;
        sjVar.getClass();
        ph7 ph7Var = new ph7(sjVar);
        this.i = ph7Var;
        ph7Var.a(a10Var);
        ph7Var.b(this);
    }

    @Override // defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        this.j.a(rectF, matrix, z);
    }

    @Override // defpackage.w00
    public final void b() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        this.j.c(list, list2);
    }

    @Override // defpackage.yg3
    public final void d(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((wn1) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new fo1(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // defpackage.dj5
    public final Path e() {
        Path pathE = this.j.e();
        Path path = this.b;
        path.reset();
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            Matrix matrixF = this.i.f(i + fFloatValue2);
            Matrix matrix = this.a;
            matrix.set(matrixF);
            path.addPath(pathE, matrix);
        }
        return path;
    }

    @Override // defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        if (this.i.c(p00Var, obj)) {
            return;
        }
        if (obj == bj4.s) {
            this.g.j(p00Var);
        } else if (obj == bj4.t) {
            this.h.j(p00Var);
        }
    }

    @Override // defpackage.xj2
    public final void g(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        float fFloatValue = ((Float) this.g.e()).floatValue();
        float fFloatValue2 = ((Float) this.h.e()).floatValue();
        ph7 ph7Var = this.i;
        float fFloatValue3 = ((Float) ph7Var.v.e()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) ph7Var.w.e()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            Matrix matrix2 = this.a;
            matrix2.set(matrix);
            float f = i2;
            matrix2.preConcat(ph7Var.f(f + fFloatValue2));
            this.j.g(canvas, matrix2, (int) (et4.f(fFloatValue3, fFloatValue4, f / fFloatValue) * i), gk2Var);
        }
    }

    @Override // defpackage.wn1
    public final String getName() {
        return this.e;
    }

    @Override // defpackage.e44
    public final void h(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        et4.g(d44Var, i, arrayList, d44Var2, this);
        for (int i2 = 0; i2 < this.j.i.size(); i2++) {
            wn1 wn1Var = (wn1) this.j.i.get(i2);
            if (wn1Var instanceof f44) {
                et4.g(d44Var, i, arrayList, d44Var2, (f44) wn1Var);
            }
        }
    }
}
