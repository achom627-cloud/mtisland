package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class py7 extends xy7 {
    public final WindowInsets c;
    public ow3[] d;
    public ow3 e;
    public az7 f;
    public ow3 g;
    public int h;
    public ef2 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public py7(az7 az7Var, WindowInsets windowInsets) {
        super(az7Var);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private ef2 C(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return ef2.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        r86 r86VarD = gc9.d(display, 0);
        r86 r86VarD2 = gc9.d(display, 1);
        r86 r86VarD3 = gc9.d(display, 2);
        r86 r86VarD4 = gc9.d(display, 3);
        return ef2.a(point.x, point.y, false, r86VarD != null ? r86VarD.b : 0, r86VarD2 != null ? r86VarD2.b : 0, r86VarD3 != null ? r86VarD3.b : 0, r86VarD4 != null ? r86VarD4.b : 0);
    }

    private static List<Rect> D(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[d59.c(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] E(ow3 ow3Var) {
        ArrayList arrayList = new ArrayList();
        int i = ow3Var.a;
        int i2 = ow3Var.d;
        int i3 = ow3Var.c;
        int i4 = ow3Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, ow3Var.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private ow3 F(int i, boolean z) {
        ow3 ow3VarA = ow3.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                ow3 ow3VarG = G(i2, z);
                ow3VarA = ow3.a(Math.max(ow3VarA.a, ow3VarG.a), Math.max(ow3VarA.b, ow3VarG.b), Math.max(ow3VarA.c, ow3VarG.c), Math.max(ow3VarA.d, ow3VarG.d));
            }
        }
        return ow3VarA;
    }

    private ow3 H() {
        az7 az7Var = this.f;
        return az7Var != null ? az7Var.a.l() : ow3.e;
    }

    private ow3 I(View view) {
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    public static boolean K(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.xy7
    public void A(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.xy7
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public ow3 G(int i, boolean z) {
        ow3 ow3VarL;
        int i2;
        ow3 ow3Var = ow3.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    ow3[] ow3VarArr = this.d;
                    ow3VarL = ow3VarArr != null ? ow3VarArr[d59.c(8)] : null;
                    if (ow3VarL != null) {
                        return ow3VarL;
                    }
                    ow3 ow3VarN = n();
                    ow3 ow3VarH = H();
                    int i3 = ow3VarN.d;
                    if (i3 > ow3VarH.d) {
                        return ow3.a(0, 0, 0, i3);
                    }
                    ow3 ow3Var2 = this.g;
                    if (ow3Var2 != null && !ow3Var2.equals(ow3Var) && (i2 = this.g.d) > ow3VarH.d) {
                        return ow3.a(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        az7 az7Var = this.f;
                        bf2 bf2VarH = az7Var != null ? az7Var.a.h() : h();
                        if (bf2VarH != null) {
                            DisplayCutout displayCutout = bf2VarH.a;
                            return ow3.a(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                        }
                    }
                }
            } else {
                if (z) {
                    ow3 ow3VarH2 = H();
                    ow3 ow3VarL2 = l();
                    return ow3.a(Math.max(ow3VarH2.a, ow3VarL2.a), 0, Math.max(ow3VarH2.c, ow3VarL2.c), Math.max(ow3VarH2.d, ow3VarL2.d));
                }
                if ((this.h & 2) == 0) {
                    ow3 ow3VarN2 = n();
                    az7 az7Var2 = this.f;
                    ow3VarL = az7Var2 != null ? az7Var2.a.l() : null;
                    int iMin = ow3VarN2.d;
                    if (ow3VarL != null) {
                        iMin = Math.min(iMin, ow3VarL.d);
                    }
                    return ow3.a(ow3VarN2.a, 0, ow3VarN2.c, iMin);
                }
            }
        } else {
            if (z) {
                return ow3.a(0, Math.max(H().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return ow3.a(0, n().b, 0, 0);
            }
        }
        return ow3Var;
    }

    public boolean J(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !G(i, false).equals(ow3.e);
    }

    @Override // defpackage.xy7
    public void d(View view) {
        this.k = view.getWidth();
        this.j = view.getHeight();
        ow3 ow3VarI = I(view);
        if (ow3VarI == null) {
            ow3VarI = ow3.e;
        }
        x(ow3VarI);
    }

    @Override // defpackage.xy7
    public void e(az7 az7Var) {
        az7Var.a.y(this.f);
        ow3 ow3Var = this.g;
        xy7 xy7Var = az7Var.a;
        xy7Var.x(ow3Var);
        xy7Var.z(this.h);
        xy7Var.v(this.i);
        xy7Var.A(this.l);
        xy7Var.B(this.m);
    }

    @Override // defpackage.xy7
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        py7 py7Var = (py7) obj;
        return Objects.equals(this.g, py7Var.g) && K(this.h, py7Var.h);
    }

    @Override // defpackage.xy7
    public List<Rect> f(int i) {
        return D(this.l, i);
    }

    @Override // defpackage.xy7
    public List<Rect> g(int i) {
        return D(this.m, i);
    }

    @Override // defpackage.xy7
    public ow3 i(int i) {
        return F(i, false);
    }

    @Override // defpackage.xy7
    public ow3 j(int i) {
        return F(i, true);
    }

    @Override // defpackage.xy7
    public final ow3 n() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = ow3.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.xy7
    public void p(View view) {
        this.i = C(view);
    }

    @Override // defpackage.xy7
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iC = d59.c(i);
            this.l[iC] = E(i(i));
            if (i != 8) {
                this.m[iC] = E(j(i));
            }
        }
    }

    @Override // defpackage.xy7
    public az7 r(int i, int i2, int i3, int i4) {
        oy7 ly7Var;
        az7 az7VarC = az7.c(null, this.c);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            ly7Var = new ny7(az7VarC);
        } else if (i5 >= 35) {
            ly7Var = new my7(az7VarC);
        } else {
            ly7Var = i5 >= 34 ? new ly7(az7VarC) : new ky7(az7VarC);
        }
        ly7Var.e(az7.a(n(), i, i2, i3, i4));
        ly7Var.d(az7.a(l(), i, i2, i3, i4));
        return ly7Var.b();
    }

    @Override // defpackage.xy7
    public boolean t() {
        return this.c.isRound();
    }

    @Override // defpackage.xy7
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !J(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.xy7
    public void v(ef2 ef2Var) {
        this.i = ef2Var;
    }

    @Override // defpackage.xy7
    public void w(ow3[] ow3VarArr) {
        this.d = ow3VarArr;
    }

    @Override // defpackage.xy7
    public void x(ow3 ow3Var) {
        this.g = ow3Var;
    }

    @Override // defpackage.xy7
    public void y(az7 az7Var) {
        this.f = az7Var;
    }

    @Override // defpackage.xy7
    public void z(int i) {
        this.h = i;
    }

    public py7(az7 az7Var, py7 py7Var) {
        this(az7Var, new WindowInsets(py7Var.c));
    }
}
