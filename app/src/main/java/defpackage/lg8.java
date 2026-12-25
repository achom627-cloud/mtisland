package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lg8 extends mg8 {
    @Override // defpackage.ng8
    public final void a(int i, pg8 pg8Var) throws RemoteException {
        Parcel parcelH = pg8Var.h();
        pg8Var.U = null;
        try {
            boolean zTransact = this.b.transact(i, parcelH, null, 1);
            parcelH.recycle();
            if (zTransact) {
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 50);
            sb.append("BinderProxy#transact(");
            sb.append(i);
            sb.append(", FLAG_ONEWAY) returned false");
            throw new RemoteException(sb.toString());
        } catch (Throwable th) {
            parcelH.recycle();
            throw th;
        }
    }
}
