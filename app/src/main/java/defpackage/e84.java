package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e84 {
    public in1 b;
    public int c;
    public int d;
    public int f;
    public int g;
    public final /* synthetic */ g84 h;
    public c84[] a = la9.a;
    public int e = 1;

    public e84(g84 g84Var) {
        this.h = g84Var;
    }

    public static void b(e84 e84Var, o84 o84Var, gr1 gr1Var, rg3 rg3Var, int i, int i2, boolean z) {
        e84Var.h.getClass();
        long jB = o84Var.b(0);
        e84Var.a(o84Var, gr1Var, rg3Var, i, i2, (int) (!z ? jB & 4294967295L : jB >> 32));
    }

    public final void a(o84 o84Var, gr1 gr1Var, rg3 rg3Var, int i, int i2, int i3) {
        c84[] c84VarArr;
        c84[] c84VarArr2 = this.a;
        int length = c84VarArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                this.f = i;
                this.g = i2;
                break;
            } else {
                c84 c84Var = c84VarArr2[i4];
                if (c84Var != null && c84Var.g) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        int size = o84Var.i().size();
        int length2 = this.a.length;
        while (true) {
            c84VarArr = this.a;
            if (size >= length2) {
                break;
            }
            c84 c84Var2 = c84VarArr[size];
            if (c84Var2 != null) {
                c84Var2.c();
            }
            size++;
        }
        if (c84VarArr.length != o84Var.i().size()) {
            this.a = (c84[]) Arrays.copyOf(this.a, o84Var.i().size());
        }
        this.b = new in1(o84Var.h());
        this.c = i3;
        this.d = o84Var.d();
        this.e = o84Var.c();
        int size2 = o84Var.i().size();
        for (int i5 = 0; i5 < size2; i5++) {
            Object objL = ((tl5) o84Var.i().get(i5)).l();
            s74 s74Var = objL instanceof s74 ? (s74) objL : null;
            c84[] c84VarArr3 = this.a;
            if (s74Var == null) {
                c84 c84Var3 = c84VarArr3[i5];
                if (c84Var3 != null) {
                    c84Var3.c();
                }
                this.a[i5] = null;
            } else {
                c84 c84Var4 = c84VarArr3[i5];
                if (c84Var4 == null) {
                    c84Var4 = new c84(gr1Var, rg3Var, new nz2(16, this.h));
                    this.a[i5] = c84Var4;
                }
                c84Var4.d = s74Var.i0;
                c84Var4.e = s74Var.j0;
                c84Var4.f = s74Var.k0;
            }
        }
    }
}
