package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g30 {
    public final Object a;
    public volatile Object b;
    public volatile Object c;

    public /* synthetic */ g30(Object obj) {
        this.a = obj;
    }

    public h30 a() {
        Context context = (Context) this.a;
        if (context == null) {
            ev2.o("Please provide a valid Context.");
            return null;
        }
        if (((i86) this.c) == null) {
            ev2.o("Please provide a valid listener for purchases updates.");
            return null;
        }
        if (((g68) this.b) == null) {
            ev2.o("Pending purchases for one-time products must be supported.");
            return null;
        }
        ((g68) this.b).getClass();
        i86 i86Var = (i86) this.c;
        g68 g68Var = (g68) this.b;
        if (i86Var == null) {
            return b() ? new cu8(g68Var, context, this) : new h30(g68Var, context, this);
        }
        i86 i86Var2 = (i86) this.c;
        return b() ? new cu8(g68Var, context, i86Var2, this) : new h30(g68Var, context, i86Var2, this);
    }

    public boolean b() {
        try {
            Context context = (Context) this.a;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            uq8.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }
}
