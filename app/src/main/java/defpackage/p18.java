package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p18 extends n28 {
    public final /* synthetic */ IBinder V;
    public final /* synthetic */ yn6 W;

    public p18(yn6 yn6Var, IBinder iBinder) {
        this.V = iBinder;
        this.W = yn6Var;
    }

    @Override // defpackage.n28
    public final void b() {
        l28 j28Var;
        r18 r18Var = (r18) this.W.b;
        m7a m7aVar = r18Var.i;
        ArrayList arrayList = r18Var.d;
        m28 m28Var = r18Var.b;
        m7aVar.getClass();
        int i = k28.e;
        IBinder iBinder = this.V;
        if (iBinder == null) {
            j28Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
            j28Var = iInterfaceQueryLocalInterface instanceof l28 ? (l28) iInterfaceQueryLocalInterface : new j28(iBinder);
        }
        r18Var.n = j28Var;
        int i2 = 0;
        m28Var.a("linkToDeath", new Object[0]);
        try {
            ((j28) r18Var.n).d.linkToDeath(r18Var.k, 0);
        } catch (RemoteException e) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", m28.c(m28Var.a, "linkToDeath failed", objArr), e);
            }
        }
        r18Var.g = false;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        arrayList.clear();
    }
}
