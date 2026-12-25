package defpackage;

import android.content.ComponentName;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cr6 extends Binder implements IInterface {
    public static final Handler g = new Handler(Looper.getMainLooper());
    public final HashSet d;
    public final ComponentName e;
    public boolean f;

    public cr6(yq6 yq6Var) {
        attachInterface(this, "moe.shizuku.server.IShizukuServiceConnection");
        this.d = new HashSet();
        this.f = false;
        this.e = yq6Var.a;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3 = 2;
        Handler handler = g;
        int i4 = 1;
        if (i == 1) {
            parcel.enforceInterface("moe.shizuku.server.IShizukuServiceConnection");
            IBinder strongBinder = parcel.readStrongBinder();
            handler.post(new yc6(i3, this, strongBinder));
            try {
                strongBinder.linkToDeath(new ar6(i4, this), 0);
            } catch (RemoteException unused) {
            }
        } else {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("moe.shizuku.server.IShizukuServiceConnection");
                return true;
            }
            parcel.enforceInterface("moe.shizuku.server.IShizukuServiceConnection");
            if (!this.f) {
                this.f = true;
                handler.post(new b0(27, this));
                return true;
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
