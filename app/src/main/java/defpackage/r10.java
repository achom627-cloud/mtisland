package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ boolean Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r10(mw5 mw5Var, boolean z, qx0 qx0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 5;
        this.a0 = mw5Var;
        this.Z = z;
        this.b0 = qx0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((r10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 1:
                ((r10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 2:
                ((r10) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                return ((r10) v((rp1) obj2, (v9) obj)).x(mm7Var);
            case 4:
                ((r10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 5:
                ((r10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 6:
                ((r10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            default:
                ((r10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.Z;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new r10(this.Z, (u10) this.a0, (jq3) obj2, rp1Var, 0);
            case 1:
                return new r10(this.Z, (j26) this.a0, (l43) obj2, rp1Var, 1);
            case 2:
                r10 r10Var = new r10((v22) obj2, z, rp1Var);
                r10Var.a0 = obj;
                return r10Var;
            case 3:
                r10 r10Var2 = new r10(z, (j21) obj2, rp1Var);
                r10Var2.a0 = obj;
                return r10Var2;
            case 4:
                return new r10(this.Z, (gi5) this.a0, (oy4) obj2, rp1Var, 4);
            case 5:
                return new r10((mw5) this.a0, z, (qx0) obj2, rp1Var);
            case 6:
                return new r10(this.Z, (b46) this.a0, (String) obj2, rp1Var, 6);
            default:
                return new r10(this.Z, (wg6) this.a0, (String) obj2, rp1Var, 7);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        int i2 = 0;
        int i3 = 1;
        mm7 mm7Var = mm7.a;
        boolean z = this.Z;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                jq3 jq3Var = (jq3) obj2;
                fy9.e(obj);
                u10 u10Var = (u10) this.a0;
                if (z) {
                    t41 t41VarM = u10Var.e.m();
                    long j = u10Var.w;
                    t41VarM.getClass();
                    jq3Var.getClass();
                    f89.g(t41VarM.a, false, true, new o41(t41VarM, jq3Var, j, 0));
                } else {
                    t41 t41VarM2 = u10Var.e.m();
                    long j2 = u10Var.w;
                    t41VarM2.getClass();
                    jq3Var.getClass();
                    f89.g(t41VarM2.a, false, true, new o41(t41VarM2, jq3Var, j2, 1));
                }
                return mm7Var;
            case 1:
                fy9.e(obj);
                Object obj3 = ((j26) this.a0).U;
                if (z) {
                    ((oy4) obj3).setValue(Boolean.TRUE);
                } else if (((Boolean) ((oy4) obj3).getValue()).booleanValue()) {
                    ((n43) ((l43) obj2)).b(8, false, true);
                }
                return mm7Var;
            case 2:
                dy4 dy4Var = (dy4) this.a0;
                fy9.e(obj);
                dy4Var.e(((v22) obj2).b.g, Boolean.valueOf(z));
                return mm7Var;
            case 3:
                v9 v9Var = (v9) this.a0;
                fy9.e(obj);
                vy3 vy3VarW = v9Var.w();
                vy3VarW.getClass();
                j21 j21Var = (j21) obj2;
                Iterator it = vy3VarW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                    } else if (((vc3) it.next()).m0() != e58.p(j21Var)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return v9Var;
                }
                vc3 vc3Var = (vc3) v9Var.w().get(i2);
                u9 u9Var = (u9) v9Var.r();
                uc3 uc3Var = (uc3) vc3Var.r();
                uc3Var.f(z);
                u9Var.f(i2, (vc3) uc3Var.a());
                return u9Var.a();
            case 4:
                gi5 gi5Var = (gi5) this.a0;
                fy9.e(obj);
                if (z) {
                    gi5Var.i(gi5Var.a() + 1);
                    ((oy4) obj2).setValue(Boolean.FALSE);
                }
                return mm7Var;
            case 5:
                fy9.e(obj);
                mw5 mw5Var = (mw5) this.a0;
                if ((mw5Var == null || mw5Var.l == 1.0f) && !z) {
                    ((qx0) obj2).o();
                }
                return mm7Var;
            case 6:
                String str = (String) obj2;
                fy9.e(obj);
                b46 b46Var = (b46) this.a0;
                if (z) {
                    b46Var.r.add(str);
                } else {
                    b46Var.r.remove(str);
                }
                return mm7Var;
            default:
                String str2 = (String) obj2;
                fy9.e(obj);
                wg6 wg6Var = (wg6) this.a0;
                MIRepository mIRepository = wg6Var.b;
                if (z) {
                    xn7 xn7VarQ = mIRepository.q();
                    long j3 = wg6Var.d;
                    xn7VarQ.getClass();
                    f89.g(xn7VarQ.a, false, true, new p41(str2, j3, 2));
                } else {
                    wn7 wn7Var = new wn7(0L, wg6Var.d, str2);
                    xn7 xn7VarQ2 = mIRepository.q();
                    xn7VarQ2.getClass();
                    new Long(((Number) f89.g(xn7VarQ2.a, false, true, new yj7(i3, xn7VarQ2, wn7Var))).longValue());
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r10(v22 v22Var, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.b0 = v22Var;
        this.Z = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r10(boolean z, j21 j21Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 3;
        this.Z = z;
        this.b0 = j21Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r10(boolean z, Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = z;
        this.a0 = obj;
        this.b0 = obj2;
    }
}
