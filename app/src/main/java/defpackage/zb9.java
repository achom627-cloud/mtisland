package defpackage;

import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zb9 {
    public static final uu4 a;
    public static uu4 b;
    public static kt3 c;

    static {
        Object obj = null;
        a = new uu4(0, obj, obj, obj);
    }

    public static final kt3 a() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Photo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(19.0f, 5.0f);
        bj5Var.o(14.0f);
        bj5Var.h(5.0f, 19.0f);
        bj5Var.h(5.0f, 5.0f);
        bj5Var.g(14.0f);
        bj5Var.k(0.0f, -2.0f);
        bj5Var.h(5.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(21.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.C(bj5Var, 14.14f, 11.86f, -3.0f, 3.87f);
        bj5Var.h(9.0f, 13.14f);
        bj5Var.h(6.0f, 17.0f);
        bj5Var.g(12.0f);
        bj5Var.i(-3.86f, -5.14f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final Exception b(String str, FileNotFoundException fileNotFoundException) {
        int i;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            method.getClass();
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i + ".ce_available", "false");
            objInvoke.getClass();
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th) {
            fv9.a(fileNotFoundException, th);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new ie2(fileNotFoundException);
        } finally {
            file.delete();
        }
    }
}
