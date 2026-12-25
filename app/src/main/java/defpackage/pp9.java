package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pp9 {
    public static final yt8 a;
    public static final yt8 b;
    public static volatile p68 c;
    public static final Object d;
    public static Context e;

    static {
        new yt8(0, ga9.j("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));
        new yt8(1, ga9.j("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));
        new yt8(2, ga9.j("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new yt8(3, ga9.j("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        a = new yt8(4, ga9.j("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        b = new yt8(5, ga9.j("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        d = new Object();
    }

    public static void a() {
        p68 j58Var;
        if (c != null) {
            return;
        }
        ni9.e(e);
        synchronized (d) {
            try {
                if (c == null) {
                    IBinder iBinderB = gm2.c(e, gm2.d, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i = d68.e;
                    if (iBinderB == null) {
                        j58Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        j58Var = iInterfaceQueryLocalInterface instanceof p68 ? (p68) iInterfaceQueryLocalInterface : new j58(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 1);
                    }
                    c = j58Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static x8a b(String str, sd9 sd9Var, boolean z, boolean z2) {
        try {
            a();
            ni9.e(e);
            try {
                p68 p68Var = c;
                e95 e95Var = new e95(e.getPackageManager());
                j58 j58Var = (j58) p68Var;
                Parcel parcelD = j58Var.d();
                int i = rq8.a;
                boolean z3 = true;
                parcelD.writeInt(1);
                int iM = lz9.m(parcelD, 20293);
                lz9.h(parcelD, 1, str);
                lz9.f(parcelD, 2, sd9Var);
                lz9.l(parcelD, 3, 4);
                parcelD.writeInt(z ? 1 : 0);
                lz9.l(parcelD, 4, 4);
                parcelD.writeInt(z2 ? 1 : 0);
                lz9.n(parcelD, iM);
                rq8.b(parcelD, e95Var);
                Parcel parcelB = j58Var.b(parcelD, 5);
                if (parcelB.readInt() == 0) {
                    z3 = false;
                }
                parcelB.recycle();
                return z3 ? x8a.Y : new j7a(new jh9(z, str, sd9Var));
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return x8a.z("module call", e2);
            }
        } catch (cm2 e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return x8a.z("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
