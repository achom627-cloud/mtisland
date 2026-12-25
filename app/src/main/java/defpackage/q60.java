package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q60 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ Object W;

    public /* synthetic */ q60(float f, Object obj, int i) {
        this.U = i;
        this.V = f;
        this.W = obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        boolean z;
        int i = this.U;
        boolean z2 = false;
        mm7 mm7Var = mm7.a;
        float f = this.V;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                float fI = ((fi5) ((sq6) obj2).e.i).i();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L));
                if (!Float.isNaN(fI) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                    v66Var.r(z6a.c(v66Var, f));
                    v66Var.s(z6a.d(v66Var, f));
                    v66Var.D(hz4.b(0.5f, (fI + fIntBitsToFloat) / fIntBitsToFloat));
                }
                return mm7Var;
            case 1:
                gp0 gp0Var = (gp0) obj;
                gp0Var.getClass();
                int iOrdinal = ((lp0) obj2).ordinal();
                float f2 = this.V;
                if (iOrdinal == 0) {
                    return gp0.a(gp0Var, 0L, false, f2, false, 0.0f, 0L, false, 0.0f, false, 0L, false, 0.0f, null, false, false, false, false, false, 262139);
                }
                if (iOrdinal == 1) {
                    return gp0.a(gp0Var, 0L, false, 0.0f, false, 0.0f, 0L, false, f2, false, 0L, false, 0.0f, null, false, false, false, false, false, 262015);
                }
                if (iOrdinal == 2) {
                    return gp0.a(gp0Var, 0L, false, 0.0f, false, 0.0f, 0L, false, 0.0f, false, 0L, false, f2, null, false, false, false, false, false, 260095);
                }
                ev2.m();
                return null;
            case 2:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.j(zk6Var, new bw5(f / 360.0f, new be1(0.0f, 1.0f), 0));
                xk6.i(zk6Var, new sh((oy4) obj2, 9));
                return mm7Var;
            case 3:
                f26 f26Var = (f26) obj2;
                wi2 wi2Var = (wi2) obj;
                boolean zD = oz3.d(wi2Var.z0(), "waiting");
                if (wi2Var.l() == null) {
                    z = false;
                } else {
                    vd5 vd5VarL = wi2Var.l();
                    vd5VarL.getClass();
                    xi2 xi2Var = dj2.a;
                    if (vd5VarL != vd5.V ? f <= 30.0f || f > 90.0f : f > 30.0f) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (f26Var.U || (zD && z)) {
                    z2 = true;
                }
                f26Var.U = z2;
                return Boolean.valueOf(!z2);
            case 4:
                sl5 sl5Var = (sl5) obj;
                sl5Var.getClass();
                sl5.s(sl5Var, (tl5) obj2, 0, 0, new r60(6, f), 4);
                return mm7Var;
            case 5:
                vd6 vd6Var = (vd6) obj;
                vd6Var.getClass();
                ((be6) obj2).getClass();
                return Float.valueOf(Math.abs((vd6Var.c / vd6Var.d) - f));
            default:
                fi7 fi7Var = (fi7) obj2;
                long jLongValue = ((Long) obj).longValue();
                boolean zH = fi7Var.h();
                hi5 hi5Var = fi7Var.h;
                if (!zH) {
                    if (hi5Var.i() == Long.MIN_VALUE) {
                        hi5Var.j(jLongValue);
                        ((ji5) fi7Var.a.b).setValue(Boolean.TRUE);
                    }
                    long jI = jLongValue - hi5Var.i();
                    if (f != 0.0f) {
                        jI = ln4.j(jI / ((double) f));
                    }
                    fi7Var.o(jI);
                    fi7Var.i(jI, f == 0.0f);
                }
                return mm7Var;
        }
    }

    public /* synthetic */ q60(Object obj, float f, int i) {
        this.U = i;
        this.W = obj;
        this.V = f;
    }
}
