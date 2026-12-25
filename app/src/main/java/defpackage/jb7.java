package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jb7 implements lf6 {
    public final /* synthetic */ lf6 a;
    public final mc2 b;
    public final mc2 c;

    public jb7(lf6 lf6Var, final kb7 kb7Var) {
        this.a = lf6Var;
        final int i = 0;
        this.b = a5a.e(new x83() { // from class: ib7
            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                kb7 kb7Var2 = kb7Var;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(kb7Var2.a.i() < kb7Var2.b.i());
                    default:
                        return Boolean.valueOf(kb7Var2.a.i() > 0.0f);
                }
            }
        });
        final int i2 = 1;
        this.c = a5a.e(new x83() { // from class: ib7
            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                kb7 kb7Var2 = kb7Var;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(kb7Var2.a.i() < kb7Var2.b.i());
                    default:
                        return Boolean.valueOf(kb7Var2.a.i() > 0.0f);
                }
            }
        });
    }

    @Override // defpackage.lf6
    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.lf6
    public final boolean c() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final Object d(vy4 vy4Var, n93 n93Var, sp1 sp1Var) {
        return this.a.d(vy4Var, n93Var, sp1Var);
    }

    @Override // defpackage.lf6
    public final float e(float f) {
        return this.a.e(f);
    }
}
