package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wz2 implements xj2, w00, f44 {
    public final Path a;
    public final n54 b;
    public final a10 c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final lf1 g;
    public final lf1 h;
    public er7 i;
    public final ti4 j;
    public z00 k;
    public float l;

    public wz2(ti4 ti4Var, a10 a10Var, yo6 yo6Var) {
        Path path = new Path();
        this.a = path;
        this.b = new n54(1, 0);
        this.f = new ArrayList();
        this.c = a10Var;
        String str = yo6Var.c;
        mj mjVar = yo6Var.e;
        mj mjVar2 = yo6Var.d;
        this.d = str;
        this.e = yo6Var.f;
        this.j = ti4Var;
        if (a10Var.k() != null) {
            g13 g13VarE = ((nj) a10Var.k().V).e();
            this.k = g13VarE;
            g13VarE.a(this);
            a10Var.d(this.k);
        }
        if (mjVar2 == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(yo6Var.b);
        z00 z00VarE = mjVar2.e();
        this.g = (lf1) z00VarE;
        z00VarE.a(this);
        a10Var.d(z00VarE);
        z00 z00VarE2 = mjVar.e();
        this.h = (lf1) z00VarE2;
        z00VarE2.a(this);
        a10Var.d(z00VarE2);
    }

    @Override // defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((dj5) arrayList.get(i)).e(), matrix);
                i++;
            }
        }
    }

    @Override // defpackage.w00
    public final void b() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            wn1 wn1Var = (wn1) list2.get(i);
            if (wn1Var instanceof dj5) {
                this.f.add((dj5) wn1Var);
            }
        }
    }

    @Override // defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        PointF pointF = bj4.a;
        if (obj == 1) {
            this.g.j(p00Var);
            return;
        }
        if (obj == 4) {
            this.h.j(p00Var);
            return;
        }
        ColorFilter colorFilter = bj4.I;
        a10 a10Var = this.c;
        if (obj == colorFilter) {
            er7 er7Var = this.i;
            if (er7Var != null) {
                a10Var.n(er7Var);
            }
            if (p00Var == null) {
                this.i = null;
                return;
            }
            er7 er7Var2 = new er7(p00Var, null);
            this.i = er7Var2;
            er7Var2.a(this);
            a10Var.d(this.i);
            return;
        }
        if (obj == bj4.e) {
            z00 z00Var = this.k;
            if (z00Var != null) {
                z00Var.j(p00Var);
                return;
            }
            er7 er7Var3 = new er7(p00Var, null);
            this.k = er7Var3;
            er7Var3.a(this);
            a10Var.d(this.k);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.xj2
    public final void g(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        MaskFilter maskFilter;
        if (this.e) {
            return;
        }
        lf1 lf1Var = this.g;
        int iL = lf1Var.l(lf1Var.c.d(), lf1Var.c());
        float fIntValue = ((Integer) this.h.e()).intValue() / 100.0f;
        int iC = (et4.c((int) (i * fIntValue)) << 24) | (iL & 16777215);
        n54 n54Var = this.b;
        n54Var.setColor(iC);
        er7 er7Var = this.i;
        if (er7Var != null) {
            n54Var.setColorFilter((ColorFilter) er7Var.e());
        }
        z00 z00Var = this.k;
        if (z00Var != null) {
            float fFloatValue = ((Float) z00Var.e()).floatValue();
            if (fFloatValue == 0.0f) {
                n54Var.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                a10 a10Var = this.c;
                if (a10Var.A == fFloatValue) {
                    maskFilter = a10Var.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    a10Var.B = blurMaskFilter;
                    a10Var.A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                n54Var.setMaskFilter(maskFilter);
            }
            this.l = fFloatValue;
        }
        if (gk2Var != null) {
            gk2Var.a((int) (fIntValue * 255.0f), n54Var);
        } else {
            n54Var.clearShadowLayer();
        }
        Path path = this.a;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                canvas.drawPath(path, n54Var);
                return;
            } else {
                path.addPath(((dj5) arrayList.get(i2)).e(), matrix);
                i2++;
            }
        }
    }

    @Override // defpackage.wn1
    public final String getName() {
        return this.d;
    }

    @Override // defpackage.e44
    public final void h(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        et4.g(d44Var, i, arrayList, d44Var2, this);
    }
}
