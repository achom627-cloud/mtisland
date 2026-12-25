package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tm9 implements g11, wq1, mv, t76, xt7, tr2, ks, ms, y35, em5, oc8, zi1, wh7 {
    public static tm9 V;
    public static final tm9 W = new tm9(1);
    public static final tm9 X = new tm9(2);
    public static final /* synthetic */ tm9 Y = new tm9(3);
    public static final tm9 Z = new tm9(4);
    public static final tm9 a0 = new tm9(5);
    public static final tm9 b0 = new tm9(6);
    public static final tm9 c0 = new tm9(7);
    public static final tm9 d0 = new tm9(8);
    public static final /* synthetic */ tm9 e0 = new tm9(28);
    public final /* synthetic */ int U;

    public /* synthetic */ tm9(int i) {
        this.U = i;
    }

    public static synchronized void l() {
        if (V == null) {
            V = new tm9(0);
        }
    }

    @Override // defpackage.y35
    public boolean a(ku4 ku4Var) {
        return false;
    }

    @Override // defpackage.wh7, defpackage.v93
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.ks, defpackage.ms
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.y35
    public int c() {
        return 8;
    }

    @Override // defpackage.mv
    public int d() {
        return 2;
    }

    @Override // defpackage.y35
    public boolean e(ku4 ku4Var) {
        return wr9.h(p1a.b(x99.h(ku4Var), false));
    }

    @Override // defpackage.y35
    public void f(u64 u64Var, long j, jk3 jk3Var, int i, boolean z) {
        gb gbVar = u64Var.z0;
        z35 z35Var = (z35) gbVar.e;
        i35 i35Var = z35.P0;
        ((z35) gbVar.e).l1(z35.V0, z35Var.c1(j), jk3Var, 1, z);
    }

    @Override // defpackage.xt7
    public x83 g(c0 c0Var) {
        wt7 wt7Var = new wt7(c0Var, 0);
        c0Var.addOnAttachStateChangeListener(wt7Var);
        return new ga5(29, c0Var, wt7Var);
    }

    @Override // defpackage.y35
    public boolean h(jk3 jk3Var, u64 u64Var) {
        return false;
    }

    @Override // defpackage.y35
    public boolean i(u64 u64Var) {
        nk6 nk6VarW = u64Var.w();
        boolean z = false;
        if (nk6VarW != null && nk6VarW.X) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.zi1
    public Object j(d66 d66Var) {
        synchronized (e6a.class) {
            n4a n4aVar = new n4a();
            synchronized (e6a.class) {
                try {
                    if (e6a.a == null) {
                        e6a.a = new e68(2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new z09(0);
        }
        return new z09(0);
    }

    @Override // defpackage.ks
    public void k(dc2 dc2Var, int i, int[] iArr, d64 d64Var, int[] iArr2) {
        if (d64Var == d64.U) {
            i18.b(i, iArr, iArr2, false);
        } else {
            i18.b(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.ms
    public void m(dc2 dc2Var, int i, int[] iArr, int[] iArr2) {
        i18.b(i, iArr, iArr2, false);
    }

    @Override // defpackage.tr2
    public void o(xr2 xr2Var) {
        String str = xr2Var.a;
        int i = xr2Var.d;
        int length = str.length();
        int i2 = i;
        while (i2 < length && l3a.d(str.charAt(i2))) {
            i2++;
        }
        if (i2 - i >= 2) {
            char cCharAt = str.charAt(xr2Var.d);
            char cCharAt2 = str.charAt(xr2Var.d + 1);
            if (l3a.d(cCharAt) && l3a.d(cCharAt2)) {
                xr2Var.d((char) ((cCharAt2 - '0') + ((cCharAt - '0') * 10) + 130));
                xr2Var.d += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + cCharAt + cCharAt2);
            }
        }
        char cA = xr2Var.a();
        int iH = l3a.h(str, xr2Var.d, 0);
        if (iH == 0) {
            if (!l3a.e(cA)) {
                xr2Var.d((char) (cA + 1));
                xr2Var.d++;
                return;
            } else {
                xr2Var.d((char) 235);
                xr2Var.d((char) (cA - 127));
                xr2Var.d++;
                return;
            }
        }
        if (iH == 1) {
            xr2Var.d((char) 230);
            xr2Var.e = 1;
            return;
        }
        if (iH == 2) {
            xr2Var.d((char) 239);
            xr2Var.e = 2;
            return;
        }
        if (iH == 3) {
            xr2Var.d((char) 238);
            xr2Var.e = 3;
        } else if (iH == 4) {
            xr2Var.d((char) 240);
            xr2Var.e = 4;
        } else if (iH != 5) {
            ev2.r(kq5.n("Illegal mode: ", iH));
        } else {
            xr2Var.d((char) 231);
            xr2Var.e = 5;
        }
    }

    public String toString() {
        switch (this.U) {
            case 10:
                return "Arrangement#Center";
            default:
                return super.toString();
        }
    }
}
