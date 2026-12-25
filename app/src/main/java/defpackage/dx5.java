package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dx5 {
    public final za4 a;

    public dx5(x83 x83Var) {
        this.a = new za4(x83Var);
    }

    public abstract gx5 a(Object obj);

    public hr7 b() {
        return this.a;
    }

    public final gx5 c(z83 z83Var) {
        return new gx5(this, null, false, null, z83Var, false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r4
      0x0034: PHI (r4v2 hr7) = (r4v6 hr7), (r4v7 hr7) binds: [B:21:0x0040, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final hr7 d(gx5 gx5Var, hr7 hr7Var) {
        hr7 hr7Var2;
        hr7 hr7Var3 = null;
        hr7Var3 = null;
        hr7Var3 = null;
        hr7Var3 = null;
        hr7Var3 = null;
        hr7Var3 = null;
        if (hr7Var instanceof bm2) {
            if (gx5Var.e) {
                bm2 bm2Var = (bm2) hr7Var;
                bm2Var.a.setValue(gx5Var.a());
                hr7Var3 = bm2Var;
            }
        } else if (hr7Var instanceof j07) {
            if ((gx5Var.b || gx5Var.f != null) && !gx5Var.e) {
                j07 j07Var = (j07) hr7Var;
                boolean zD = oz3.d(gx5Var.a(), j07Var.a);
                hr7Var2 = j07Var;
                if (zD) {
                    hr7Var3 = hr7Var2;
                }
            }
        } else if (hr7Var instanceof rl1) {
            z83 z83Var = gx5Var.d;
            rl1 rl1Var = (rl1) hr7Var;
            z83 z83Var2 = rl1Var.a;
            hr7Var2 = rl1Var;
            if (z83Var == z83Var2) {
                hr7Var3 = hr7Var2;
            }
        }
        if (hr7Var3 != null) {
            return hr7Var3;
        }
        if (!gx5Var.e) {
            z83 z83Var3 = gx5Var.d;
            return z83Var3 != null ? new rl1(z83Var3) : new j07(gx5Var.a());
        }
        Object obj = gx5Var.f;
        pw6 pw6Var = gx5Var.c;
        if (pw6Var == null) {
            pw6Var = z09.b0;
        }
        return new bm2(new ji5(obj, pw6Var));
    }
}
