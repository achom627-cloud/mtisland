package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hf3 {
    public static hf3 c;
    public final Object a;
    public volatile Object b;

    public hf3() {
        this.a = new CopyOnWriteArraySet();
    }

    public static hf3 a(Context context) {
        ni9.e(context);
        synchronized (hf3.class) {
            if (c == null) {
                yt8 yt8Var = pp9.a;
                synchronized (pp9.class) {
                    if (pp9.e == null) {
                        pp9.e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                c = new hf3(context);
            }
        }
        return c;
    }

    public static final boolean b(PackageInfo packageInfo, boolean z) {
        ja8 ja8Var;
        int i;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                ja8 ja8Var2 = z ? hn9.c : hn9.b;
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    c78 c78Var = a98.Z;
                    ja8Var = ja8.c0;
                } else {
                    c78 c78Var2 = a98.Z;
                    Object[] objArrCopyOf = new Object[4];
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    int length = signingCertificateHistory.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < length) {
                        byte[] byteArray = signingCertificateHistory[i2].toByteArray();
                        byteArray.getClass();
                        int length2 = objArrCopyOf.length;
                        int i4 = i3 + 1;
                        if (i4 < 0) {
                            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                        }
                        if (i4 <= length2) {
                            i = length2;
                        } else {
                            i = (length2 >> 1) + length2 + 1;
                            if (i < i4) {
                                int iHighestOneBit = Integer.highestOneBit(i3);
                                i = iHighestOneBit + iHighestOneBit;
                            }
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                        if (i > length2) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i);
                        }
                        objArrCopyOf[i3] = byteArray;
                        i2++;
                        i3 = i4;
                    }
                    ja8Var = i3 == 0 ? ja8.c0 : new ja8(i3, objArrCopyOf);
                }
                if (ja8Var.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                a98 a98VarP = ja8Var.p();
                int size = a98VarP.size();
                int i5 = 0;
                while (i5 < size) {
                    byte[] bArr = (byte[]) a98VarP.get(i5);
                    c78 c78VarR = ja8Var2.listIterator(0);
                    do {
                        int i6 = i5 + 1;
                        if (!c78VarR.hasNext()) {
                            i5 = i6;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) c78VarR.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? c(packageInfo, hn9.a) : c(packageInfo, hn9.a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static ga9 c(PackageInfo packageInfo, ga9... ga9VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            sd9 sd9Var = new sd9(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < ga9VarArr.length; i++) {
                if (ga9VarArr[i].equals(sd9Var)) {
                    return ga9VarArr[i];
                }
            }
        }
        return null;
    }

    public hf3(Context context) {
        this.a = context.getApplicationContext();
    }
}
