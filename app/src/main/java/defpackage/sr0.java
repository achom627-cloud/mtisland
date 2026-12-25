package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sr0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ ji4 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ zh4 c0;
    public final /* synthetic */ float d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr0(ji4 ji4Var, boolean z, boolean z2, zh4 zh4Var, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ji4Var;
        this.a0 = z;
        this.b0 = z2;
        this.c0 = zh4Var;
        this.d0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((sr0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new sr0(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b A[RETURN] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ji4 ji4Var = this.Z;
        if (ji4Var != null) {
            boolean z = this.a0;
            float f = this.d0;
            zh4 zh4Var = this.c0;
            hr1 hr1Var = hr1.U;
            if (!z || (this.b0 && zh4Var.g() == null)) {
                this.Y = 2;
                if (i18.e(zh4Var, ji4Var, f, this, 12) == hr1Var) {
                    return hr1Var;
                }
            } else {
                hi4 hi4Var = new hi4(f);
                this.Y = 1;
                if (i18.a(this.c0, ji4Var, 0.0f, hi4Var, 0.0f, null, this, 2014) == hr1Var) {
                    return hr1Var;
                }
            }
        }
        return mm7Var;
    }
}
