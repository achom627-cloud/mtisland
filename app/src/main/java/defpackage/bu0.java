package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bu0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ rz5 e0;
    public final /* synthetic */ float[] f0;
    public final /* synthetic */ hi5 g0;
    public final /* synthetic */ Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu0(lj ljVar, ri5 ri5Var, oy4 oy4Var, float f, oy4 oy4Var2, rz5 rz5Var, float[] fArr, hi5 hi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.h0 = ri5Var;
        this.b0 = oy4Var;
        this.c0 = f;
        this.d0 = oy4Var2;
        this.e0 = rz5Var;
        this.f0 = fArr;
        this.g0 = hi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((bu0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.h0;
        switch (i) {
            case 0:
                float f = this.c0;
                hi5 hi5Var = this.g0;
                return new bu0(this.a0, (rl5) obj2, this.b0, this.d0, this.e0, this.f0, f, hi5Var, rp1Var);
            default:
                float[] fArr = this.f0;
                hi5 hi5Var2 = this.g0;
                return new bu0(this.a0, (ri5) obj2, this.b0, this.c0, this.d0, this.e0, fArr, hi5Var2, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.b0;
        lj ljVar = this.a0;
        hr1 hr1Var = hr1.U;
        Object obj2 = this.h0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                tw0 tw0VarO = a5a.o(new e5(8, oy4Var, (Object) ljVar, obj2));
                au0 au0Var = new au0((rl5) obj2, this.a0, this.b0, this.d0, this.e0, this.f0, this.c0, this.g0);
                this.Z = 1;
                return tw0VarO.a(au0Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                tw0 tw0VarO2 = a5a.o(new e5(9, oy4Var, (Object) ljVar, obj2));
                au0 au0Var2 = new au0((ri5) obj2, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
                this.Z = 1;
                return tw0VarO2.a(au0Var2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu0(lj ljVar, rl5 rl5Var, oy4 oy4Var, oy4 oy4Var2, rz5 rz5Var, float[] fArr, float f, hi5 hi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.h0 = rl5Var;
        this.b0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = rz5Var;
        this.f0 = fArr;
        this.c0 = f;
        this.g0 = hi5Var;
    }
}
