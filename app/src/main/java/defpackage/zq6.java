package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zq6 {
    public static IBinder a = null;
    public static hq3 b = null;
    public static int c = -1;
    public static boolean d = false;
    public static boolean e = false;
    public static boolean f = false;
    public static boolean g = false;
    public static final wq6 h;
    public static final vq6 i;
    public static final ArrayList j;
    public static final ArrayList k;
    public static final ArrayList l;
    public static final Handler m;

    static {
        wq6 wq6Var = new wq6();
        wq6Var.attachInterface(wq6Var, "moe.shizuku.server.IShizukuApplication");
        h = wq6Var;
        i = new vq6();
        j = new ArrayList();
        k = new ArrayList();
        l = new ArrayList();
        m = new Handler(Looper.getMainLooper());
    }

    public static boolean a(IBinder iBinder, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
            wq6 wq6Var = h;
            wq6Var.getClass();
            parcelObtain.writeStrongBinder(wq6Var);
            parcelObtain.writeString(str);
            boolean zTransact = iBinder.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return zTransact;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static boolean b(IBinder iBinder, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("shizuku:attach-api-version", 13);
        bundle.putString("shizuku:attach-package-name", str);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
            wq6 wq6Var = h;
            wq6Var.getClass();
            parcelObtain.writeStrongBinder(wq6Var);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            boolean zTransact = iBinder.transact(18, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return zTransact;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static int c() {
        int i2 = c;
        if (i2 != -1) {
            return i2;
        }
        try {
            int iD = ((fq3) f()).d();
            c = iD;
            return iD;
        } catch (RemoteException e2) {
            e83.r(e2);
            return 0;
        } catch (SecurityException unused) {
            return -1;
        }
    }

    public static br6 d(String[] strArr, String[] strArr2, String str) {
        try {
            zp3 zp3VarE = ((fq3) f()).e(strArr, strArr2, str);
            br6 br6Var = new br6();
            br6Var.U = zp3VarE;
            try {
                ((xp3) zp3VarE).d.linkToDeath(new ar6(0, br6Var), 0);
            } catch (RemoteException e2) {
                Log.e("ShizukuRemoteProcess", "linkToDeath", e2);
            }
            br6.X.add(br6Var);
            return br6Var;
        } catch (RemoteException e3) {
            e83.r(e3);
            return null;
        }
    }

    public static void e(IBinder iBinder, String str) {
        hq3 hq3Var;
        IBinder iBinder2 = a;
        if (iBinder2 == iBinder) {
            return;
        }
        int i2 = 0;
        if (iBinder == null) {
            a = null;
            b = null;
            c = -1;
            synchronized (j) {
                try {
                    ArrayList arrayList = k;
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        xq6 xq6Var = (xq6) obj;
                        xq6Var.getClass();
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            ((gr6) xq6Var.a).a.e();
                        } else {
                            m.post(new b0(25, (gr6) xq6Var.a));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iBinder2 != null) {
            iBinder2.unlinkToDeath(i, 0);
        }
        a = iBinder;
        int i3 = gq3.d;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("moe.shizuku.server.IShizukuService");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof hq3)) {
            fq3 fq3Var = new fq3();
            fq3Var.d = iBinder;
            hq3Var = fq3Var;
        } else {
            hq3Var = (hq3) iInterfaceQueryLocalInterface;
        }
        b = hq3Var;
        try {
            a.linkToDeath(i, 0);
        } catch (Throwable unused) {
            Log.i("ShizukuApplication", "attachApplication");
        }
        try {
            if (!b(a, str) && !a(a, str)) {
                f = true;
            }
            Log.i("ShizukuApplication", "attachApplication");
        } catch (Throwable th2) {
            Log.w("ShizukuApplication", Log.getStackTraceString(th2));
        }
        if (f) {
            g = true;
            g();
        }
    }

    public static hq3 f() {
        hq3 hq3Var = b;
        if (hq3Var != null) {
            return hq3Var;
        }
        ev2.r("binder haven't been received");
        return null;
    }

    public static void g() {
        ArrayList arrayList = j;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    xq6 xq6Var = (xq6) obj;
                    xq6Var.getClass();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        ((fr6) xq6Var.a).a();
                    } else {
                        m.post(new b0(24, (fr6) xq6Var.a));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g = true;
    }

    public static void h(yq6 yq6Var) {
        try {
            hq3 hq3VarF = f();
            yq6Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putParcelable("shizuku:user-service-arg-component", yq6Var.a);
            bundle.putBoolean("shizuku:user-service-remove", true);
            ((fq3) hq3VarF).f(null, bundle);
        } catch (RemoteException e2) {
            e83.r(e2);
        }
    }
}
