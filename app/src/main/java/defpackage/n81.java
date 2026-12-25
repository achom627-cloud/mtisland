package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n81 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ ed0 Z;
    public final /* synthetic */ gi5 a0;
    public final /* synthetic */ fi5 b0;
    public final /* synthetic */ fi5 c0;
    public final /* synthetic */ fi5 d0;
    public final /* synthetic */ fi5 e0;
    public final /* synthetic */ fi5 f0;
    public final /* synthetic */ fi5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n81(ed0 ed0Var, gi5 gi5Var, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, fi5 fi5Var4, fi5 fi5Var5, fi5 fi5Var6, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ed0Var;
        this.a0 = gi5Var;
        this.b0 = fi5Var;
        this.c0 = fi5Var2;
        this.d0 = fi5Var3;
        this.e0 = fi5Var4;
        this.f0 = fi5Var5;
        this.g0 = fi5Var6;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        n81 n81Var = (n81) v((rp1) obj2, (ie3) obj);
        mm7 mm7Var = mm7.a;
        n81Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        n81 n81Var = new n81(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, rp1Var);
        n81Var.Y = obj;
        return n81Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        ie3 ie3Var = (ie3) this.Y;
        fy9.e(obj);
        mm7 mm7Var = mm7.a;
        if (ie3Var == null) {
            return mm7Var;
        }
        ed0 ed0Var = this.Z;
        ed0Var.a(ie3Var);
        ed0Var.b(0.0f);
        this.a0.i(ie3Var.b.l);
        float f = ed0Var.k.e;
        fi5 fi5Var = this.b0;
        fi5Var.k(f);
        float f2 = ed0Var.k.f;
        fi5 fi5Var2 = this.c0;
        fi5Var2.k(f2);
        float f3 = ed0Var.k.i;
        fi5 fi5Var3 = this.d0;
        fi5Var3.k(f3);
        float f4 = ed0Var.k.j;
        fi5 fi5Var4 = this.e0;
        fi5Var4.k(f4);
        float f5 = ed0Var.k.g;
        fi5 fi5Var5 = this.f0;
        fi5Var5.k(f5);
        float f6 = ed0Var.k.b;
        fi5 fi5Var6 = this.g0;
        fi5Var6.k(f6);
        fi5Var.k(ed0Var.k.e);
        fi5Var2.k(ed0Var.k.f);
        fi5Var3.k(ed0Var.k.i);
        fi5Var4.k(ed0Var.k.j);
        fi5Var5.k(ed0Var.k.g);
        fi5Var6.k(ed0Var.k.b);
        return mm7Var;
    }
}
