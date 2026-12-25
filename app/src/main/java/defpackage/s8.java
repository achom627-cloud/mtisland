package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s8 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ ll5 a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ o93 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s8(o93 o93Var, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.c0 = o93Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        o93 o93Var = this.c0;
        ll5 ll5Var = (ll5) obj;
        rp1 rp1Var = (rp1) obj3;
        switch (i) {
            case 0:
                s8 s8Var = new s8(o93Var, rp1Var, 0);
                s8Var.a0 = ll5Var;
                s8Var.b0 = obj2;
                return s8Var.x(mm7Var);
            default:
                s8 s8Var2 = new s8(o93Var, rp1Var, 1);
                s8Var2.a0 = ll5Var;
                s8Var2.b0 = obj2;
                return s8Var2.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        o93 o93Var = this.c0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                ll5 ll5Var = this.a0;
                Object obj2 = this.b0;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    if (!(obj2 instanceof be5)) {
                        return mm7Var;
                    }
                    Object obj3 = ll5Var.U;
                    this.a0 = ll5Var;
                    this.b0 = null;
                    this.Z = 1;
                    obj = o93Var.h(obj3, obj2, this);
                    if (obj != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                be5 be5Var = (be5) obj;
                if (be5Var == null) {
                    return mm7Var;
                }
                this.a0 = null;
                this.b0 = null;
                this.Z = 2;
                if (ll5Var.d(this, be5Var) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                ll5 ll5Var2 = this.a0;
                Object obj4 = this.b0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    Object obj5 = ll5Var2.U;
                    this.a0 = ll5Var2;
                    this.b0 = null;
                    this.Z = 1;
                    obj = o93Var.h(obj5, obj4, this);
                    if (obj != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                be5 be5Var2 = (be5) obj;
                if (be5Var2 == null) {
                    return mm7Var;
                }
                this.a0 = null;
                this.b0 = null;
                this.Z = 2;
                if (ll5Var2.d(this, be5Var2) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
        }
    }
}
