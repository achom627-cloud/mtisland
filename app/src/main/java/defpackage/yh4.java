package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yh4 extends e67 implements z83 {
    public final /* synthetic */ zh4 Y;
    public final /* synthetic */ ji4 Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ boolean c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh4(zh4 zh4Var, ji4 ji4Var, float f, int i, boolean z, rp1 rp1Var) {
        super(1, rp1Var);
        this.Y = zh4Var;
        this.Z = ji4Var;
        this.a0 = f;
        this.b0 = i;
        this.c0 = z;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        yh4 yh4Var = (yh4) u((rp1) obj);
        mm7 mm7Var = mm7.a;
        yh4Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new yh4(this.Y, this.Z, this.a0, this.b0, this.c0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        ji4 ji4Var = this.Z;
        zh4 zh4Var = this.Y;
        zh4Var.c0.setValue(ji4Var);
        zh4Var.m(this.a0);
        zh4Var.l(this.b0);
        zh4Var.U.setValue(Boolean.FALSE);
        if (this.c0) {
            zh4Var.f0.setValue(Long.MIN_VALUE);
        }
        return mm7.a;
    }
}
