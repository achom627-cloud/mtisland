package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tj2 implements x83 {
    public final /* synthetic */ int U;

    @Override // defpackage.x83
    public final Object c() {
        Class<?> returnType;
        int i = this.U;
        y47 y47Var = y47.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return new Handler(Looper.getMainLooper());
            case 1:
                return a5a.k(Boolean.FALSE);
            case 2:
                List list = uo2.a;
                return mm7Var;
            case 3:
                return a5a.k(Boolean.FALSE);
            case 4:
                List list2 = np2.a;
                return mm7Var;
            case 5:
                i07 i07Var = bq2.a;
                return d92.a;
            case 6:
                return new ch2(0.0f);
            case 7:
                return Boolean.FALSE;
            case 8:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 9:
                try {
                    String[] strArr = n83.V;
                    Method method = (Method) n83.W.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 10:
                cx7[] cx7VarArrValues = cx7.values();
                cx7VarArrValues.getClass();
                return new gt2("io.ktor.util.date.WeekDay", cx7VarArrValues);
            case 11:
                wu4[] wu4VarArrValues = wu4.values();
                wu4VarArrValues.getClass();
                return new gt2("io.ktor.util.date.Month", wu4VarArrValues);
            case 12:
                g77 g77Var = kh3.a;
                ArrayList arrayList = new ArrayList();
                v47 v47Var = new v47();
                b27 b27Var = z47.e;
                w47 w47Var = w47.S1080P_16_9;
                b27 b27Var2 = z47.e;
                v47Var.a(hu4.f(y47Var, w47Var, b27Var2));
                arrayList.add(v47Var);
                v47 v47Var2 = new v47();
                w47 w47Var2 = w47.S720P_16_9;
                v47Var2.a(hu4.f(y47Var, w47Var2, b27Var2));
                arrayList.add(v47Var2);
                w47 w47Var3 = w47.MAXIMUM_16_9;
                arrayList.addAll(kh3.a(w47Var, w47Var3));
                w47 w47Var4 = w47.UHD;
                arrayList.addAll(kh3.a(w47Var, w47Var4));
                arrayList.addAll(kh3.a(w47Var, w47.S1440P_16_9));
                arrayList.addAll(kh3.a(w47Var, w47Var));
                arrayList.addAll(kh3.a(w47Var2, w47Var3));
                arrayList.addAll(kh3.a(w47Var2, w47Var4));
                arrayList.addAll(kh3.a(w47Var2, w47Var));
                w47 w47Var5 = w47.X_VGA;
                w47 w47Var6 = w47.MAXIMUM_4_3;
                arrayList.addAll(kh3.a(w47Var5, w47Var6));
                arrayList.addAll(kh3.a(w47.S1080P_4_3, w47Var6));
                return arrayList;
            case 13:
                ArrayList arrayList2 = new ArrayList();
                v47 v47Var3 = new v47();
                b27 b27Var3 = z47.e;
                w47 w47Var7 = w47.S1080P_16_9;
                b27 b27Var4 = z47.e;
                j33.u(v47Var3, hu4.f(y47Var, w47Var7, b27Var4), y47Var, w47Var7, b27Var4);
                v47 v47VarL = j33.l(arrayList2, v47Var3);
                v47VarL.a(hu4.f(y47Var, w47Var7, b27Var4));
                v47VarL.a(hu4.f(y47Var, w47.S1440P_16_9, b27Var4));
                arrayList2.add(v47VarL);
                v47 v47Var4 = new v47();
                v47Var4.a(hu4.f(y47Var, w47Var7, b27Var4));
                v47Var4.a(hu4.f(y47Var, w47.UHD, b27Var4));
                arrayList2.add(v47Var4);
                v47 v47Var5 = new v47();
                v47Var5.a(hu4.f(y47Var, w47Var7, b27Var4));
                j33.u(v47Var5, hu4.f(y47.V, w47Var7, b27Var4), y47Var, w47Var7, b27Var4);
                arrayList2.add(v47Var5);
                return arrayList2;
            case 14:
                i07 i07Var2 = rk3.a;
                return null;
            case 15:
                return new ch2(0.0f);
            case 16:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 17:
                return new wl1();
            case 18:
                return new ArrayList();
            case 19:
                return new ArrayList();
            case 20:
                return new LinkedHashMap();
            case 21:
                i07 i07Var3 = qq3.a;
                return 0;
            case 22:
                i07 i07Var4 = qq3.a;
                return Boolean.TRUE;
            case 23:
                da2 da2Var = af2.a;
                return yj4.a.Z;
            case 24:
                return (s06) wq7.a.getValue();
            case 25:
                ql1 ql1Var = nu3.a;
                return b92.a;
            case 26:
                i07 i07Var5 = ww3.a;
                return Boolean.FALSE;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                i07 i07Var6 = xw3.a;
                return null;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new ch2(48.0f);
            default:
                return mm7Var;
        }
    }

    public /* synthetic */ tj2(int i) {
        this.U = i;
    }
}
