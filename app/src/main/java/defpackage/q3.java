package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((q3) v((rp1) obj2, (zj0) obj)).x(mm7Var);
            case 1:
                return ((q3) v((rp1) obj2, (zj0) obj)).x(mm7Var);
            case 2:
                return ((q3) v((rp1) obj2, (er6) obj)).x(mm7Var);
            case 3:
                return ((q3) v((rp1) obj2, (uz4) obj)).x(mm7Var);
            case 4:
                ((q3) v((rp1) obj2, (k92) obj)).x(mm7Var);
                return null;
            case 5:
                return ((q3) v((rp1) obj2, (zj0) obj)).x(mm7Var);
            case 6:
                return ((q3) v((rp1) obj2, (mz6) obj)).x(mm7Var);
            case 7:
                return ((q3) v((rp1) obj2, (x9) obj)).x(mm7Var);
            case 8:
                return ((q3) v((rp1) obj2, (v9) obj)).x(mm7Var);
            case 9:
                ((q3) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 10:
                return ((q3) v((rp1) obj2, (z9) obj)).x(mm7Var);
            case 11:
                ((q3) v((rp1) obj2, (ch5) obj)).x(mm7Var);
                return mm7Var;
            case 12:
                return ((q3) v((rp1) obj2, (be5) obj)).x(mm7Var);
            case 13:
                return ((q3) v((rp1) obj2, (p16) obj)).x(mm7Var);
            case 14:
                return ((q3) v((rp1) obj2, (iq6) obj)).x(mm7Var);
            default:
                return ((q3) v((rp1) obj2, (ry6) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                q3 q3Var = new q3(2, 0, rp1Var);
                q3Var.Z = obj;
                return q3Var;
            case 1:
                q3 q3Var2 = new q3(2, 1, rp1Var);
                q3Var2.Z = obj;
                return q3Var2;
            case 2:
                q3 q3Var3 = new q3(2, 2, rp1Var);
                q3Var3.Z = obj;
                return q3Var3;
            case 3:
                q3 q3Var4 = new q3(2, 3, rp1Var);
                q3Var4.Z = obj;
                return q3Var4;
            case 4:
                q3 q3Var5 = new q3(2, 4, rp1Var);
                q3Var5.Z = obj;
                return q3Var5;
            case 5:
                q3 q3Var6 = new q3(2, 5, rp1Var);
                q3Var6.Z = obj;
                return q3Var6;
            case 6:
                q3 q3Var7 = new q3(2, 6, rp1Var);
                q3Var7.Z = obj;
                return q3Var7;
            case 7:
                q3 q3Var8 = new q3(2, 7, rp1Var);
                q3Var8.Z = obj;
                return q3Var8;
            case 8:
                q3 q3Var9 = new q3(2, 8, rp1Var);
                q3Var9.Z = obj;
                return q3Var9;
            case 9:
                q3 q3Var10 = new q3(2, 9, rp1Var);
                q3Var10.Z = obj;
                return q3Var10;
            case 10:
                q3 q3Var11 = new q3(2, 10, rp1Var);
                q3Var11.Z = obj;
                return q3Var11;
            case 11:
                q3 q3Var12 = new q3(2, 11, rp1Var);
                q3Var12.Z = obj;
                return q3Var12;
            case 12:
                q3 q3Var13 = new q3(2, 12, rp1Var);
                q3Var13.Z = obj;
                return q3Var13;
            case 13:
                q3 q3Var14 = new q3(2, 13, rp1Var);
                q3Var14.Z = obj;
                return q3Var14;
            case 14:
                q3 q3Var15 = new q3(2, 14, rp1Var);
                q3Var15.Z = obj;
                return q3Var15;
            default:
                q3 q3Var16 = new q3(2, 15, rp1Var);
                q3Var16.Z = obj;
                return q3Var16;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                fy9.e(obj);
                zj0 zj0Var = (zj0) this.Z;
                return Boolean.valueOf((zj0Var instanceof dk0) || (zj0Var instanceof ck0));
            case 1:
                fy9.e(obj);
                return Boolean.valueOf(((zj0) this.Z) instanceof ck0);
            case 2:
                er6 er6Var = (er6) this.Z;
                fy9.e(obj);
                return Boolean.valueOf(er6Var == er6.X);
            case 3:
                uz4 uz4Var = (uz4) this.Z;
                fy9.e(obj);
                return Boolean.valueOf(!oz3.d((String) uz4Var.V.V.e, "screen_decider"));
            case 4:
                k92 k92Var = (k92) this.Z;
                fy9.e(obj);
                if (k92Var.y().c().getAttributes().d(j50.b) != null) {
                    e83.s();
                }
                return null;
            case 5:
                fy9.e(obj);
                return Boolean.valueOf(!(((zj0) this.Z) instanceof lk0));
            case 6:
                fy9.e(obj);
                return Boolean.valueOf(!(((mz6) this.Z) instanceof b03));
            case 7:
                x9 x9Var = (x9) this.Z;
                fy9.e(obj);
                w9 w9Var = (w9) x9Var.r();
                vy3 vy3VarU = x9Var.u();
                vy3VarU.getClass();
                int i = 0;
                for (Object obj2 : vy3VarU) {
                    int i2 = i + 1;
                    if (i < 0) {
                        qz8.q();
                        throw null;
                    }
                    a85 a85Var = (a85) obj2;
                    z75 z75Var = (z75) a85Var.r();
                    boolean z = a85Var.z0() != b85.h0;
                    z75Var.c();
                    a85.O((a85) z75Var.V, z);
                    w9Var.c();
                    x9.t((x9) w9Var.V, i, (a85) z75Var.a());
                    i = i2;
                }
                return w9Var.a();
            case 8:
                v9 v9Var = (v9) this.Z;
                fy9.e(obj);
                u9 u9Var = (u9) v9Var.r();
                vy3 vy3VarW = v9Var.w();
                vy3VarW.getClass();
                int i3 = 0;
                for (Object obj3 : vy3VarW) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        qz8.q();
                        throw null;
                    }
                    uc3 uc3Var = (uc3) ((vc3) obj3).r();
                    uc3Var.f(false);
                    uc3Var.c();
                    vc3.O(0, (vc3) uc3Var.V);
                    u9Var.f(i3, (vc3) uc3Var.a());
                    i3 = i4;
                }
                return u9Var.a();
            case 9:
                dy4 dy4Var = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(148, dy4Var, n72.b);
                return mm7.a;
            case 10:
                z9 z9Var = (z9) this.Z;
                fy9.e(obj);
                vy3 vy3VarX = z9Var.x();
                vy3VarX.getClass();
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : vy3VarX) {
                    ud6 ud6Var = (ud6) obj4;
                    if (hashSet.add(new ij7(new Integer(ud6Var.p0()), new Integer(ud6Var.n0()), ud6Var.o0()))) {
                        arrayList.add(obj4);
                    }
                }
                y9 y9Var = (y9) z9Var.r();
                y9Var.c();
                z9.u((z9) y9Var.V);
                y9Var.c();
                z9.s((z9) y9Var.V, arrayList);
                return y9Var.a();
            case 11:
                ch5 ch5Var = (ch5) this.Z;
                fy9.e(obj);
                pi3 pi3Var = (pi3) ch5Var.U;
                boolean zBooleanValue = ((Boolean) ch5Var.V).booleanValue();
                pi3 pi3Var2 = qi3.a;
                qi3.a = pi3Var;
                qi3.b = zBooleanValue;
                return mm7.a;
            case 12:
                be5 be5Var = (be5) this.Z;
                fy9.e(obj);
                return Boolean.valueOf(be5Var != null);
            case 13:
                fy9.e(obj);
                return Boolean.valueOf(((p16) this.Z) == p16.U);
            case 14:
                iq6 iq6Var = (iq6) this.Z;
                fy9.e(obj);
                return Boolean.valueOf(iq6Var != iq6.U);
            default:
                ry6 ry6Var = (ry6) this.Z;
                fy9.e(obj);
                return Boolean.valueOf(!(ry6Var instanceof my6));
        }
    }
}
