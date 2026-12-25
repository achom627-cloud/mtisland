package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h10 implements w00, f44, xj2 {
    public final ti4 e;
    public final a10 f;
    public final float[] h;
    public final n54 i;
    public final g13 j;
    public final lf1 k;
    public final ArrayList l;
    public final g13 m;
    public er7 n;
    public z00 o;
    public float p;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    public h10(ti4 ti4Var, a10 a10Var, Paint.Cap cap, Paint.Join join, float f, mj mjVar, nj njVar, ArrayList arrayList, nj njVar2) {
        n54 n54Var = new n54(1, 0);
        this.i = n54Var;
        this.p = 0.0f;
        this.e = ti4Var;
        this.f = a10Var;
        n54Var.setStyle(Paint.Style.STROKE);
        n54Var.setStrokeCap(cap);
        n54Var.setStrokeJoin(join);
        n54Var.setStrokeMiter(f);
        this.k = (lf1) mjVar.e();
        this.j = njVar.e();
        if (njVar2 == null) {
            this.m = null;
        } else {
            this.m = njVar2.e();
        }
        this.l = new ArrayList(arrayList.size());
        this.h = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            this.l.add(((nj) arrayList.get(i)).e());
        }
        a10Var.d(this.k);
        a10Var.d(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            a10Var.d((z00) this.l.get(i2));
        }
        g13 g13Var = this.m;
        if (g13Var != null) {
            a10Var.d(g13Var);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((z00) this.l.get(i3)).a(this);
        }
        g13 g13Var2 = this.m;
        if (g13Var2 != null) {
            g13Var2.a(this);
        }
        if (a10Var.k() != null) {
            g13 g13VarE = ((nj) a10Var.k().V).e();
            this.o = g13VarE;
            g13VarE.a(this);
            a10Var.d(this.o);
        }
    }

    @Override // defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fL = this.j.l() / 2.0f;
                rectF2.set(rectF2.left - fL, rectF2.top - fL, rectF2.right + fL, rectF2.bottom + fL);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
            g10 g10Var = (g10) arrayList.get(i);
            for (int i2 = 0; i2 < g10Var.a.size(); i2++) {
                path.addPath(((dj5) g10Var.a.get(i2)).e(), matrix);
            }
            i++;
        }
    }

    @Override // defpackage.w00
    public final void b() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x0062 A[SYNTHETIC] */
    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        g10 g10Var = null;
        hj7 hj7Var = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            wn1 wn1Var = (wn1) arrayList2.get(size);
            if (wn1Var instanceof hj7) {
                hj7 hj7Var2 = (hj7) wn1Var;
                if (hj7Var2.c == 2) {
                    hj7Var = hj7Var2;
                }
            }
        }
        if (hj7Var != null) {
            hj7Var.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.g;
            if (size2 < 0) {
                break;
            }
            wn1 wn1Var2 = (wn1) list2.get(size2);
            if (wn1Var2 instanceof hj7) {
                hj7 hj7Var3 = (hj7) wn1Var2;
                if (hj7Var3.c == 2) {
                    if (g10Var != null) {
                        arrayList.add(g10Var);
                    }
                    g10 g10Var2 = new g10(hj7Var3);
                    hj7Var3.d(this);
                    g10Var = g10Var2;
                } else if (!(wn1Var2 instanceof dj5)) {
                    if (g10Var == null) {
                        g10Var = new g10(hj7Var);
                    }
                    g10Var.a.add((dj5) wn1Var2);
                }
            } else if (!(wn1Var2 instanceof dj5)) {
                if (g10Var == null) {
                    g10Var = new g10(hj7Var);
                }
                g10Var.a.add((dj5) wn1Var2);
            }
        }
        if (g10Var != null) {
            arrayList.add(g10Var);
        }
    }

    public void f(p00 p00Var, Object obj) {
        PointF pointF = bj4.a;
        if (obj == 4) {
            this.k.j(p00Var);
            return;
        }
        if (obj == bj4.q) {
            this.j.j(p00Var);
            return;
        }
        ColorFilter colorFilter = bj4.I;
        a10 a10Var = this.f;
        if (obj == colorFilter) {
            er7 er7Var = this.n;
            if (er7Var != null) {
                a10Var.n(er7Var);
            }
            if (p00Var == null) {
                this.n = null;
                return;
            }
            er7 er7Var2 = new er7(p00Var, null);
            this.n = er7Var2;
            er7Var2.a(this);
            a10Var.d(this.n);
            return;
        }
        if (obj == bj4.e) {
            z00 z00Var = this.o;
            if (z00Var != null) {
                z00Var.j(p00Var);
                return;
            }
            er7 er7Var3 = new er7(p00Var, null);
            this.o = er7Var3;
            er7Var3.a(this);
            a10Var.d(this.o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01f0  */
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
    public void g(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        int i2;
        float f;
        MaskFilter maskFilter;
        float[] fArr;
        h10 h10Var = this;
        float[] fArr2 = (float[]) pq7.e.get();
        boolean z = false;
        fArr2[0] = 0.0f;
        int i3 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        float f2 = 100.0f;
        float fIntValue = ((Integer) h10Var.k.e()).intValue() / 100.0f;
        int iC = et4.c((int) (i * fIntValue));
        n54 n54Var = h10Var.i;
        n54Var.setAlpha(iC);
        n54Var.setStrokeWidth(h10Var.j.l());
        if (n54Var.getStrokeWidth() <= 0.0f) {
            return;
        }
        ArrayList arrayList = h10Var.l;
        if (!arrayList.isEmpty()) {
            int i4 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = h10Var.h;
                if (i4 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((z00) arrayList.get(i4)).e()).floatValue();
                fArr[i4] = fFloatValue;
                if (i4 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i4] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i4] = 0.1f;
                }
                i4++;
            }
            g13 g13Var = h10Var.m;
            n54Var.setPathEffect(new DashPathEffect(fArr, g13Var == null ? 0.0f : ((Float) g13Var.e()).floatValue()));
        }
        er7 er7Var = h10Var.n;
        if (er7Var != null) {
            n54Var.setColorFilter((ColorFilter) er7Var.e());
        }
        z00 z00Var = h10Var.o;
        if (z00Var != null) {
            float fFloatValue2 = ((Float) z00Var.e()).floatValue();
            if (fFloatValue2 == 0.0f) {
                n54Var.setMaskFilter(null);
            } else if (fFloatValue2 != h10Var.p) {
                a10 a10Var = h10Var.f;
                if (a10Var.A == fFloatValue2) {
                    maskFilter = a10Var.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    a10Var.B = blurMaskFilter;
                    a10Var.A = fFloatValue2;
                    maskFilter = blurMaskFilter;
                }
                n54Var.setMaskFilter(maskFilter);
            }
            h10Var.p = fFloatValue2;
        }
        if (gk2Var != null) {
            gk2Var.a((int) (fIntValue * 255.0f), n54Var);
        }
        canvas.save();
        canvas.concat(matrix);
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = h10Var.g;
            if (i5 >= arrayList2.size()) {
                canvas.restore();
                return;
            }
            g10 g10Var = (g10) arrayList2.get(i5);
            hj7 hj7Var = g10Var.b;
            ArrayList arrayList3 = g10Var.a;
            Path path = h10Var.b;
            if (hj7Var != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i3; size2 >= 0; size2--) {
                    path.addPath(((dj5) arrayList3.get(size2)).e());
                }
                float fFloatValue3 = ((Float) hj7Var.d.e()).floatValue() / f2;
                float fFloatValue4 = ((Float) hj7Var.e.e()).floatValue() / f2;
                float fFloatValue5 = ((Float) hj7Var.f.e()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = h10Var.a;
                    pathMeasure.setPath(path, z);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    float f3 = fFloatValue5 * length;
                    float f4 = (fFloatValue3 * length) + f3;
                    float fMin = Math.min((fFloatValue4 * length) + f3, (f4 + length) - 1.0f);
                    int size3 = arrayList3.size() - i3;
                    float f5 = 0.0f;
                    while (size3 >= 0) {
                        int i6 = i3;
                        Path pathE = ((dj5) arrayList3.get(size3)).e();
                        Path path2 = h10Var.c;
                        path2.set(pathE);
                        pathMeasure.setPath(path2, z);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f6 = fMin - length;
                            if (f6 >= f5 + length2 || f5 >= f6) {
                                f = f5 + length2;
                                if (f < f4 && f5 <= fMin) {
                                    if (f > fMin || f4 >= f5) {
                                        pq7.a(path2, f4 < f5 ? 0.0f : (f4 - f5) / length2, fMin > f ? 1.0f : (fMin - f5) / length2, 0.0f);
                                        canvas.drawPath(path2, n54Var);
                                    } else {
                                        canvas.drawPath(path2, n54Var);
                                    }
                                }
                            } else {
                                pq7.a(path2, f4 > length ? (f4 - length) / length2 : 0.0f, Math.min(f6 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, n54Var);
                            }
                        } else {
                            f = f5 + length2;
                            if (f < f4) {
                            }
                        }
                        f5 += length2;
                        size3--;
                        h10Var = this;
                        i3 = i6;
                        z = false;
                    }
                } else {
                    canvas.drawPath(path, n54Var);
                }
                i2 = i3;
            } else {
                i2 = i3;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((dj5) arrayList3.get(size4)).e());
                }
                canvas.drawPath(path, n54Var);
            }
            i5++;
            h10Var = this;
            i3 = i2;
            z = false;
            f2 = 100.0f;
        }
    }

    @Override // defpackage.e44
    public final void h(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        et4.g(d44Var, i, arrayList, d44Var2, this);
    }
}
