package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dy8 extends g48 {
    public final IBinder g;
    public final /* synthetic */ a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy8(a aVar, int i, IBinder iBinder, Bundle bundle) {
        super(aVar, i, bundle);
        this.h = aVar;
        this.g = iBinder;
    }

    @Override // defpackage.g48
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            ni9.e(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            a aVar = this.h;
            if (!aVar.q().equals(interfaceDescriptor)) {
                String strQ = aVar.q();
                Log.w("GmsClient", hi0.m(new StringBuilder(strQ.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strQ, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceL = aVar.l(iBinder);
            if (iInterfaceL == null || !(aVar.t(2, 4, iInterfaceL) || aVar.t(3, 4, iInterfaceL))) {
                return false;
            }
            aVar.s = null;
            th7 th7Var = aVar.n;
            if (th7Var == null) {
                return true;
            }
            ((df3) th7Var.V).d();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // defpackage.g48
    public final void b(nm1 nm1Var) {
        zw7 zw7Var = this.h.o;
        if (zw7Var != null) {
            ((ef3) zw7Var.V).b(nm1Var);
        }
        System.currentTimeMillis();
    }
}
