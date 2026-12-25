package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r07 {
    public final Context a;
    public final ir6 b;
    public final b52 c;
    public final g32 d;
    public final gr1 e;
    public final ez4 f;
    public final g77 g;
    public ch5 h;
    public dz6 i;
    public final tz6 j;

    public r07(Context context, ir6 ir6Var, b52 b52Var, g32 g32Var, gr1 gr1Var) {
        ir6Var.getClass();
        b52Var.getClass();
        g32Var.getClass();
        gr1Var.getClass();
        this.a = context;
        this.b = ir6Var;
        this.c = b52Var;
        this.d = g32Var;
        this.e = gr1Var;
        this.f = new ez4();
        this.g = new g77(new fa5(24, this));
        this.j = ws9.a(Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0158  */
    /* JADX WARN: Code duplicated, block: B:64:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(Set set, boolean z, boolean z2, sp1 sp1Var) throws Throwable {
        q07 q07Var;
        boolean z3;
        boolean z4;
        Set set2;
        cz4 cz4Var;
        cz4 cz4Var2;
        ch5 ch5Var;
        ArrayList arrayList;
        String str;
        boolean z5;
        if (sp1Var instanceof q07) {
            q07Var = (q07) sp1Var;
            int i = q07Var.f0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q07Var.f0 = i - Integer.MIN_VALUE;
            } else {
                q07Var = new q07(this, sp1Var);
            }
        } else {
            q07Var = new q07(this, sp1Var);
        }
        Object objB = q07Var.d0;
        int i2 = q07Var.f0;
        g77 g77Var = this.g;
        hr1 hr1Var = hr1.U;
        try {
            if (i2 == 0) {
                fy9.e(objB);
                q07Var.X = set;
                ez4 ez4Var = this.f;
                q07Var.Y = ez4Var;
                z3 = z;
                q07Var.b0 = z3;
                z4 = z2;
                q07Var.c0 = z4;
                q07Var.f0 = 1;
                if (ez4Var.h(q07Var) != hr1Var) {
                    set2 = set;
                    cz4Var = ez4Var;
                }
                return hr1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = q07Var.a0;
                ch5Var = q07Var.Z;
                cz4Var2 = q07Var.Y;
                Set set3 = q07Var.X;
                try {
                    fy9.e(objB);
                    if (objB != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 && arrayList.isEmpty()) {
                        ((SharedPreferences) g77Var.getValue()).edit().putBoolean("status_bar_flags_set", false).apply();
                    }
                    if (z5) {
                        ch5Var = null;
                    }
                    this.h = ch5Var;
                    mm7 mm7Var = mm7.a;
                    cz4Var2.g(null);
                    return mm7Var;
                } catch (Throwable th) {
                    th = th;
                    cz4Var2.g(null);
                    throw th;
                }
            }
            boolean z6 = q07Var.c0;
            boolean z7 = q07Var.b0;
            cz4Var = q07Var.Y;
            set2 = q07Var.X;
            fy9.e(objB);
            z4 = z6;
            z3 = z7;
            ch5 ch5Var2 = new ch5(set2, Boolean.valueOf(z3));
            if (!ch5Var2.equals(this.h) || z4) {
                Set set4 = set2;
                ArrayList arrayList2 = new ArrayList(ye1.r(set4, 10));
                Iterator it = set4.iterator();
                while (it.hasNext()) {
                    int iOrdinal = ((m07) it.next()).ordinal();
                    if (iOrdinal == 0) {
                        str = "clock";
                    } else if (iOrdinal == 1) {
                        str = "notification-icons";
                    } else {
                        if (iOrdinal != 2) {
                            throw new ii1();
                        }
                        str = "system-icons";
                    }
                    arrayList2.add(str);
                }
                ArrayList arrayListU = df1.U(arrayList2, z3 ? qz8.k("statusbar-expansion") : kr2.U);
                if (!arrayListU.isEmpty()) {
                    ((SharedPreferences) g77Var.getValue()).edit().putBoolean("status_bar_flags_set", true).apply();
                }
                ir6 ir6Var = this.b;
                String string = r27.Z("cmd statusbar send-disable-flag " + df1.O(arrayListU, " ", null, null, null, 62)).toString();
                q07Var.X = null;
                q07Var.Y = cz4Var;
                q07Var.Z = ch5Var2;
                q07Var.a0 = arrayListU;
                q07Var.b0 = z3;
                q07Var.c0 = z4;
                q07Var.f0 = 2;
                objB = ir6Var.b(string, q07Var);
                if (objB != hr1Var) {
                    cz4Var2 = cz4Var;
                    ch5Var = ch5Var2;
                    arrayList = arrayListU;
                    if (objB != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        ((SharedPreferences) g77Var.getValue()).edit().putBoolean("status_bar_flags_set", false).apply();
                    }
                    if (z5) {
                        ch5Var = null;
                    }
                    this.h = ch5Var;
                }
                return hr1Var;
            }
            cz4Var2 = cz4Var;
            mm7 mm7Var2 = mm7.a;
            cz4Var2.g(null);
            return mm7Var2;
        } catch (Throwable th2) {
            th = th2;
            cz4Var2 = cz4Var;
            cz4Var2.g(null);
            throw th;
        }
    }

    public final void b() {
        dz6 dz6Var = this.i;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.i = null;
        Boolean bool = Boolean.FALSE;
        tz6 tz6Var = this.j;
        tz6Var.getClass();
        tz6Var.l(null, bool);
        t7a.e(this.e, null, null, new yk3(this, rp1Var, 20), 3);
    }
}
