package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sd implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ sd(float f, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = f;
        this.W = obj;
        this.X = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc A[PHI: r0
      0x00cc: PHI (r0v15 float) = (r0v14 float), (r0v21 float) binds: [B:34:0x00e0, B:28:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        float fFloatValue;
        int i = this.U;
        float f = 0.0f;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.X;
        float f2 = this.V;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                ye yeVar = (ye) obj3;
                o40 o40Var = (o40) obj2;
                w64 w64Var = (w64) obj;
                w64Var.a();
                ic1 ic1Var = w64Var.U.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    i36 i36Var = (i36) ic1Var.V;
                    i36Var.U(f2, 0.0f);
                    i36Var.R(45.0f, 0L);
                    lj2.D0(w64Var, yeVar, 0L, 0.0f, o40Var, 0, 46);
                    return mm7Var;
                } finally {
                    uq1.r(ic1Var, jY);
                }
            case 1:
                rs1 rs1Var = (rs1) obj;
                rs1Var.getClass();
                return Float.valueOf(f58.f((hp0) obj3, (dc2) obj2, f2, rs1Var));
            case 2:
                lq5 lq5Var = (lq5) obj;
                sf1.a((pq5) obj3, f2, (oy4) obj2, Float.intBitsToFloat((int) (lq5Var.c >> 32)));
                lq5Var.a();
                return mm7Var;
            case 3:
                g26 g26Var = (g26) obj3;
                q94 q94Var = (q94) obj2;
                wl wlVar = (wl) obj;
                if (f2 > 0.0f) {
                    fFloatValue = ((Number) wlVar.e.getValue()).floatValue();
                    if (fFloatValue > f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                } else if (f2 < 0.0f) {
                    fFloatValue = ((Number) wlVar.e.getValue()).floatValue();
                    if (fFloatValue < f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                }
                float f3 = f - g26Var.U;
                if (f3 != q94Var.a(f3) || f != ((Number) wlVar.e.getValue()).floatValue()) {
                    wlVar.a();
                }
                g26Var.U += f3;
                return mm7Var;
            case 4:
                dt7 dt7Var = (dt7) obj3;
                z83 z83Var = (z83) obj2;
                float fI = ln4.i(((Float) obj).floatValue() * 100.0f) / 100.0f;
                if (fI != f2) {
                    dt7Var.d();
                    z83Var.n(Float.valueOf(fI));
                }
                return mm7Var;
            case 5:
                tl5 tl5Var = (tl5) obj3;
                sl5 sl5Var = (sl5) obj;
                lj ljVar = ((we7) obj2).m0;
                sl5.l(sl5Var, tl5Var, ljVar != null ? (int) ((Number) ljVar.e()).floatValue() : (int) f2, 0);
                return mm7Var;
            default:
                bo7 bo7Var = (bo7) obj3;
                z83 z83Var2 = (z83) obj2;
                long jLongValue = ((Long) obj).longValue();
                if (bo7Var.b == Long.MIN_VALUE) {
                    bo7Var.b = jLongValue;
                }
                float f4 = bo7Var.e;
                dm dmVar = new dm(f4);
                dm dmVar2 = bo7.f;
                long jB = f2 == 0.0f ? bo7Var.a.b(new dm(f4), dmVar2, bo7Var.c) : ln4.j((jLongValue - bo7Var.b) / f2);
                float f5 = ((dm) bo7Var.a.p(jB, dmVar, dmVar2, bo7Var.c)).a;
                bo7Var.c = (dm) bo7Var.a.l(jB, dmVar, dmVar2, bo7Var.c);
                bo7Var.b = jLongValue;
                float f6 = bo7Var.e - f5;
                bo7Var.e = f5;
                z83Var2.n(Float.valueOf(f6));
                return mm7Var;
        }
    }

    public /* synthetic */ sd(Object obj, float f, Object obj2, int i) {
        this.U = i;
        this.W = obj;
        this.V = f;
        this.X = obj2;
    }

    public /* synthetic */ sd(Object obj, Object obj2, float f, int i) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = f;
    }
}
