package defpackage;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vi5 implements mh7, sz5 {
    public final n93 a;
    public final l96 b;
    public final AtomicInteger c;
    public lh7 d;

    public vi5(n93 n93Var, l96 l96Var) {
        l96Var.getClass();
        this.a = n93Var;
        this.b = l96Var;
        this.c = new AtomicInteger(0);
    }

    @Override // defpackage.mh7
    public final Object a(lh7 lh7Var, n93 n93Var, e67 e67Var) {
        return this.a.k(new ab(this, lh7Var, n93Var, null, 2), e67Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.dr5
    public final Object b(String str, z83 z83Var, sp1 sp1Var) {
        ui5 ui5Var;
        if (sp1Var instanceof ui5) {
            ui5Var = (ui5) sp1Var;
            int i = ui5Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ui5Var.b0 = i - Integer.MIN_VALUE;
            } else {
                ui5Var = new ui5(this, sp1Var);
            }
        } else {
            ui5Var = new ui5(this, sp1Var);
        }
        Object objD = ui5Var.Z;
        int i2 = ui5Var.b0;
        Object obj = hr1.U;
        if (i2 == 0) {
            fy9.e(objD);
            ui5Var.X = str;
            ui5Var.Y = z83Var;
            ui5Var.b0 = 1;
            objD = d(ui5Var);
            if (objD != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(objD);
                return objD;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z83Var = ui5Var.Y;
        str = ui5Var.X;
        fy9.e(objD);
        String str2 = str;
        z83 z83Var2 = z83Var;
        rp1 rp1Var = null;
        if (((Boolean) objD).booleanValue()) {
            hk0 hk0Var = new hk0(this, str2, z83Var2, rp1Var, 1);
            ui5Var.X = null;
            ui5Var.Y = null;
            ui5Var.b0 = 2;
            Object objK = this.a.k(hk0Var, ui5Var);
            return objK == obj ? obj : objK;
        }
        s96 s96VarR0 = this.b.r0(str2);
        try {
            Object objN = z83Var2.n(s96VarR0);
            q4a.c(s96VarR0, null);
            return objN;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.sz5
    public final l96 c() {
        return this.b;
    }

    @Override // defpackage.mh7
    public final Boolean d(rp1 rp1Var) {
        return Boolean.valueOf(this.d != null || this.b.M());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(lh7 lh7Var, n93 n93Var, sp1 sp1Var) {
        ti5 ti5Var;
        if (sp1Var instanceof ti5) {
            ti5Var = (ti5) sp1Var;
            int i = ti5Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ti5Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ti5Var = new ti5(this, sp1Var);
            }
        } else {
            ti5Var = new ti5(this, sp1Var);
        }
        Object objK = ti5Var.Y;
        int i2 = ti5Var.a0;
        AtomicInteger atomicInteger = this.c;
        int i3 = 1;
        l96 l96Var = this.b;
        try {
            if (i2 == 0) {
                fy9.e(objK);
                int iOrdinal = lh7Var.ordinal();
                if (iOrdinal == 0) {
                    dz9.b(l96Var, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    dz9.b(l96Var, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    dz9.b(l96Var, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = lh7Var;
                }
                Object si5Var = new si5(0, this);
                ti5Var.X = 1;
                ti5Var.a0 = 1;
                objK = n93Var.k(si5Var, ti5Var);
                Object obj = hr1.U;
                if (objK == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = ti5Var.X;
                fy9.e(objK);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (i3 != 0) {
                dz9.b(l96Var, "END TRANSACTION");
                return objK;
            }
            dz9.b(l96Var, "ROLLBACK TRANSACTION");
            return objK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    dz9.b(l96Var, "ROLLBACK TRANSACTION");
                } catch (SQLException e) {
                    fv9.a(th, e);
                }
                throw th2;
            }
        }
    }
}
