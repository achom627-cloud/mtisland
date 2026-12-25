package defpackage;

import java.io.Serializable;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mx0 extends e67 implements r93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ boolean a0;
    public /* synthetic */ Object b0;
    public /* synthetic */ Object c0;
    public /* synthetic */ Serializable d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mx0(int i, rp1 rp1Var) {
        super(6, rp1Var);
        this.Y = i;
    }

    @Override // defpackage.r93
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                mx0 mx0Var = new mx0(0, (rp1) obj6);
                mx0Var.Z = zBooleanValue;
                mx0Var.b0 = (fs4) obj2;
                mx0Var.c0 = (String) obj3;
                mx0Var.a0 = zBooleanValue2;
                mx0Var.d0 = (ch5) obj5;
                return mx0Var.x(mm7Var);
            default:
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                mx0 mx0Var2 = new mx0(1, (rp1) obj6);
                mx0Var2.b0 = (a17) obj;
                mx0Var2.c0 = (zz0) obj2;
                mx0Var2.d0 = (er6) obj3;
                mx0Var2.Z = zBooleanValue3;
                mx0Var2.a0 = zBooleanValue4;
                return mx0Var2.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        l07 l07Var;
        switch (this.Y) {
            case 0:
                boolean z = this.Z;
                fs4 fs4Var = (fs4) this.b0;
                String str = (String) this.c0;
                boolean z2 = this.a0;
                ch5 ch5Var = (ch5) this.d0;
                fy9.e(obj);
                return xl4.e(new ch5(x31.g0, new fs4(z, null, null, null, null, false, 62)), new ch5(x31.h0, fs4Var), new ch5(x31.Y, new fs4(z2, str, null, null, null, false, 60)), new ch5(x31.b0, new fs4(false, null, null, (String) ch5Var.U, (String) ch5Var.V, false, 39)));
            default:
                a17 a17Var = (a17) this.b0;
                zz0 zz0Var = (zz0) this.c0;
                er6 er6Var = (er6) this.d0;
                boolean z3 = this.Z;
                boolean z4 = this.a0;
                fy9.e(obj);
                if (er6Var != er6.X) {
                    return null;
                }
                if (!z3) {
                    return new ch5(qr2.U, Boolean.FALSE);
                }
                a17Var.getClass();
                zz0Var.getClass();
                if (zz0Var.equals(wz0.a)) {
                    l07Var = l07.U;
                } else if (zz0Var.equals(yz0.a)) {
                    l07Var = l07.V;
                } else {
                    if (!(zz0Var instanceof xz0)) {
                        ev2.m();
                        return null;
                    }
                    l07Var = l07.W;
                }
                p07 p07VarB = a17Var.b(l07Var);
                p07VarB.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj2 : m07.V) {
                    if (p07VarB.b((m07) obj2)) {
                        linkedHashSet.add(obj2);
                    }
                }
                return new ch5(linkedHashSet, Boolean.valueOf(z4));
        }
    }
}
