package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kv3 extends e67 implements n93 {
    public /* synthetic */ float Y;

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((kv3) v((rp1) obj2, Float.valueOf(((Number) obj).floatValue()))).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        kv3 kv3Var = new kv3(2, rp1Var);
        kv3Var.Y = ((Number) obj).floatValue();
        return kv3Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        return Boolean.valueOf(this.Y > 0.0f);
    }
}
