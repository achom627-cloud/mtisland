package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a61 implements ki7 {
    public final i36 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final sc1 e;
    public final sc1 f;
    public final int g;

    public a61(Context context, sc1 sc1Var, sc1 sc1Var2) {
        v14 v14Var = new v14();
        fv fvVar = fv.a;
        v14Var.b(s20.class, fvVar);
        v14Var.b(zv.class, fvVar);
        iv ivVar = iv.a;
        v14Var.b(yf4.class, ivVar);
        v14Var.b(ww.class, ivVar);
        gv gvVar = gv.a;
        v14Var.b(fc1.class, gvVar);
        v14Var.b(ew.class, gvVar);
        ev evVar = ev.a;
        v14Var.b(dc.class, evVar);
        v14Var.b(wv.class, evVar);
        hv hvVar = hv.a;
        v14Var.b(vf4.class, hvVar);
        v14Var.b(vw.class, hvVar);
        jv jvVar = jv.a;
        v14Var.b(a35.class, jvVar);
        v14Var.b(yw.class, jvVar);
        v14Var.X = true;
        this.a = new i36(26, v14Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(kc0.c);
        this.e = sc1Var2;
        this.f = sc1Var;
        this.g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(hi0.k("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x010b  */
    public final ow a(ow owVar) {
        int type;
        int subtype;
        HashMap map;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        xo xoVarC = owVar.c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) xoVarC.f;
        if (map2 == null) {
            ev2.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("sdk-version", String.valueOf(i));
        xoVarC.b("model", Build.MODEL);
        xoVarC.b("hardware", Build.HARDWARE);
        xoVarC.b("device", Build.DEVICE);
        xoVarC.b("product", Build.PRODUCT);
        xoVarC.b("os-uild", Build.ID);
        xoVarC.b("manufacturer", Build.MANUFACTURER);
        xoVarC.b("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) xoVarC.f;
        if (map3 == null) {
            ev2.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = z25.U;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) xoVarC.f;
        if (map4 == null) {
            ev2.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = y25.U;
                subtype = 100;
            } else if (((y25) y25.U.get(subtype)) == null) {
            }
            map = (HashMap) xoVarC.f;
            if (map != null) {
                ev2.r("Property \"autoMetadata\" has not been set");
                return null;
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            xoVarC.b("country", Locale.getDefault().getCountry());
            xoVarC.b("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            xoVarC.b("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                eba.d("CctTransportBackend", "Unable to find version code for package", e);
            }
            xoVarC.b("application_build", Integer.toString(i2));
            return xoVarC.d();
        }
        SparseArray sparseArray3 = y25.U;
        subtype = 0;
        map = (HashMap) xoVarC.f;
        if (map != null) {
            ev2.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        xoVarC.b("country", Locale.getDefault().getCountry());
        xoVarC.b("locale", Locale.getDefault().getLanguage());
        Context context2 = this.c;
        xoVarC.b("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        xoVarC.b("application_build", Integer.toString(i2));
        return xoVarC.d();
    }
}
