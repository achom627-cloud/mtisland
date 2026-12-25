package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw5 {
    public static final ns1 a;

    static {
        new ns1(0.3f, 0.0f, 0.8f, 0.15f);
        a = new ns1(0.2f, 0.0f, 0.0f, 1.0f);
    }

    public static final void a(lu4 lu4Var, long j, float f, long j2, int i, float f2, ra3 ra3Var, final int i2) {
        ra3 ra3Var2;
        final lu4 lu4Var2;
        final long j3;
        final float f3;
        final long j4;
        final int i3;
        final float f4;
        long jE;
        long j5;
        lu4 lu4Var3;
        final float f5;
        final float f6;
        int i4;
        Object obj;
        final long j6;
        final long j7;
        final int i5;
        ra3Var.c0(333154241);
        int i6 = i2 | 222614;
        if (ra3Var.R(i6 & 1, (74899 & i6) != 74898)) {
            ra3Var.W();
            if ((i2 & 1) == 0 || ra3Var.A()) {
                jE = hg1.e(25, ra3Var);
                j5 = ef1.i;
                lu4Var3 = iu4.b;
                f5 = 4.0f;
                f6 = 4.0f;
                i4 = 1;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var;
                jE = j;
                f6 = f;
                j5 = j2;
                i4 = i;
                f5 = f2;
            }
            ra3Var.q();
            final a37 a37Var = new a37(((dc2) ra3Var.j(ol1.h)).C(f6), 0.0f, i4, 0, 26);
            lv3 lv3VarD = q5a.d(null, ra3Var, 1);
            int i7 = i4;
            final jv3 jv3VarA = q5a.a(lv3VarD, 0.0f, 1080.0f, u2a.b(u2a.f(6000, 0, nm2.d, 2), null, 0L, 6), null, ra3Var, 4536, 8);
            sn5 sn5Var = new sn5(17);
            q44 q44Var = new q44();
            sn5Var.n(q44Var);
            final jv3 jv3VarA2 = q5a.a(lv3VarD, 0.0f, 360.0f, u2a.b(new r44(q44Var), null, 0L, 6), null, ra3Var, 4536, 8);
            q44 q44Var2 = new q44();
            q44Var2.a = 6000;
            q44Var2.a(Float.valueOf(0.87f), 3000).b = a;
            q44Var2.a(Float.valueOf(0.1f), 6000);
            final jv3 jv3VarA3 = q5a.a(lv3VarD, 0.1f, 0.87f, u2a.b(new r44(q44Var2), null, 0L, 6), null, ra3Var, 4536, 8);
            ra3Var2 = ra3Var;
            lu4 lu4VarI = nt6.i(pk6.b(lu4Var3, true, new sn5(18)), 40.0f);
            boolean zF = ra3Var2.f(jv3VarA3) | ra3Var2.f(jv3VarA) | ra3Var2.f(jv3VarA2) | ra3Var2.e(j5) | ra3Var2.h(a37Var) | ra3Var2.e(jE);
            Object objO = ra3Var2.O();
            if (zF || objO == wk1.a) {
                j6 = jE;
                j7 = j5;
                i5 = i7;
                obj = new z83() { // from class: fw5
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        long j8 = j7;
                        a37 a37Var2 = a37Var;
                        long j9 = j6;
                        lj2 lj2Var = (lj2) obj2;
                        float fFloatValue = ((Number) jv3VarA3.getValue()).floatValue() * 360.0f;
                        int i8 = i5;
                        float f7 = f5;
                        if (i8 != 0 && Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) <= Float.intBitsToFloat((int) (lj2Var.d() >> 32))) {
                            f7 += f6;
                        }
                        float fF0 = (f7 / ((float) (((double) lj2Var.F0(Float.intBitsToFloat((int) (lj2Var.d() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) jv3VarA2.getValue()).floatValue() + ((Number) jv3VarA.getValue()).floatValue();
                        long jD0 = lj2Var.d0();
                        ic1 ic1VarJ = lj2Var.J();
                        long jY = ic1VarJ.y();
                        ic1VarJ.q().m();
                        try {
                            ((i36) ic1VarJ.V).R(fFloatValue2, jD0);
                            hw5.b(lj2Var, Math.min(fFloatValue, fF0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fF0) * 2.0f), j8, a37Var2);
                            hw5.b(lj2Var, 0.0f, fFloatValue, j9, a37Var2);
                            return mm7.a;
                        } finally {
                            uq1.r(ic1VarJ, jY);
                        }
                    }
                };
                ra3Var2.k0(obj);
            } else {
                j6 = jE;
                j7 = j5;
                obj = objO;
                i5 = i7;
            }
            naa.a(lu4VarI, (z83) obj, ra3Var2, 0);
            lu4Var2 = lu4Var3;
            i3 = i5;
            f4 = f5;
            f3 = f6;
            j4 = j7;
            j3 = j6;
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            lu4Var2 = lu4Var;
            j3 = j;
            f3 = f;
            j4 = j2;
            i3 = i;
            f4 = f2;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(j3, f3, j4, i3, f4, i2) { // from class: gw5
                public final /* synthetic */ long V;
                public final /* synthetic */ float W;
                public final /* synthetic */ long X;
                public final /* synthetic */ int Y;
                public final /* synthetic */ float Z;

                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(1);
                    hw5.a(this.U, this.V, this.W, this.X, this.Y, this.Z, (ra3) obj2, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(lj2 lj2Var, float f, float f2, long j, a37 a37Var) {
        float f3 = a37Var.a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - (2.0f * f3);
        lj2Var.I0(j, f, f2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), a37Var);
    }
}
