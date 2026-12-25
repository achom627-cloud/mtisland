package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ga extends e67 implements o93 {
    public /* synthetic */ gr1 Y;
    public /* synthetic */ float Z;
    public final /* synthetic */ fb a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(fb fbVar, rp1 rp1Var) {
        super(3, rp1Var);
        this.a0 = fbVar;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        ga gaVar = new ga(this.a0, (rp1) obj3);
        gaVar.Y = (gr1) obj;
        gaVar.Z = fFloatValue;
        mm7 mm7Var = mm7.a;
        gaVar.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        t7a.e(this.Y, null, null, new fa(this.a0, this.Z, null, 0), 3);
        return mm7.a;
    }
}
