package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.ArraySet;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class br6 extends Process implements Parcelable {
    public zp3 U;
    public ParcelFileDescriptor.AutoCloseOutputStream V;
    public ParcelFileDescriptor.AutoCloseInputStream W;
    public static final Set X = Collections.synchronizedSet(new ArraySet());
    public static final Parcelable.Creator<br6> CREATOR = new y3(25);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Process
    public final void destroy() {
        try {
            xp3 xp3Var = (xp3) this.U;
            xp3Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("moe.shizuku.server.IRemoteProcess");
                if (!xp3Var.d.transact(6, parcelObtain, parcelObtain2, 0)) {
                    int i = yp3.d;
                }
                parcelObtain2.readException();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            e83.r(e);
        }
    }

    @Override // java.lang.Process
    public final int exitValue() {
        try {
            return ((xp3) this.U).a();
        } catch (RemoteException e) {
            e83.r(e);
            return 0;
        }
    }

    @Override // java.lang.Process
    public final InputStream getErrorStream() {
        try {
            return new ParcelFileDescriptor.AutoCloseInputStream(((xp3) this.U).b());
        } catch (RemoteException e) {
            e83.r(e);
            return null;
        }
    }

    @Override // java.lang.Process
    public final InputStream getInputStream() {
        if (this.W == null) {
            try {
                this.W = new ParcelFileDescriptor.AutoCloseInputStream(((xp3) this.U).d());
            } catch (RemoteException e) {
                e83.r(e);
                return null;
            }
        }
        return this.W;
    }

    @Override // java.lang.Process
    public final OutputStream getOutputStream() {
        if (this.V == null) {
            try {
                this.V = new ParcelFileDescriptor.AutoCloseOutputStream(((xp3) this.U).e());
            } catch (RemoteException e) {
                e83.r(e);
                return null;
            }
        }
        return this.V;
    }

    @Override // java.lang.Process
    public final int waitFor() {
        try {
            return ((xp3) this.U).f();
        } catch (RemoteException e) {
            e83.r(e);
            return 0;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(((xp3) this.U).asBinder());
    }
}
