package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ss1 {
    public final uc a;
    public final ic1 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public ac7 j;
    public sc7 k;
    public s95 l;
    public x16 n;
    public x16 o;
    public final Object c = new Object();
    public z83 m = mg.d0;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = mn4.a();
    public final Matrix r = new Matrix();

    public ss1(uc ucVar, ic1 ic1Var) {
        this.a = ucVar;
        this.b = ic1Var;
    }

    public final void a() {
        ic1 ic1Var = this.b;
        m74 m74Var = (m74) ic1Var.W;
        InputMethodManager inputMethodManager = (InputMethodManager) m74Var.getValue();
        View view = (View) ic1Var.V;
        if (inputMethodManager.isActive(view)) {
            z83 z83Var = this.m;
            float[] fArr = this.q;
            z83Var.n(new mn4(fArr));
            this.a.o(fArr);
            Matrix matrix = this.r;
            h2a.c(matrix, fArr);
            ac7 ac7Var = this.j;
            ac7Var.getClass();
            long j = ac7Var.b;
            s95 s95Var = this.l;
            s95Var.getClass();
            sc7 sc7Var = this.k;
            sc7Var.getClass();
            vv4 vv4Var = sc7Var.b;
            x16 x16Var = this.n;
            x16Var.getClass();
            float f = x16Var.d;
            float f2 = x16Var.b;
            x16 x16Var2 = this.o;
            x16Var2.getClass();
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder = this.p;
            builder.reset();
            builder.setMatrix(matrix);
            ad7 ad7Var = ac7Var.c;
            int iF = ad7.f(j);
            builder.setSelectionRange(iF, ad7.e(j));
            k56 k56Var = k56.V;
            if (z && iF >= 0) {
                int iL = s95Var.l(iF);
                x16 x16VarC = sc7Var.c(iL);
                float fB = xu9.b(x16VarC.a, 0.0f, (int) (sc7Var.c >> 32));
                boolean zA = p79.a(x16Var, fB, x16VarC.b);
                boolean zA2 = p79.a(x16Var, fB, x16VarC.d);
                boolean z5 = sc7Var.a(iL) == k56Var;
                int i = (zA || zA2) ? 1 : 0;
                if (!zA || !zA2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f3 = x16VarC.b;
                float f4 = x16VarC.d;
                builder.setInsertionMarkerLocation(fB, f3, f4, f4, i);
            }
            CursorAnchorInfo.Builder builder2 = builder;
            if (z2) {
                int iF2 = ad7Var != null ? ad7.f(ad7Var.a) : -1;
                int iE = ad7Var != null ? ad7.e(ad7Var.a) : -1;
                if (iF2 >= 0 && iF2 < iE) {
                    builder2.setComposingText(iF2, ac7Var.a.V.subSequence(iF2, iE));
                    int iL2 = s95Var.l(iF2);
                    int iL3 = s95Var.l(iE);
                    float[] fArr2 = new float[(iL3 - iL2) * 4];
                    vv4Var.a(faa.a(iL2, iL3), fArr2);
                    while (iF2 < iE) {
                        int iL4 = s95Var.l(iF2);
                        int i2 = (iL4 - iL2) * 4;
                        float f5 = fArr2[i2];
                        CursorAnchorInfo.Builder builder3 = builder2;
                        float f6 = fArr2[i2 + 1];
                        int i3 = iE;
                        float f7 = fArr2[i2 + 2];
                        float f8 = fArr2[i2 + 3];
                        int i4 = iF2;
                        int i5 = (x16Var.a < f7 ? 1 : 0) & (f5 < x16Var.c ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!p79.a(x16Var, f5, f6) || !p79.a(x16Var, f7, f8)) {
                            i5 |= 2;
                        }
                        if (sc7Var.a(iL4) == k56Var) {
                            i5 |= 4;
                        }
                        builder3.addCharacterBounds(i4, f5, f6, f7, f8, i5);
                        builder2 = builder3;
                        iF2 = i4 + 1;
                        iE = i3;
                    }
                }
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33 && z3) {
                builder2.setEditorBoundsInfo(wi1.b().setEditorBounds(lv9.e(x16Var2)).setHandwritingBounds(lv9.e(x16Var2)).build());
            }
            if (i6 >= 34 && z4 && !x16Var.g()) {
                int i7 = vv4Var.f - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                int iC = xu9.c(vv4Var.e(f2), 0, i7);
                int iC2 = xu9.c(vv4Var.e(f), 0, i7);
                if (iC <= iC2) {
                    while (true) {
                        builder2.addVisibleLineBounds(sc7Var.e(iC), vv4Var.f(iC), sc7Var.f(iC), vv4Var.b(iC));
                        if (iC == iC2) {
                            break;
                        } else {
                            iC++;
                        }
                    }
                }
            }
            ((InputMethodManager) m74Var.getValue()).updateCursorAnchorInfo(view, builder2.build());
            this.e = false;
        }
    }
}
