package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tv4 extends Binder implements vp3 {
    public final /* synthetic */ MultiInstanceInvalidationService d;

    public tv4(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.d = multiInstanceInvalidationService;
        attachInterface(this, vp3.b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        uv4 uv4Var;
        String str = vp3.b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        up3 up3Var = null;
        up3 up3Var2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(up3.a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof up3)) {
                    tp3 tp3Var = new tp3();
                    tp3Var.d = strongBinder;
                    up3Var = tp3Var;
                } else {
                    up3Var = (up3) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            up3Var.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.d;
                synchronized (multiInstanceInvalidationService.W) {
                    try {
                        int i4 = multiInstanceInvalidationService.U + 1;
                        multiInstanceInvalidationService.U = i4;
                        if (multiInstanceInvalidationService.W.register(up3Var, Integer.valueOf(i4))) {
                            multiInstanceInvalidationService.V.put(Integer.valueOf(i4), string);
                            i3 = i4;
                        } else {
                            multiInstanceInvalidationService.U--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(up3.a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof up3)) {
                    tp3 tp3Var2 = new tp3();
                    tp3Var2.d = strongBinder2;
                    up3Var2 = tp3Var2;
                } else {
                    up3Var2 = (up3) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            up3Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.d;
            synchronized (multiInstanceInvalidationService2.W) {
                multiInstanceInvalidationService2.W.unregister(up3Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        strArrCreateStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.d;
        synchronized (multiInstanceInvalidationService3.W) {
            String str2 = (String) multiInstanceInvalidationService3.V.get(Integer.valueOf(i6));
            if (str2 == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int iBeginBroadcast = multiInstanceInvalidationService3.W.beginBroadcast();
                while (true) {
                    uv4Var = multiInstanceInvalidationService3.W;
                    if (i3 >= iBeginBroadcast) {
                        break;
                    }
                    try {
                        Object broadcastCookie = uv4Var.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str3 = (String) multiInstanceInvalidationService3.V.get(num);
                        if (i6 != iIntValue && str2.equals(str3)) {
                            try {
                                ((up3) multiInstanceInvalidationService3.W.getBroadcastItem(i3)).c(strArrCreateStringArray);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i3++;
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService3.W.finishBroadcast();
                        throw th2;
                    }
                }
                uv4Var.finishBroadcast();
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
