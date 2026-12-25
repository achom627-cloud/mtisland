package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class db4 {
    public final ff a;
    public final fw3 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public ac7 j;
    public sc7 k;
    public s95 l;
    public x16 m;
    public x16 n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = mn4.a();
    public final Matrix q = new Matrix();

    public db4(ff ffVar, fw3 fw3Var) {
        this.a = ffVar;
        this.b = fw3Var;
    }

    public final void a() {
        fw3 fw3Var = this.b;
        InputMethodManager inputMethodManagerM = fw3Var.m();
        View view = (View) fw3Var.V;
        if (!inputMethodManagerM.isActive(view) || this.j == null || this.l == null || this.k == null || this.m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        mn4.d(fArr);
        c64 c64Var = (c64) this.a.b0.l0.getValue();
        if (c64Var != null) {
            if (!c64Var.F()) {
                c64Var = null;
            }
            if (c64Var != null) {
                c64Var.I(fArr);
            }
        }
        x16 x16Var = this.n;
        x16Var.getClass();
        float f = -x16Var.a;
        x16 x16Var2 = this.n;
        x16Var2.getClass();
        mn4.i(fArr, f, -x16Var2.b);
        Matrix matrix = this.q;
        h2a.c(matrix, fArr);
        ac7 ac7Var = this.j;
        ac7Var.getClass();
        long j = ac7Var.b;
        s95 s95Var = this.l;
        s95Var.getClass();
        sc7 sc7Var = this.k;
        sc7Var.getClass();
        vv4 vv4Var = sc7Var.b;
        x16 x16Var3 = this.m;
        x16Var3.getClass();
        float f2 = x16Var3.d;
        float f3 = x16Var3.b;
        x16 x16Var4 = this.n;
        x16Var4.getClass();
        boolean z = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        boolean z4 = this.i;
        CursorAnchorInfo.Builder builder = this.o;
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
            boolean zA = w9a.a(x16Var3, fB, x16VarC.b);
            boolean zA2 = w9a.a(x16Var3, fB, x16VarC.d);
            boolean z5 = sc7Var.a(iL) == k56Var;
            int i = (zA || zA2) ? 1 : 0;
            if (!zA || !zA2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f4 = x16VarC.b;
            float f5 = x16VarC.d;
            builder.setInsertionMarkerLocation(fB, f4, f5, f5, i);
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
                    float f6 = fArr2[i2];
                    CursorAnchorInfo.Builder builder3 = builder2;
                    float f7 = fArr2[i2 + 1];
                    int i3 = iL2;
                    float f8 = fArr2[i2 + 2];
                    float f9 = fArr2[i2 + 3];
                    int i4 = iE;
                    int i5 = (x16Var3.a < f8 ? 1 : 0) & (f6 < x16Var3.c ? 1 : 0) & (f3 < f9 ? 1 : 0) & (f7 < f2 ? 1 : 0);
                    if (!w9a.a(x16Var3, f6, f7) || !w9a.a(x16Var3, f8, f9)) {
                        i5 |= 2;
                    }
                    if (sc7Var.a(iL4) == k56Var) {
                        i5 |= 4;
                    }
                    int i6 = iF2;
                    builder3.addCharacterBounds(i6, f6, f7, f8, f9, i5);
                    builder2 = builder3;
                    iF2 = i6 + 1;
                    iL2 = i3;
                    iE = i4;
                }
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33 && z3) {
            builder2.setEditorBoundsInfo(wi1.b().setEditorBounds(lv9.e(x16Var4)).setHandwritingBounds(lv9.e(x16Var4)).build());
        }
        if (i7 >= 34 && z4 && !x16Var3.g()) {
            int i8 = vv4Var.f - 1;
            if (i8 < 0) {
                i8 = 0;
            }
            int iC = xu9.c(vv4Var.e(f3), 0, i8);
            int iC2 = xu9.c(vv4Var.e(f2), 0, i8);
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
        fw3Var.m().updateCursorAnchorInfo(view, builder2.build());
        this.e = false;
    }
}
