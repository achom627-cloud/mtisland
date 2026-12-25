package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yu0 extends e67 implements p93 {
    public /* synthetic */ boolean Y;
    public /* synthetic */ String Z;
    public /* synthetic */ Set a0;

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        yu0 yu0Var = new yu0(4, (rp1) obj4);
        yu0Var.Y = zBooleanValue;
        yu0Var.Z = (String) obj2;
        yu0Var.a0 = (Set) obj3;
        return yu0Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean z = this.Y;
        String str = this.Z;
        Set set = this.a0;
        fy9.e(obj);
        return Boolean.valueOf(z && !set.contains(str));
    }
}
