package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q49 extends jf8 {
    public final /* synthetic */ PackageManager a;
    public final /* synthetic */ cy8 b;
    public final /* synthetic */ hf3 c;

    public q49(PackageManager packageManager, cy8 cy8Var, hf3 hf3Var) {
        this.a = packageManager;
        this.b = cy8Var;
        this.c = hf3Var;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    @Override // defpackage.jf8
    public final pe8 a(int i) {
        x8a x8aVarY;
        int length;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.a.getPackagesForUid(i);
        if (packagesForUid != null) {
            for (String str : packagesForUid) {
                if (this.b.b0.equals(str)) {
                    hf3 hf3Var = this.c;
                    String[] packagesForUid2 = ((Context) hf3Var.a).getPackageManager().getPackagesForUid(i);
                    if (packagesForUid2 == null || (length = packagesForUid2.length) == 0) {
                        x8aVarY = x8a.y("no pkgs");
                    } else {
                        x8aVarY = null;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                ni9.e(x8aVarY);
                                break;
                            }
                            String str2 = packagesForUid2[i2];
                            if (str2 == null) {
                                x8aVarY = x8a.y("null pkg");
                            } else if (str2.equals((String) hf3Var.b)) {
                                x8aVarY = x8a.Y;
                            } else {
                                yt8 yt8Var = pp9.a;
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                try {
                                    try {
                                        pp9.a();
                                        boolean zI = ((j58) pp9.c).i();
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        if (zI) {
                                            boolean zA = gf3.a((Context) hf3Var.a);
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                            try {
                                                ni9.e(pp9.e);
                                                try {
                                                    pp9.a();
                                                    ni9.e(pp9.e);
                                                    Context context = (Context) e95.i(e95.h(new e95(pp9.e)));
                                                    try {
                                                        j58 j58Var = (j58) pp9.c;
                                                        Parcel parcelD = j58Var.d();
                                                        int i3 = rq8.a;
                                                        parcelD.writeInt(1);
                                                        int iM = lz9.m(parcelD, 20293);
                                                        lz9.h(parcelD, 1, str2);
                                                        lz9.l(parcelD, 2, 4);
                                                        parcelD.writeInt(zA ? 1 : 0);
                                                        lz9.l(parcelD, 3, 4);
                                                        parcelD.writeInt(0);
                                                        lz9.f(parcelD, 4, new e95(context));
                                                        lz9.l(parcelD, 5, 4);
                                                        parcelD.writeInt(0);
                                                        lz9.l(parcelD, 6, 4);
                                                        parcelD.writeInt(1);
                                                        lz9.l(parcelD, 8, 4);
                                                        parcelD.writeInt(0);
                                                        lz9.n(parcelD, iM);
                                                        Parcel parcelB = j58Var.b(parcelD, 6);
                                                        xv9 xv9Var = (xv9) rq8.a(parcelB, xv9.CREATOR);
                                                        parcelB.recycle();
                                                        if (xv9Var.U) {
                                                            o79.c(xv9Var.X);
                                                            x8aVarY = new x8a(true, null, null, 0);
                                                        } else {
                                                            String str3 = xv9Var.V;
                                                            PackageManager.NameNotFoundException nameNotFoundException = aa9.e(xv9Var.W) == 4 ? new PackageManager.NameNotFoundException() : null;
                                                            if (str3 == null) {
                                                                str3 = "error checking package certificate";
                                                            }
                                                            o79.c(xv9Var.X);
                                                            aa9.e(xv9Var.W);
                                                            x8aVarY = new x8a(false, str3, nameNotFoundException, 0);
                                                        }
                                                    } catch (RemoteException e) {
                                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                                                        x8aVarY = x8a.z("module call", e);
                                                    }
                                                } catch (cm2 e2) {
                                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                                                    x8aVarY = x8a.z("module init: ".concat(String.valueOf(e2.getMessage())), e2);
                                                }
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                            } catch (Throwable th) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                                throw th;
                                            }
                                        } else {
                                            try {
                                                PackageInfo packageInfo = ((Context) hf3Var.a).getPackageManager().getPackageInfo(str2, 134217792);
                                                boolean zA2 = gf3.a((Context) hf3Var.a);
                                                if (packageInfo == null) {
                                                    x8aVarY = x8a.y("null pkg");
                                                } else {
                                                    Signature[] signatureArr = packageInfo.signatures;
                                                    if (signatureArr == null || signatureArr.length != 1) {
                                                        x8aVarY = x8a.y("single cert required");
                                                    } else {
                                                        sd9 sd9Var = new sd9(packageInfo.signatures[0].toByteArray());
                                                        String str4 = packageInfo.packageName;
                                                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                                        try {
                                                            x8a x8aVarB = pp9.b(str4, sd9Var, zA2, false);
                                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                            if (x8aVarB.V && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 2) != 0) {
                                                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                                try {
                                                                    x8a x8aVarB2 = pp9.b(str4, sd9Var, false, true);
                                                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                                    if (x8aVarB2.V) {
                                                                        x8aVarY = x8a.y("debuggable release cert app rejected");
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                                    throw th2;
                                                                }
                                                            }
                                                            x8aVarY = x8aVarB;
                                                        } catch (Throwable th3) {
                                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                if (x8aVarY.V) {
                                                    hf3Var.b = str2;
                                                }
                                            } catch (PackageManager.NameNotFoundException e3) {
                                                x8aVarY = x8a.z("no pkg ".concat(str2), e3);
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        throw th4;
                                    }
                                } catch (RemoteException | cm2 e4) {
                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                }
                                if (x8aVarY.V) {
                                    hf3Var.b = str2;
                                }
                            }
                            if (x8aVarY.V) {
                                break;
                            }
                            i2++;
                        }
                    }
                    if (!x8aVarY.V && Log.isLoggable("GoogleCertificatesRslt", 3)) {
                        Throwable th5 = (Throwable) x8aVarY.X;
                        if (th5 != null) {
                            Log.d("GoogleCertificatesRslt", x8aVarY.u(), th5);
                        } else {
                            Log.d("GoogleCertificatesRslt", x8aVarY.u());
                        }
                    }
                    return !x8aVarY.V ? pe8.i.e("Rejected by (1st-party only Allowlist) security policy. Not google-signed.") : pe8.e;
                }
            }
        }
        return pe8.i.e("Rejected by (1st-party only Allowlist) security policy. Package not allowed.");
    }
}
