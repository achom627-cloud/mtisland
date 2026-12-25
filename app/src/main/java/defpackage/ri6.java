package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ri6 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ ri6(int i) {
        this.U = i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009e  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        k21 k21Var;
        int iOffsetByCodePoints;
        int i = this.U;
        int i2 = 2;
        mm7 mm7Var = mm7.a;
        byte b = 0;
        switch (i) {
            case 0:
                ((Integer) obj).getClass();
                ql1 ql1Var = dj6.a;
                return null;
            case 1:
                ((Integer) obj).getClass();
                ql1 ql1Var2 = dj6.a;
                return Boolean.FALSE;
            case 2:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.e(u2a.f(220, 60, null, 4), 2), ts2.g(u2a.f(120, 0, null, 6), 2)), new qt6(true, new fb6(28, b)));
            case 3:
                mk mkVar2 = (mk) obj;
                mkVar2.getClass();
                return mkVar2.a(new bp1(ts2.e(u2a.f(220, 60, null, 4), 2), ts2.g(u2a.f(120, 0, null, 6), 2)), new qt6(true, new nj6(i2)));
            case 4:
                p95 p95Var = (p95) obj;
                long j = p95Var.a;
                return (9223372034707292159L & j) != 9205357640488583168L ? new em(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (p95Var.a & 4294967295L))) : kk6.a;
            case 5:
                em emVar = (em) obj;
                return new p95((((long) Float.floatToRawIntBits(emVar.a)) << 32) | (((long) Float.floatToRawIntBits(emVar.b)) & 4294967295L));
            case 6:
                return Boolean.valueOf(obj == null);
            case 7:
                q34 q34Var = (q34) obj;
                q34Var.getClass();
                g34 g34VarC = q34Var.c();
                if (g34VarC instanceof pb1) {
                    return "'" + ((pb1) g34VarC).d() + '\'';
                }
                return "'" + q34Var + '\'';
            case 8:
                pb1 pb1Var = (pb1) obj;
                pb1Var.getClass();
                p34 p34VarF = e2a.f(pb1Var);
                if (p34VarF != null) {
                    return p34VarF;
                }
                if (a7a.b(pb1Var).isInterface()) {
                    return new wq5(pb1Var);
                }
                return null;
            case 9:
                pb1 pb1Var2 = (pb1) obj;
                pb1Var2.getClass();
                p34 p34VarF2 = e2a.f(pb1Var2);
                if (p34VarF2 == null) {
                    p34VarF2 = a7a.b(pb1Var2).isInterface() ? new wq5(pb1Var2) : null;
                }
                if (p34VarF2 != null) {
                    return u7a.b(p34VarF2);
                }
                return null;
            case 10:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.r(0.65f);
                v66Var.s(0.65f);
                return mm7Var;
            case 11:
                return ((er3) ns4.a.get(((Integer) obj).intValue())).name();
            case 12:
                fr0 fr0Var = (fr0) obj;
                if (fr0Var == null || (k21Var = fr0Var.a) == null) {
                    return null;
                }
                return Long.valueOf(k21Var.a);
            case 13:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(260, 110, null, 4), 2), ts2.g(u2a.f(200, 0, null, 6), 2));
            case 14:
                ri6 ri6Var = iw6.a;
                return mm7Var;
            case 15:
                return new a17();
            case 16:
                o34[] o34VarArr = xk6.a;
                yk6 yk6Var = wk6.m;
                o34 o34Var = xk6.a[5];
                Boolean bool = Boolean.TRUE;
                yk6Var.getClass();
                ((zk6) obj).b(yk6Var, bool);
                return mm7Var;
            case 17:
                o34[] o34VarArr2 = xk6.a;
                yk6 yk6Var2 = wk6.m;
                o34 o34Var2 = xk6.a[5];
                Boolean bool2 = Boolean.TRUE;
                yk6Var2.getClass();
                ((zk6) obj).b(yk6Var2, bool2);
                return mm7Var;
            case 18:
                return mm7Var;
            case 19:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                v66Var2.i(false);
                return mm7Var;
            case 20:
                v66 v66Var3 = (v66) obj;
                v66Var3.getClass();
                v66Var3.i(false);
                return mm7Var;
            case 21:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 22:
                ((Float) obj).getClass();
                return mm7Var;
            case 23:
                v66 v66Var4 = (v66) obj;
                v66Var4.getClass();
                v66Var4.j(1);
                return mm7Var;
            case 24:
                ((Integer) obj).intValue();
                return pa7.a;
            case 25:
                fb7 fb7Var = (fb7) obj;
                String str = fb7Var.g.V;
                long j2 = fb7Var.f;
                int i3 = ad7.c;
                int i4 = (int) (j2 & 4294967295L);
                if (i4 > 0) {
                    iq2 iq2VarE = m6a.e();
                    if (iq2VarE != null) {
                        int iB = iq2VarE.b(str, i4 - 1);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
                        } else if (i4 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i4, -1);
                        }
                    } else if (i4 <= 0) {
                        iOffsetByCodePoints = -1;
                    } else {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i4, -1);
                    }
                } else {
                    iOffsetByCodePoints = -1;
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new yb2(((int) (fb7Var.f & 4294967295L)) - iOffsetByCodePoints, 0);
            case 26:
                fb7 fb7Var2 = (fb7) obj;
                String str2 = fb7Var2.g.V;
                long j3 = fb7Var2.f;
                int i5 = ad7.c;
                int iB2 = m6a.b(str2, (int) (j3 & 4294967295L));
                if (iB2 != -1) {
                    return new yb2(0, iB2 - ((int) (fb7Var2.f & 4294967295L)));
                }
                return null;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                fb7 fb7Var3 = (fb7) obj;
                Integer numE = fb7Var3.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j4 = fb7Var3.f;
                int i6 = ad7.c;
                return new yb2(((int) (j4 & 4294967295L)) - iIntValue, 0);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                fb7 fb7Var4 = (fb7) obj;
                Integer numD = fb7Var4.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j5 = fb7Var4.f;
                int i7 = ad7.c;
                return new yb2(0, iIntValue2 - ((int) (j5 & 4294967295L)));
            default:
                fb7 fb7Var5 = (fb7) obj;
                Integer numC = fb7Var5.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j6 = fb7Var5.f;
                int i8 = ad7.c;
                return new yb2(((int) (j6 & 4294967295L)) - iIntValue3, 0);
        }
    }
}
