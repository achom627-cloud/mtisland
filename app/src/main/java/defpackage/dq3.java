package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dq3 extends Binder implements eq3 {
    static final int TRANSACTION_collapse = 3;
    static final int TRANSACTION_destroy = 16777115;
    static final int TRANSACTION_setExpandDisabled = 2;

    public static eq3 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.pryshedko.mtisland.utils.shizuku.IShadeBlocker");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof eq3)) {
            return (eq3) iInterfaceQueryLocalInterface;
        }
        cq3 cq3Var = new cq3();
        cq3Var.d = iBinder;
        return cq3Var;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.pryshedko.mtisland.utils.shizuku.IShadeBlocker");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.pryshedko.mtisland.utils.shizuku.IShadeBlocker");
            return true;
        }
        if (i == 2) {
            setExpandDisabled(parcel.readInt() != 0);
        } else if (i == 3) {
            collapse();
        } else {
            if (i != TRANSACTION_destroy) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            destroy();
            parcel2.writeNoException();
        }
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
