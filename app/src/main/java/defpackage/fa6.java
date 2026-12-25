package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fa6 implements mv, jr7, wq1, dc1, wh7, v93, sp3, jb5 {
    public static final fa6 Z;
    public static final fa6 a0;
    public static final fa6 b0;
    public static final fa6 c0;
    public static final fa6 d0;
    public static final fa6 e0;
    public final /* synthetic */ int U;
    public static final fa6 V = new fa6(1);
    public static final fa6 W = new fa6(2);
    public static final fa6 X = new fa6(3);
    public static final /* synthetic */ fa6 Y = new fa6(4);
    public static final fa6 f0 = new fa6(6);
    public static final fa6 g0 = new fa6(7);
    public static final fa6 h0 = new fa6(8);
    public static final /* synthetic */ fa6 i0 = new fa6(9);
    public static final /* synthetic */ fa6 j0 = new fa6(27);
    public static final /* synthetic */ fa6 k0 = new fa6(29);

    static {
        int i = 5;
        Z = new fa6(i);
        a0 = new fa6(i);
        b0 = new fa6(i);
        c0 = new fa6(i);
        d0 = new fa6(i);
        e0 = new fa6(i);
    }

    public /* synthetic */ fa6(int i) {
        this.U = i;
    }

    public static final boolean b(aj5 aj5Var) {
        aj5 aj5Var2 = l56.Z;
        return !y27.m(aj5Var.b(), ".class", true);
    }

    public static final ArrayList c(n83 n83Var, String str) throws IOException {
        fa6 fa6Var = bn6.c;
        Cursor cursorY = n83Var.y(str);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorY.moveToNext()) {
                JSONObject jSONObject = new JSONObject();
                int columnCount = cursorY.getColumnCount();
                for (int i = 0; i < columnCount; i++) {
                    String columnName = cursorY.getColumnName(i);
                    int type = cursorY.getType(i);
                    if (type == 1) {
                        jSONObject.put(columnName, cursorY.getLong(i));
                    } else if (type == 2) {
                        jSONObject.put(columnName, cursorY.getDouble(i));
                    } else if (type == 3) {
                        jSONObject.put(columnName, cursorY.getString(i));
                    } else if (type != 4) {
                        jSONObject.put(columnName, JSONObject.NULL);
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        fa6 fa6Var2 = bn6.c;
                        byte[] blob = cursorY.getBlob(i);
                        blob.getClass();
                        jSONObject.put(columnName, jSONObject2.put("$blob", Base64.encodeToString(blob, 2)));
                    }
                }
                arrayList.add(jSONObject);
            }
            cursorY.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ip8.a(cursorY, th);
                throw th2;
            }
        }
    }

    public static ft1 e(int i) {
        if (i == 0) {
            return ft1.W;
        }
        if (i == 1) {
            return ft1.X;
        }
        if (i != 2) {
            return i != 3 ? ft1.a0 : ft1.Y;
        }
        return ft1.Z;
    }

    public static long f(n83 n83Var, String str, JSONObject jSONObject, Set set) throws JSONException, IOException {
        Cursor cursorY = n83Var.y("PRAGMA table_info(`" + str + "`)");
        try {
            int columnIndexOrThrow = cursorY.getColumnIndexOrThrow("name");
            sm6 sm6Var = new sm6();
            while (cursorY.moveToNext()) {
                String string = cursorY.getString(columnIndexOrThrow);
                string.getClass();
                sm6Var.add(string);
            }
            sm6 sm6VarA = wm6.a(sm6Var);
            cursorY.close();
            ContentValues contentValues = new ContentValues();
            Iterator<String> itKeys = jSONObject.keys();
            itKeys.getClass();
            while (true) {
                if (!itKeys.hasNext()) {
                    str.getClass();
                    return n83Var.U.insertWithOnConflict(str, null, contentValues, 5);
                }
                String next = itKeys.next();
                if (sm6VarA.U.containsKey(next) && !set.contains(next)) {
                    Object obj = jSONObject.get(next);
                    if (oz3.d(obj, JSONObject.NULL)) {
                        contentValues.putNull(next);
                    } else if (obj instanceof JSONObject) {
                        String strOptString = ((JSONObject) obj).optString("$blob");
                        strOptString.getClass();
                        String str2 = strOptString.length() > 0 ? strOptString : null;
                        if (str2 != null) {
                            fa6 fa6Var = bn6.c;
                            byte[] bArrDecode = Base64.decode(str2, 2);
                            bArrDecode.getClass();
                            contentValues.put(next, bArrDecode);
                        }
                    } else if (obj instanceof Integer) {
                        contentValues.put(next, Long.valueOf(((Number) obj).intValue()));
                    } else if (obj instanceof Long) {
                        contentValues.put(next, (Long) obj);
                    } else if (obj instanceof Double) {
                        contentValues.put(next, (Double) obj);
                    } else if (obj instanceof Boolean) {
                        contentValues.put(next, Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L));
                    } else if (obj instanceof String) {
                        contentValues.put(next, (String) obj);
                    } else {
                        contentValues.put(next, obj.toString());
                    }
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ip8.a(cursorY, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.sp3
    public eg4 a(String str) {
        return nz4.U;
    }

    @Override // defpackage.wh7, defpackage.v93
    public Object apply(Object obj) {
        switch (this.U) {
            case 9:
                return (byte[]) obj;
            case 16:
                return obj;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return (byte[]) obj;
            default:
                return ((tg9) obj).b();
        }
    }

    @Override // defpackage.mv
    public int d() {
        return 1;
    }

    @Override // defpackage.jr7
    public Object n(u24 u24Var, float f) {
        return Float.valueOf(a34.d(u24Var) * f);
    }

    @Override // defpackage.jb5
    public /* synthetic */ void o(Exception exc) {
        my2[] my2VarArr = pd5.a;
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dc1
    public void p(cn3 cn3Var, e67 e67Var) {
        rp1 rp1Var = null;
        switch (this.U) {
            case 6:
                cn3Var.getClass();
                cn3Var.X.f(ho3.j, new l16((o93) e67Var, rp1Var, 1));
                break;
            default:
                cn3Var.getClass();
                cn3Var.X.f(ho3.j, new l16((o93) e67Var, rp1Var, 2));
                break;
        }
    }
}
