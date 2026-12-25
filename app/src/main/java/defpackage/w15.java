package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w15 extends my4 {
    public final my4 o;
    public boolean p;

    public w15(long j, hw6 hw6Var, z83 z83Var, z83 z83Var2, my4 my4Var) {
        super(j, hw6Var, z83Var, z83Var2);
        this.o = my4Var;
        my4Var.k();
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.my4
    public final y4a w() {
        w15 w15Var;
        my4 my4Var = this.o;
        if (my4Var.m || my4Var.c) {
            return new ew6(this);
        }
        iy4 iy4Var = this.h;
        long j = this.b;
        HashMap mapB = iy4Var != null ? iw6.b(my4Var.g(), this, this.o.d()) : null;
        Object obj = iw6.c;
        synchronized (obj) {
            try {
                iw6.c(this);
                if (iy4Var == null || iy4Var.d == 0) {
                    w15Var = this;
                    w15Var.a();
                } else {
                    w15Var = this;
                    y4a y4aVarZ = w15Var.z(this.o.g(), iy4Var, mapB, this.o.d());
                    if (!y4aVarZ.equals(fw6.a)) {
                        return y4aVarZ;
                    }
                    iy4 iy4VarX = w15Var.o.x();
                    if (iy4VarX != null) {
                        iy4VarX.j(iy4Var);
                    } else {
                        w15Var.o.B(iy4Var);
                        w15Var.h = null;
                    }
                }
                if (oz3.f(w15Var.o.g(), j) < 0) {
                    w15Var.o.v();
                }
                my4 my4Var2 = w15Var.o;
                my4Var2.r(my4Var2.d().c(j).b(w15Var.j));
                w15Var.o.A(j);
                my4 my4Var3 = w15Var.o;
                int i = w15Var.d;
                w15Var.d = -1;
                if (i >= 0) {
                    int[] iArr = my4Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    my4Var3.k = iArrCopyOf;
                } else {
                    my4Var3.getClass();
                }
                my4 my4Var4 = w15Var.o;
                hw6 hw6Var = w15Var.j;
                my4Var4.getClass();
                synchronized (obj) {
                    my4Var4.j = my4Var4.j.h(hw6Var);
                    my4 my4Var5 = w15Var.o;
                    int[] iArr2 = w15Var.k;
                    my4Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = my4Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        my4Var5.k = iArr2;
                    }
                }
                w15Var.m = true;
                if (!w15Var.p) {
                    w15Var.p = true;
                    w15Var.o.l();
                }
                return fw6.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
