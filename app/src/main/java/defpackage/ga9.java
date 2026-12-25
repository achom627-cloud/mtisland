package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ga9 extends f28 implements IInterface {
    public final int e;

    public ga9(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 3);
        if (bArr.length == 25) {
            this.e = Arrays.hashCode(bArr);
        } else {
            b66.j();
            throw null;
        }
    }

    public static byte[] j(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        wp3 wp3VarI;
        if (obj instanceof ga9) {
            try {
                ga9 ga9Var = (ga9) obj;
                if (ga9Var.e == this.e && (wp3VarI = ga9Var.i()) != null) {
                    return Arrays.equals(h(), (byte[]) e95.i(wp3VarI));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    @Override // defpackage.f28
    public final boolean g(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            wp3 wp3VarI = i();
            parcel2.writeNoException();
            rq8.b(parcel2, wp3VarI);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.e);
        return true;
    }

    public abstract byte[] h();

    public final int hashCode() {
        return this.e;
    }

    public final wp3 i() {
        return new e95(h());
    }
}
