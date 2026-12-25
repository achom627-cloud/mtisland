package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a7a {
    public static kt3 a;

    public static final void a(final d70 d70Var, lu4 lu4Var, boolean z, mo6 mo6Var, final float f, final long j, long j2, long j3, final ij1 ij1Var, ra3 ra3Var, final int i) {
        final lu4 lu4Var2;
        final boolean z2;
        final mo6 mo6Var2;
        final long j4;
        final long j5;
        mo6 mo6Var3;
        long j6;
        lu4 lu4Var3;
        long j7;
        boolean z3;
        ra3Var.c0(286806102);
        int i2 = i | (ra3Var.h(d70Var) ? 4 : 2) | 4720048;
        if (ra3Var.R(i2 & 1, (38347923 & i2) != 38347922)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                s86 s86Var = ((up6) ra3Var.j(wp6.a)).c;
                long jA = qg1.a(j, ra3Var);
                lj7 lj7Var = mt4.a;
                long jB = ef1.b(0.32f, ((ef1) ((og1) ra3Var.j(qg1.a)).k.getValue()).a);
                mo6Var3 = s86Var;
                j6 = jA;
                lu4Var3 = iu4.b;
                j7 = jB;
                z3 = true;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var;
                z3 = z;
                mo6Var3 = mo6Var;
                j6 = j2;
                j7 = j3;
            }
            ra3Var.q();
            wb9.a(d70Var.e, lu4Var3, d70Var.c, z3, mo6Var3, f, j, j6, j7, ij1Var, ra3Var, 807079472);
            lu4Var2 = lu4Var3;
            z2 = z3;
            mo6Var2 = mo6Var3;
            j4 = j6;
            j5 = j7;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            z2 = z;
            mo6Var2 = mo6Var;
            j4 = j2;
            j5 = j3;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(lu4Var2, z2, mo6Var2, f, j, j4, j5, ij1Var, i) { // from class: m60
                public final /* synthetic */ lu4 V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ mo6 X;
                public final /* synthetic */ float Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ long a0;
                public final /* synthetic */ long b0;
                public final /* synthetic */ ij1 c0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(100884489);
                    a7a.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final Class b(pb1 pb1Var) {
        pb1Var.getClass();
        Class clsB = pb1Var.b();
        clsB.getClass();
        return clsB;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class c(pb1 pb1Var) {
        pb1Var.getClass();
        Class clsB = pb1Var.b();
        if (clsB.isPrimitive()) {
            String name = clsB.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsB;
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SubdirectoryArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(18.29f, 15.71f, -4.58f, 4.58f);
        bj5VarW.e(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0.0f);
        bj5VarW.e(-0.39f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
        bj5VarW.h(15.17f, 16.0f);
        bj5VarW.f(5.0f);
        bj5VarW.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarW.n(5.0f);
        bj5VarW.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarW.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarW.o(9.0f);
        bj5VarW.g(9.17f);
        bj5VarW.i(-2.88f, -2.87f);
        bj5VarW.e(-0.39f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
        bj5VarW.e(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0.0f);
        bj5VarW.i(4.58f, 4.58f);
        bj5VarW.e(0.39f, 0.39f, 0.39f, 1.03f, 0.0f, 1.42f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
