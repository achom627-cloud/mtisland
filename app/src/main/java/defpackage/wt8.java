package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wt8 extends f28 {
    public a e;
    public final int f;

    public wt8(a aVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 3);
        this.e = aVar;
        this.f = i;
    }

    @Override // defpackage.f28
    public final boolean g(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) rq8.a(parcel, Bundle.CREATOR);
            rq8.c(parcel);
            ni9.f(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar = this.e;
            int i3 = this.f;
            aVar.getClass();
            dy8 dy8Var = new dy8(aVar, i2, strongBinder, bundle);
            sm8 sm8Var = aVar.e;
            sm8Var.sendMessage(sm8Var.obtainMessage(1, i3, -1, dy8Var));
            this.e = null;
        } else if (i == 2) {
            parcel.readInt();
            rq8.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            ba9 ba9Var = (ba9) rq8.a(parcel, ba9.CREATOR);
            rq8.c(parcel);
            a aVar2 = this.e;
            ni9.f(aVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            ni9.e(ba9Var);
            aVar2.u = ba9Var;
            if (aVar2 instanceof b48) {
                rm1 rm1Var = ba9Var.X;
                i86 i86VarN = i86.n();
                j86 j86Var = rm1Var == null ? null : rm1Var.U;
                synchronized (i86VarN) {
                    try {
                        if (j86Var == null) {
                            j86Var = i86.X;
                        } else {
                            j86 j86Var2 = (j86) i86VarN.V;
                            if (j86Var2 == null || j86Var2.U < j86Var.U) {
                            }
                        }
                        i86VarN.V = j86Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = ba9Var.U;
            ni9.f(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar3 = this.e;
            int i5 = this.f;
            aVar3.getClass();
            dy8 dy8Var2 = new dy8(aVar3, i4, strongBinder2, bundle2);
            sm8 sm8Var2 = aVar3.e;
            sm8Var2.sendMessage(sm8Var2.obtainMessage(1, i5, -1, dy8Var2));
            this.e = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
