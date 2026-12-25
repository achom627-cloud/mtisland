package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fk extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.V = i;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        lj2 lj2Var;
        py5 py5Var;
        float f;
        int i;
        int i2;
        int i3;
        int i4 = this.V;
        boolean z = true;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        Object obj4 = this.W;
        switch (i4) {
            case 0:
                return new ek(0, (tw6) obj4, obj3, (sk) obj2);
            case 1:
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                lb0 lb0Var = (lb0) obj4;
                if (lb0Var != null) {
                    int i5 = lb0Var.b;
                    gg2 gg2Var = (gg2) obj3;
                    py5 py5Var2 = (py5) obj2;
                    float fE = ht6.e(lj2Var2.d()) / i5;
                    int i6 = 0;
                    while (i6 < i5) {
                        int i7 = lb0Var.c;
                        int i8 = 0;
                        while (i8 < i7) {
                            if (lb0Var.a(i6, i8) != z || ((i6 < 7 && i8 < 7) || ((i6 < 7 && i8 > i5 - 8) || (i6 > i5 - 8 && i8 < 7)))) {
                                py5 py5Var3 = py5Var2;
                                lj2Var = lj2Var2;
                                py5Var = py5Var3;
                                f = fE;
                                i = i6;
                                i2 = i7;
                                i3 = i8;
                            } else {
                                int iOrdinal = gg2Var.ordinal();
                                if (iOrdinal == 0) {
                                    py5 py5Var4 = py5Var2;
                                    lj2Var = lj2Var2;
                                    py5Var = py5Var4;
                                    f = fE;
                                    i = i6;
                                    i2 = i7;
                                    i3 = i8;
                                    float f2 = f / 2.0f;
                                    lj2.x(lj2Var, py5Var.b, f2, d79.a((i * f) + f2, (i3 * f) + f2), null, 0, 120);
                                } else if (iOrdinal != z) {
                                    py5 py5Var5 = py5Var2;
                                    lj2Var = lj2Var2;
                                    py5Var = py5Var5;
                                    f = fE;
                                    i = i6;
                                    i2 = i7;
                                    i3 = i8;
                                } else {
                                    f = fE;
                                    i2 = i7;
                                    py5 py5Var6 = py5Var2;
                                    lj2Var = lj2Var2;
                                    py5Var = py5Var6;
                                    i = i6;
                                    i3 = i8;
                                    lj2.x0(lj2Var, py5Var2.b, d79.a(i6 * fE, i8 * fE), e4a.b(fE, fE), 0.0f, null, 0, 120);
                                }
                            }
                            i8 = i3 + 1;
                            lj2 lj2Var3 = lj2Var;
                            py5Var2 = py5Var;
                            lj2Var2 = lj2Var3;
                            i6 = i;
                            fE = f;
                            i7 = i2;
                            z = true;
                        }
                        i6++;
                        py5Var2 = py5Var2;
                        lj2Var2 = lj2Var2;
                        z = true;
                    }
                    py5 py5Var7 = py5Var2;
                    lj2 lj2Var4 = lj2Var2;
                    float f3 = fE;
                    gg2Var.getClass();
                    vy9.a(lj2Var4, f3, d79.a(0.0f, 0.0f), py5Var7, gg2Var);
                    float f4 = 7.0f * f3;
                    vy9.a(lj2Var4, f3, d79.a(ht6.e(lj2Var4.d()) - f4, 0.0f), py5Var7, gg2Var);
                    vy9.a(lj2Var4, f3, d79.a(0.0f, ht6.e(lj2Var4.d()) - f4), py5Var7, gg2Var);
                }
                return mm7.a;
            default:
                a46 a46Var = (a46) obj;
                a46Var.getClass();
                long jA = a46Var.a();
                b46 b46Var = (b46) obj4;
                return Boolean.valueOf(((Boolean) b46Var.i.k((x16) obj3, nv9.c(d79.a((float) ((int) (jA >> 32)), (float) ((int) (jA & 4294967295L))), m6a.f(a46Var.b())))).booleanValue() && b46Var.r.contains(a46Var.a.k) && ((Boolean) ((z83) obj2).n(a46Var)).booleanValue());
        }
    }
}
