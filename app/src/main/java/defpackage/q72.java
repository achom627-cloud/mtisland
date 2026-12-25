package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q72 {
    public static final /* synthetic */ o34[] a = {new rw5(q72.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1), new rw5(q72.class, "eventsStore", "getEventsStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1), new rw5(q72.class, "screenProfilesStore", "getScreenProfilesStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1), new rw5(q72.class, "gesturesStore", "getGesturesStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1)};
    public static final as5 b;
    public static final d82 c;
    public static final d82 d;
    public static final d82 e;

    static {
        sn5 sn5Var = new sn5(10);
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        y37 y37VarA = e7a.a();
        o92Var.getClass();
        b = new as5(sn5Var, l69.a(e69.h(o92Var, y37VarA)));
        c = r89.a("notifications.pb", aw2.U);
        d = r89.a("screen_profiles.pb", wd6.U);
        e = r89.a("gestures.pb", ld3.U);
    }

    public static final ov1 a(Context context) {
        zm4 zm4Var;
        context.getClass();
        as5 as5Var = b;
        o34 o34Var = a[0];
        as5Var.getClass();
        o34Var.getClass();
        zm4 zm4Var2 = as5Var.d;
        if (zm4Var2 != null) {
            return zm4Var2;
        }
        synchronized (as5Var.c) {
            try {
                if (as5Var.d == null) {
                    Context applicationContext = context.getApplicationContext();
                    z83 z83Var = as5Var.a;
                    applicationContext.getClass();
                    List list = (List) z83Var.n(applicationContext);
                    gr1 gr1Var = as5Var.b;
                    v1 v1Var = new v1(applicationContext, as5Var);
                    list.getClass();
                    as5Var.d = new zm4(new zm4(new nz1(new oz2(new fa5(7, v1Var)), qz8.k(new ou0(list, (rp1) null, 21)), new z09(19), gr1Var)));
                }
                zm4Var = as5Var.d;
                zm4Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zm4Var;
    }

    public static final ov1 b(Context context) {
        return (ov1) c.a(context, a[1]);
    }

    public static final ov1 c(Context context) {
        return (ov1) e.a(context, a[3]);
    }

    public static final ov1 d(Context context) {
        return (ov1) d.a(context, a[2]);
    }
}
