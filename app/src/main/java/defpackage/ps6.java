package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ps6 extends a {
    public final Bundle A;
    public final Integer B;
    public final boolean y;
    public final xo z;

    public ps6(Context context, Looper looper, xo xoVar, Bundle bundle, df3 df3Var, ef3 ef3Var) {
        super(context, looper, 44, xoVar, df3Var, ef3Var);
        this.y = true;
        this.z = xoVar;
        this.A = bundle;
        this.B = (Integer) xoVar.f;
    }

    @Override // defpackage.sm
    public final int c() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, defpackage.sm
    public final boolean j() {
        return this.y;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof l38 ? (l38) iInterfaceQueryLocalInterface : new l38(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle o() {
        xo xoVar = this.z;
        boolean zEquals = this.c.getPackageName().equals((String) xoVar.c);
        Bundle bundle = this.A;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) xoVar.c);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.signin.service.START";
    }
}
