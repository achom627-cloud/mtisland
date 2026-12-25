package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l10 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public final /* synthetic */ long Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l10(rg1 rg1Var, u10 u10Var, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = rg1Var;
        this.b0 = u10Var;
        this.Z = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((l10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 1:
                ((l10) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                break;
            default:
                ((l10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new l10((rg1) this.a0, (u10) obj2, this.Z, rp1Var);
            case 1:
                l10 l10Var = new l10((b52) obj2, this.Z, rp1Var);
                l10Var.a0 = obj;
                return l10Var;
            default:
                return new l10((cp5) this.a0, this.Z, (oy4) obj2, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        int i = this.Y;
        long j = this.Z;
        Object obj2 = this.b0;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                fy9.e(obj);
                rg1 rg1Var = (rg1) this.a0;
                MIRepository mIRepository = ((u10) obj2).e;
                if (rg1Var != rg1.Y) {
                    f89.g(mIRepository.r().a, false, true, new pr6(4, j));
                    f89.g(mIRepository.m().a, false, true, new v5(14, j));
                    f89.g(mIRepository.m().a, false, true, new v5(8, j));
                    f89.g(mIRepository.m().a, false, true, new v5(9, j));
                    f89.g(mIRepository.m().a, false, true, new v5(10, j));
                    if (rg1Var == rg1.U) {
                        f89.g(mIRepository.p().a, false, true, new v5(28, j));
                    }
                } else {
                    f89.g(mIRepository.r().a, false, true, new pr6(3, j));
                    f89.g(mIRepository.m().a, false, true, new v5(11, j));
                }
                break;
            case 1:
                dy4 dy4Var = (dy4) this.a0;
                fy9.e(obj);
                b52 b52Var = (b52) obj2;
                ty1 ty1Var = b52Var.b;
                Object objC = dy4Var.c(ty1Var.t0);
                Boolean bool = Boolean.FALSE;
                if (oz3.d(objC, bool) && (l4 = (Long) dy4Var.c(ty1Var.x0)) != null && l4.longValue() == j) {
                    dy4Var.e(ty1Var.t0, Boolean.TRUE);
                    dy4Var.e(ty1Var.x0, new Long(0L));
                }
                if (oz3.d(dy4Var.c(ty1Var.s0), bool) && (l3 = (Long) dy4Var.c(ty1Var.w0)) != null && l3.longValue() == j) {
                    dy4Var.e(ty1Var.s0, Boolean.TRUE);
                    dy4Var.e(ty1Var.w0, new Long(0L));
                }
                if (oz3.d(dy4Var.c(ty1Var.z0), bool) && (l2 = (Long) dy4Var.c(ty1Var.x0)) != null && l2.longValue() == j) {
                    dy4Var.e(ty1Var.z0, Boolean.TRUE);
                    dy4Var.e(ty1Var.B0, new Long(0L));
                }
                if (oz3.d(dy4Var.c(ty1Var.y0), bool) && (l = (Long) dy4Var.c(ty1Var.w0)) != null && l.longValue() == j) {
                    dy4Var.e(ty1Var.y0, Boolean.TRUE);
                    dy4Var.e(ty1Var.A0, new Long(0L));
                }
                Iterator it = qz8.l(bool, Boolean.TRUE).iterator();
                while (it.hasNext()) {
                    boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                    gp0 gp0VarM = b52Var.m(dy4Var, zBooleanValue);
                    if (gp0VarM != null) {
                        gp0 gp0VarA = (gp0VarM.b || gp0VarM.a != j) ? gp0VarM : gp0.a(gp0VarM, new gp0(0L, false, 0.0f, false, false, false, 262143).a, true, 0.0f, false, 0.0f, 0L, false, 0.0f, false, 0L, false, 0.0f, null, false, false, false, false, false, 262140);
                        if (!gp0VarA.g && gp0VarA.f == j) {
                            gp0VarA = gp0.a(gp0VarA, 0L, false, 0.0f, false, 0.0f, 7L, true, 0.0f, false, 0L, false, 0.0f, null, false, false, false, false, false, 262047);
                        }
                        gp0 gp0VarA2 = gp0VarA;
                        if (!gp0VarA2.k && gp0VarA2.j == j) {
                            gp0VarA2 = gp0.a(gp0VarA2, 0L, false, 0.0f, false, 0.0f, 0L, false, 0.0f, false, 7L, true, 0.0f, null, false, false, false, false, false, 260607);
                        }
                        if (!gp0VarA2.equals(gp0VarM)) {
                            bs5 bs5Var = zBooleanValue ? ty1Var.E : ty1Var.D;
                            f24 f24Var = b52Var.c;
                            f24Var.getClass();
                            dy4Var.e(bs5Var, f24Var.b(gp0.Companion.serializer(), gp0VarA2));
                        }
                    }
                }
                break;
            default:
                fy9.e(obj);
                oy4 oy4Var = (oy4) obj2;
                Long l5 = (Long) oy4Var.getValue();
                if (l5 != null) {
                    long jLongValue = l5.longValue();
                    if (((cp5) this.a0).b <= 0 || Math.abs(j - jLongValue) <= 800) {
                        oy4Var.setValue(null);
                    }
                }
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l10(b52 b52Var, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = b52Var;
        this.Z = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l10(cp5 cp5Var, long j, oy4 oy4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = cp5Var;
        this.Z = j;
        this.b0 = oy4Var;
    }
}
