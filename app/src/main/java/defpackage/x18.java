package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x18 extends n28 {
    public final /* synthetic */ byte[] V;
    public final /* synthetic */ p87 W;
    public final /* synthetic */ i28 X;
    public final /* synthetic */ z18 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x18(z18 z18Var, p87 p87Var, byte[] bArr, p87 p87Var2, i28 i28Var) {
        super(p87Var);
        this.V = bArr;
        this.W = p87Var2;
        this.X = i28Var;
        Objects.requireNonNull(z18Var);
        this.Y = z18Var;
    }

    @Override // defpackage.n28
    public final void a(Exception exc) {
        if (exc instanceof s18) {
            super.a(new ny3(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // defpackage.n28
    public final void b() {
        p87 p87Var = this.W;
        z18 z18Var = this.Y;
        try {
            l28 l28Var = z18Var.e.n;
            Bundle bundleA = z18.a(z18Var, this.V);
            y18 y18Var = new y18(z18Var, p87Var);
            j28 j28Var = (j28) l28Var;
            j28Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.google.android.play.core.integrity.protocol.IIntegrityService");
            int i = g28.a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(y18Var);
            try {
                j28Var.d.transact(2, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            m28 m28Var = z18Var.a;
            Object[] objArr = {this.X};
            m28Var.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", m28.c(m28Var.a, "requestIntegrityToken(%s)", objArr), e);
            }
            p87Var.a(new ny3(-100, e));
        }
    }
}
