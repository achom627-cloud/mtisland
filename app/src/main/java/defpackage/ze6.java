package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ze6 implements lf6 {
    public static final e26 k = new e26(4, new fb6(19, 0), new jb6(24));
    public final gi5 a;
    public float g;
    public final mc2 i;
    public final mc2 j;
    public final gi5 b = new gi5(0);
    public final gi5 c = new gi5(0);
    public final ji5 d = a5a.k(Boolean.FALSE);
    public final nx4 e = new nx4();
    public final gi5 f = new gi5(Integer.MAX_VALUE);
    public final ha2 h = new ha2(new wv5(15, this));

    public ze6(int i) {
        this.a = new gi5(i);
        final int i2 = 0;
        this.i = a5a.e(new x83(this) { // from class: ye6
            public final /* synthetic */ ze6 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                ze6 ze6Var = this.V;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(ze6Var.a.a() < ze6Var.f.a());
                    default:
                        return Boolean.valueOf(ze6Var.a.a() > 0);
                }
            }
        });
        final int i3 = 1;
        this.j = a5a.e(new x83(this) { // from class: ye6
            public final /* synthetic */ ze6 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                ze6 ze6Var = this.V;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(ze6Var.a.a() < ze6Var.f.a());
                    default:
                        return Boolean.valueOf(ze6Var.a.a() > 0);
                }
            }
        });
    }

    @Override // defpackage.lf6
    public final boolean a() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final boolean b() {
        return this.h.b();
    }

    @Override // defpackage.lf6
    public final boolean c() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final Object d(vy4 vy4Var, n93 n93Var, sp1 sp1Var) {
        Object objD = this.h.d(vy4Var, n93Var, sp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    @Override // defpackage.lf6
    public final float e(float f) {
        return this.h.e(f);
    }
}
