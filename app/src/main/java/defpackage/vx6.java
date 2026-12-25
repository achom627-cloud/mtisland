package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vx6 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ fy6 W;
    public final /* synthetic */ x83 X;

    public /* synthetic */ vx6(long j, x83 x83Var, fy6 fy6Var) {
        this.U = 1;
        this.V = j;
        this.W = fy6Var;
        this.X = x83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        switch (this.U) {
            case 0:
                oc0 oc0Var = (oc0) obj;
                oc0Var.getClass();
                float fB = oc0Var.b() * 3.0f;
                final float f = fB < 1.0f ? 1.0f : fB;
                final float fB2 = oc0Var.b() * 14.0f;
                final float fB3 = oc0Var.b() * 26.0f;
                final fy6 fy6Var = this.W;
                final x83 x83Var = this.X;
                final long j = this.V;
                return oc0Var.a(new z83() { // from class: xx6
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        w64 w64Var = (w64) obj2;
                        w64Var.getClass();
                        ay6.k(w64Var, fy6Var, x83Var, fB3, j, f, fB2);
                        w64Var.a();
                        return mm7.a;
                    }
                });
            case 1:
                oc0 oc0Var2 = (oc0) obj;
                oc0Var2.getClass();
                float fB4 = oc0Var2.b() * xu9.b(0.15f, 0.0f, 4.0f);
                float f2 = fB4 < 1.0f ? 1.0f : fB4;
                long j2 = this.V;
                long jP = ay6.p(0.1f, j2);
                long jP2 = ay6.p(0.75f, j2);
                float fB5 = xu9.b(0.0f, 0.0f, 1.0f);
                float fB6 = xu9.b(0.0f, 0.0f, 1.0f);
                float fB7 = xu9.b(0.0f, 0.0f, 1.0f);
                rq1 rq1Var = new rq1(0.0f, 0.0f);
                float f3 = 1.0f;
                float fB8 = xu9.b(0.9f, 0.0f, 2.0f);
                float fB9 = oc0Var2.b() * 2.0f;
                if (fB9 >= 1.0f) {
                    f3 = fB9;
                }
                return oc0Var2.a(new u45(8, this.W, this.X, new jw7(jP, jP2, f2, 0.8f, fB5, fB6, fB7, rq1Var, fB8, f3, ay6.p(0.6f, j2), xu9.b(0.03f, 0.005f, 0.2f), xu9.b(0.7f, 0.05f, 1.5f), ay6.p(0.1f, j2), oc0Var2.b() * 64.0f, ay6.p(0.6f, j2), oc0Var2.b() * 60.0f, ay6.p(0.75f, j2), oc0Var2.b() * 32.0f, 160, xu9.b(0.22f, 0.05f, 0.5f))));
            case 2:
                oc0 oc0Var3 = (oc0) obj;
                oc0Var3.getClass();
                float fB10 = xu9.b(0.54f, 0.0f, 1.0f);
                float fB11 = oc0Var3.b() * 2.0f * 2.0f;
                if (fB11 < 1.0f) {
                    fB11 = 1.0f;
                }
                return oc0Var3.a(new ht2(this.W, this.X, this.V, xu9.b(0.3f, 0.0f, 1.0f), oc0Var3.b() * 224.0f, new um2(fB10, fB11, oc0Var3.b() * 168.0f)));
            default:
                oc0 oc0Var4 = (oc0) obj;
                oc0Var4.getClass();
                final float fB12 = oc0Var4.b() * 22.0f;
                final float fB13 = oc0Var4.b() * 44.0f;
                final float fB14 = oc0Var4.b() * 1.5f;
                float fB15 = oc0Var4.b() * 2.0f * 2.0f;
                final um2 um2Var = new um2(0.6f, fB15 >= 1.0f ? fB15 : 1.0f, fB13);
                final fy6 fy6Var2 = this.W;
                final x83 x83Var2 = this.X;
                final long j3 = this.V;
                return oc0Var4.a(new z83() { // from class: wx6
                    @Override // defpackage.z83
                    public final Object n(Object obj2) throws Throwable {
                        w64 w64Var = (w64) obj2;
                        w64Var.getClass();
                        ay6.i(w64Var, fy6Var2, x83Var2, j3, fB13, fB12, fB14, um2Var);
                        w64Var.a();
                        return mm7.a;
                    }
                });
        }
    }

    public /* synthetic */ vx6(fy6 fy6Var, x83 x83Var, long j, int i) {
        this.U = i;
        this.W = fy6Var;
        this.X = x83Var;
        this.V = j;
    }
}
