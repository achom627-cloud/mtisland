package defpackage;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f28 extends Binder implements IInterface {
    public final /* synthetic */ int d;

    public f28(String str, int i) {
        this.d = i;
        switch (i) {
            case 2:
                attachInterface(this, str);
                break;
            case 3:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i = this.d;
        return this;
    }

    public abstract boolean e(Parcel parcel, int i);

    public abstract boolean f(int i, Parcel parcel, Parcel parcel2);

    public boolean g(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        ny3 ny3Var;
        boolean zOnTransact = false;
        switch (this.d) {
            case 0:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                y18 y18Var = (y18) this;
                if (i != 2) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                int i3 = g28.a;
                Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
                int iDataAvail = parcel.dataAvail();
                if (iDataAvail > 0) {
                    throw new BadParcelableException(kq5.n("Parcel data not fully consumed, unread size: ", iDataAvail));
                }
                z18 z18Var = y18Var.g;
                r18 r18Var = z18Var.e;
                p87 p87Var = y18Var.f;
                synchronized (r18Var.f) {
                    r18Var.e.remove(p87Var);
                    break;
                }
                r18Var.a().post(new q18(r18Var));
                y18Var.e.a("onRequestIntegrityToken", new Object[0]);
                z18Var.d.getClass();
                int i4 = bundle.getInt("error");
                if (i4 == 0) {
                    ny3Var = null;
                } else {
                    bundle.getBoolean("is.error.remediable");
                    ny3Var = new ny3(i4, null);
                }
                if (ny3Var != null) {
                    p87Var.a(ny3Var);
                } else {
                    String string = bundle.getString("token");
                    if (string == null) {
                        p87Var.a(new ny3(-100, null));
                    } else {
                        bundle.getLong("request.token.sid");
                        kq5.k(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("IntegrityDialogWrapper");
                        p87Var.a.j(new c28(string));
                    }
                }
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return f(i, parcel, parcel2);
            case 2:
                if (i > 16777215) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact) {
                    return true;
                }
                return e(parcel, i);
            case 3:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return g(i, parcel, parcel2);
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
