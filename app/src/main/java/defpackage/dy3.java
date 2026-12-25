package defpackage;

import android.content.Context;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dy3 {
    public final v18 a;

    public dy3(Context context) {
        w18 w18Var;
        synchronized (t18.class) {
            try {
                if (t18.a == null) {
                    Context applicationContext = context.getApplicationContext();
                    t18.a = new w18(applicationContext != null ? applicationContext : context);
                }
                w18Var = t18.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        v18 v18Var = (v18) w18Var.U.a();
        v18Var.getClass();
        this.a = v18Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(String str, sp1 sp1Var) {
        cy3 cy3Var;
        if (sp1Var instanceof cy3) {
            cy3Var = (cy3) sp1Var;
            int i = cy3Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                cy3Var.Z = i - Integer.MIN_VALUE;
            } else {
                cy3Var = new cy3(this, sp1Var);
            }
        } else {
            cy3Var = new cy3(this, sp1Var);
        }
        Object objE = cy3Var.X;
        int i2 = cy3Var.Z;
        try {
            if (i2 == 0) {
                fy9.e(objE);
                v18 v18Var = this.a;
                if (str == null) {
                    throw new NullPointerException("Null nonce");
                }
                w5a w5aVarA = v18Var.a(new i28(str));
                w5aVarA.getClass();
                cy3Var.Z = 1;
                objE = w8a.e(w5aVarA, cy3Var);
                hr1 hr1Var = hr1.U;
                if (objE == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(objE);
            }
            return ((c28) objE).a;
        } catch (Exception e) {
            return new g66(e);
        }
    }
}
