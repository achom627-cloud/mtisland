package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n72 {
    public static final bs5 b = new bs5("custom_status_bar_height");
    public static final bs5 c = new bs5("installation_id");
    public static final bs5 d = new bs5("integrity_status");
    public static final bs5 e = new bs5("integrity_checked_at");
    public static final bs5 f = new bs5("integrity_valid_until");
    public final ov1 a;

    public n72(ov1 ov1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(sp1 sp1Var) {
        i72 i72Var;
        if (sp1Var instanceof i72) {
            i72Var = (i72) sp1Var;
            int i = i72Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i72Var.a0 = i - Integer.MIN_VALUE;
            } else {
                i72Var = new i72(this, sp1Var);
            }
        } else {
            i72Var = new i72(this, sp1Var);
        }
        Object objK = i72Var.Y;
        int i2 = i72Var.a0;
        rp1 rp1Var = null;
        ov1 ov1Var = this.a;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = ov1Var.v();
            i72Var.a0 = 1;
            objK = pz9.k(t13VarV, i72Var);
            if (objK != hr1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = i72Var.X;
            fy9.e(objK);
            return str;
        }
        fy9.e(objK);
        String str2 = (String) ((dy4) objK).c(c);
        if (str2 != null) {
            return str2;
        }
        String string = UUID.randomUUID().toString();
        string.getClass();
        j72 j72Var = new j72(string, rp1Var, 0);
        i72Var.X = string;
        i72Var.a0 = 2;
        return ij9.a(ov1Var, j72Var, i72Var) == hr1Var ? hr1Var : string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(sp1 sp1Var) {
        k72 k72Var;
        if (sp1Var instanceof k72) {
            k72Var = (k72) sp1Var;
            int i = k72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                k72Var.Z = i - Integer.MIN_VALUE;
            } else {
                k72Var = new k72(this, sp1Var);
            }
        } else {
            k72Var = new k72(this, sp1Var);
        }
        Object objK = k72Var.X;
        int i2 = k72Var.Z;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = this.a.v();
            k72Var.Z = 1;
            objK = pz9.k(t13VarV, k72Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objK);
        }
        dy4 dy4Var = (dy4) objK;
        return new by3((Boolean) dy4Var.c(d), (Long) dy4Var.c(e), (Long) dy4Var.c(f));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, Long l, Long l2, sp1 sp1Var) {
        l72 l72Var;
        if (sp1Var instanceof l72) {
            l72Var = (l72) sp1Var;
            int i = l72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                l72Var.Z = i - Integer.MIN_VALUE;
            } else {
                l72Var = new l72(this, sp1Var);
            }
        } else {
            l72Var = new l72(this, sp1Var);
        }
        Object obj = l72Var.X;
        int i2 = l72Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            xx1 xx1Var = new xx1(z, l, l2, null, 6);
            l72Var.Z = 1;
            Object objA = ij9.a(this.a, xx1Var, l72Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(sp1 sp1Var) {
        m72 m72Var;
        if (sp1Var instanceof m72) {
            m72Var = (m72) sp1Var;
            int i = m72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                m72Var.Z = i - Integer.MIN_VALUE;
            } else {
                m72Var = new m72(this, sp1Var);
            }
        } else {
            m72Var = new m72(this, sp1Var);
        }
        Object obj = m72Var.X;
        int i2 = m72Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            q3 q3Var = new q3(2, 9, rp1Var);
            m72Var.Z = 1;
            Object objA = ij9.a(this.a, q3Var, m72Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
