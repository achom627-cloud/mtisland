package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sy0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public /* synthetic */ Object Z;
    public final /* synthetic */ ed0 a0;
    public final /* synthetic */ an0 b0;
    public final /* synthetic */ bn0 c0;
    public final /* synthetic */ xy6 d0;
    public final /* synthetic */ xy6 e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ xy6 h0;
    public final /* synthetic */ xy6 i0;
    public final /* synthetic */ xy6 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy0(ed0 ed0Var, an0 an0Var, bn0 bn0Var, xy6 xy6Var, xy6 xy6Var2, float f, float f2, xy6 xy6Var3, xy6 xy6Var4, xy6 xy6Var5, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ed0Var;
        this.b0 = an0Var;
        this.c0 = bn0Var;
        this.d0 = xy6Var;
        this.e0 = xy6Var2;
        this.f0 = f;
        this.g0 = f2;
        this.h0 = xy6Var3;
        this.i0 = xy6Var4;
        this.j0 = xy6Var5;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((sy0) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                ((sy0) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                sy0 sy0Var = new sy0(this.b0, this.d0, this.c0, this.e0, this.f0, this.h0, this.g0, this.i0, this.j0, this.a0, rp1Var);
                sy0Var.Z = obj;
                return sy0Var;
            default:
                sy0 sy0Var2 = new sy0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var);
                sy0Var2.Z = obj;
                return sy0Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        xy6 xy6Var = this.d0;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.Z;
                fy9.e(obj);
                an0 an0Var = this.b0;
                t7a.e(gr1Var, null, null, new ny0(an0Var, xy6Var, null, 1), 3);
                an0 an0Var2 = this.b0;
                bn0 bn0Var = this.c0;
                xy6 xy6Var2 = this.e0;
                t7a.e(gr1Var, null, null, new gy0(an0Var2, bn0Var, xy6Var2, this.f0, null, 2), 3);
                an0 an0Var3 = this.b0;
                bn0 bn0Var2 = this.c0;
                xy6 xy6Var3 = this.h0;
                t7a.e(gr1Var, null, null, new gy0(an0Var3, bn0Var2, xy6Var3, this.g0, null, 3), 3);
                t7a.e(gr1Var, null, null, new gy0(this.b0, this.c0, xy6Var3, this.g0, null, 4), 3);
                float f = this.g0;
                an0 an0Var4 = this.b0;
                bn0 bn0Var3 = this.c0;
                xy6 xy6Var4 = this.i0;
                xy6 xy6Var5 = this.j0;
                t7a.e(gr1Var, null, null, new ry0(f, gr1Var, an0Var4, bn0Var3, xy6Var4, xy6Var2, xy6Var5, (rp1) null), 3);
                t7a.e(gr1Var, null, null, new ny0(an0Var, xy6Var5, null, 2), 3);
                bn0 bn0Var4 = this.c0;
                t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var4, xy6Var5, null, 15), 3);
                t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var4, xy6Var5, null, 16), 3);
                return t7a.e(gr1Var, null, null, new cy0(this.a0, this.b0, this.c0, xy6Var5, null, 2), 3);
            default:
                gr1 gr1Var2 = (gr1) this.Z;
                fy9.e(obj);
                an0 an0Var5 = this.b0;
                bn0 bn0Var5 = this.c0;
                xy6 xy6Var6 = this.e0;
                t7a.e(gr1Var2, null, null, new lz0(an0Var5, bn0Var5, xy6Var6, this.f0, this.g0, null, 0), 3);
                t7a.e(gr1Var2, null, null, new lz0(this.b0, this.c0, xy6Var6, this.f0, this.g0, null, 1), 3);
                t7a.e(gr1Var2, null, null, new lz0(this.b0, this.c0, this.h0, this.f0, this.g0, null, 2), 3);
                xy6 xy6Var7 = this.i0;
                an0 an0Var6 = this.b0;
                bn0 bn0Var6 = this.c0;
                t7a.e(gr1Var2, null, null, new oo0(an0Var6, bn0Var6, xy6Var7, null, 22), 3);
                t7a.e(gr1Var2, null, null, new ny0(an0Var6, this.j0, null, 5), 3);
                t7a.e(gr1Var2, null, null, new ny0(an0Var6, xy6Var, null, 6), 3);
                qz0.a(gr1Var2, this.a0, an0Var6, bn0Var6, xy6Var);
                return mm7.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy0(an0 an0Var, xy6 xy6Var, bn0 bn0Var, xy6 xy6Var2, float f, xy6 xy6Var3, float f2, xy6 xy6Var4, xy6 xy6Var5, ed0 ed0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = an0Var;
        this.d0 = xy6Var;
        this.c0 = bn0Var;
        this.e0 = xy6Var2;
        this.f0 = f;
        this.h0 = xy6Var3;
        this.g0 = f2;
        this.i0 = xy6Var4;
        this.j0 = xy6Var5;
        this.a0 = ed0Var;
    }
}
