package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gm2 {
    public static final k6a b;
    public static final cn2 c;
    public static final sv4 d;
    public static Boolean e = null;
    public static String f = null;
    public static boolean g = false;
    public static int h = -1;
    public static Boolean i;
    public static final ThreadLocal j = new ThreadLocal();
    public static final bi k = new bi(8);
    public static final z09 l;
    public static pr9 m;
    public static wt9 n;
    public final Context a;

    static {
        int i2 = 28;
        l = new z09(i2);
        b = new k6a(i2);
        int i3 = 29;
        c = new cn2(i3);
        d = new sv4(i3);
    }

    public gm2(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (u69.c(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0250 A[Catch: all -> 0x0239, cm2 -> 0x023c, RemoteException -> 0x023f, TryCatch #10 {RemoteException -> 0x023f, cm2 -> 0x023c, all -> 0x0239, blocks: (B:89:0x022a, B:102:0x0271, B:104:0x0277, B:105:0x0280, B:106:0x0287, B:96:0x0242, B:97:0x024b, B:100:0x0250, B:101:0x0261, B:107:0x0288, B:108:0x0291, B:109:0x0292, B:110:0x029b, B:118:0x02ac), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:101:0x0261 A[Catch: all -> 0x0239, cm2 -> 0x023c, RemoteException -> 0x023f, TryCatch #10 {RemoteException -> 0x023f, cm2 -> 0x023c, all -> 0x0239, blocks: (B:89:0x022a, B:102:0x0271, B:104:0x0277, B:105:0x0280, B:106:0x0287, B:96:0x0242, B:97:0x024b, B:100:0x0250, B:101:0x0261, B:107:0x0288, B:108:0x0291, B:109:0x0292, B:110:0x029b, B:118:0x02ac), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0277 A[Catch: all -> 0x0239, cm2 -> 0x023c, RemoteException -> 0x023f, TryCatch #10 {RemoteException -> 0x023f, cm2 -> 0x023c, all -> 0x0239, blocks: (B:89:0x022a, B:102:0x0271, B:104:0x0277, B:105:0x0280, B:106:0x0287, B:96:0x0242, B:97:0x024b, B:100:0x0250, B:101:0x0261, B:107:0x0288, B:108:0x0291, B:109:0x0292, B:110:0x029b, B:118:0x02ac), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0280 A[Catch: all -> 0x0239, cm2 -> 0x023c, RemoteException -> 0x023f, TryCatch #10 {RemoteException -> 0x023f, cm2 -> 0x023c, all -> 0x0239, blocks: (B:89:0x022a, B:102:0x0271, B:104:0x0277, B:105:0x0280, B:106:0x0287, B:96:0x0242, B:97:0x024b, B:100:0x0250, B:101:0x0261, B:107:0x0288, B:108:0x0291, B:109:0x0292, B:110:0x029b, B:118:0x02ac), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0288 A[Catch: all -> 0x0239, cm2 -> 0x023c, RemoteException -> 0x023f, TryCatch #10 {RemoteException -> 0x023f, cm2 -> 0x023c, all -> 0x0239, blocks: (B:89:0x022a, B:102:0x0271, B:104:0x0277, B:105:0x0280, B:106:0x0287, B:96:0x0242, B:97:0x024b, B:100:0x0250, B:101:0x0261, B:107:0x0288, B:108:0x0291, B:109:0x0292, B:110:0x029b, B:118:0x02ac), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0292 A[Catch: all -> 0x0239, cm2 -> 0x023c, RemoteException -> 0x023f, TryCatch #10 {RemoteException -> 0x023f, cm2 -> 0x023c, all -> 0x0239, blocks: (B:89:0x022a, B:102:0x0271, B:104:0x0277, B:105:0x0280, B:106:0x0287, B:96:0x0242, B:97:0x024b, B:100:0x0250, B:101:0x0261, B:107:0x0288, B:108:0x0291, B:109:0x0292, B:110:0x029b, B:118:0x02ac), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:135:0x0312  */
    /* JADX WARN: Code duplicated, block: B:136:0x0318  */
    /* JADX WARN: Code duplicated, block: B:139:0x0321  */
    /* JADX WARN: Code duplicated, block: B:144:0x0332 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:5:0x0042, B:9:0x00b9, B:16:0x00c5, B:19:0x00cb, B:31:0x00f8, B:119:0x02ad, B:120:0x02b4, B:128:0x02c3, B:130:0x02eb, B:132:0x02fa, B:142:0x032a, B:143:0x0331, B:123:0x02b7, B:124:0x02b8, B:125:0x02bf, B:144:0x0332, B:145:0x0352, B:146:0x0353, B:147:0x03a4), top: B:159:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00cb A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, blocks: (B:5:0x0042, B:9:0x00b9, B:16:0x00c5, B:19:0x00cb, B:31:0x00f8, B:119:0x02ad, B:120:0x02b4, B:128:0x02c3, B:130:0x02eb, B:132:0x02fa, B:142:0x032a, B:143:0x0331, B:123:0x02b7, B:124:0x02b8, B:125:0x02bf, B:144:0x0332, B:145:0x0352, B:146:0x0353, B:147:0x03a4), top: B:159:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:36:0x0103 A[Catch: all -> 0x029c, TryCatch #11 {all -> 0x029c, blocks: (B:34:0x00fd, B:36:0x0103, B:37:0x0105), top: B:165:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0108 A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TRY_ENTER, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:41:0x010f A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0148 A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TRY_ENTER, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c9 A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d4 A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:83:0x020b A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:85:0x021e A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0226 A[Catch: all -> 0x0183, cm2 -> 0x0188, RemoteException -> 0x018d, TRY_LEAVE, TryCatch #11 {RemoteException -> 0x018d, cm2 -> 0x0188, all -> 0x0183, blocks: (B:33:0x00fc, B:39:0x0108, B:41:0x010f, B:42:0x0142, B:46:0x0148, B:48:0x0150, B:50:0x0154, B:51:0x0162, B:58:0x016d, B:66:0x01a7, B:68:0x01af, B:69:0x01b6, B:70:0x01bd, B:65:0x0192, B:73:0x01c0, B:74:0x01c1, B:75:0x01c8, B:76:0x01c9, B:77:0x01d0, B:80:0x01d3, B:81:0x01d4, B:83:0x020b, B:85:0x021e, B:87:0x0226), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0242 A[Catch: all -> 0x0239, cm2 -> 0x023c, RemoteException -> 0x023f, TryCatch #10 {RemoteException -> 0x023f, cm2 -> 0x023c, all -> 0x0239, blocks: (B:89:0x022a, B:102:0x0271, B:104:0x0277, B:105:0x0280, B:106:0x0287, B:96:0x0242, B:97:0x024b, B:100:0x0250, B:101:0x0261, B:107:0x0288, B:108:0x0291, B:109:0x0292, B:110:0x029b, B:118:0x02ac), top: B:161:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:98:0x024c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [fm2] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context] */
    public static gm2 c(Context context, fm2 fm2Var, String str) throws cm2 {
        ?? r7;
        int i2;
        gm2 gm2Var;
        Cursor cursor;
        int i3;
        Boolean bool;
        pr9 pr9VarH;
        int i4;
        wp3 wp3VarI;
        Object objI;
        cn9 cn9Var;
        wt9 wt9Var;
        cn9 cn9Var2;
        boolean z;
        wp3 wp3VarI2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new cm2("null application Context");
        }
        ThreadLocal threadLocal = j;
        cn9 cn9Var3 = (cn9) threadLocal.get();
        cn9 cn9Var4 = new cn9();
        threadLocal.set(cn9Var4);
        bi biVar = k;
        Long l2 = (Long) biVar.get();
        long jLongValue = l2.longValue();
        try {
            biVar.set(Long.valueOf(SystemClock.uptimeMillis()));
            em2 em2VarF = fm2Var.f(context, str, l);
            int i5 = em2VarF.a;
            int i6 = em2VarF.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i5).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i6).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i6);
            Log.i("DynamiteModule", sb.toString());
            int i7 = em2VarF.c;
            if (i7 != 0) {
                if (i7 != -1) {
                    if (i7 == 1 || em2VarF.b != 0) {
                        if (i7 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                            gm2 gm2Var2 = new gm2(applicationContext);
                            if (jLongValue == 0) {
                                biVar.remove();
                            } else {
                                biVar.set(l2);
                            }
                            cursor2 = cn9Var4.a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(cn9Var3);
                            return gm2Var2;
                        }
                        if (i7 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i7).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i7);
                            throw new cm2(sb2.toString());
                        }
                        try {
                            try {
                                i3 = em2VarF.b;
                                try {
                                    try {
                                        try {
                                            synchronized (gm2.class) {
                                                try {
                                                    if (e(context)) {
                                                        throw new cm2("Remote loading disabled");
                                                    }
                                                    bool = e;
                                                    if (bool != null) {
                                                        throw new cm2("Failed to determine which loading route to use.");
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                                        sb3.append("Selected remote version of ");
                                                        sb3.append(str);
                                                        sb3.append(", version >= ");
                                                        sb3.append(i3);
                                                        Log.i("DynamiteModule", sb3.toString());
                                                        synchronized (gm2.class) {
                                                            wt9Var = n;
                                                        }
                                                        if (wt9Var != null) {
                                                            throw new cm2("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        cn9Var2 = (cn9) threadLocal.get();
                                                        if (cn9Var2 != null || cn9Var2.a == null) {
                                                            throw new cm2("No result cursor");
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = cn9Var2.a;
                                                        new e95(null);
                                                        synchronized (gm2.class) {
                                                            z = h >= 2;
                                                        }
                                                        if (z) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            wp3VarI2 = wt9Var.j(new e95(applicationContext2), str, i3, new e95(cursor3));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            wp3VarI2 = wt9Var.i(new e95(applicationContext2), str, i3, new e95(cursor3));
                                                        }
                                                        Context context2 = (Context) e95.i(wp3VarI2);
                                                        if (context2 == null) {
                                                            throw new cm2("Failed to get module context");
                                                        }
                                                        gm2Var = new gm2(context2);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i3);
                                                        Log.i("DynamiteModule", sb4.toString());
                                                        pr9VarH = h(context);
                                                        if (pr9VarH != null) {
                                                            throw new cm2("Failed to create IDynamiteLoader.");
                                                        }
                                                        Parcel parcelB = pr9VarH.b(pr9VarH.d(), 6);
                                                        i4 = parcelB.readInt();
                                                        parcelB.recycle();
                                                        if (i4 >= 3) {
                                                            cn9Var = (cn9) threadLocal.get();
                                                            if (cn9Var != null) {
                                                                throw new cm2("No cached result cursor holder");
                                                            }
                                                            wp3VarI = pr9VarH.l(new e95(context), str, i3, new e95(cn9Var.a));
                                                        } else if (i4 == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            wp3VarI = pr9VarH.j(new e95(context), str, i3);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            wp3VarI = pr9VarH.i(new e95(context), str, i3);
                                                        }
                                                        objI = e95.i(wp3VarI);
                                                        if (objI != null) {
                                                            throw new cm2("Failed to load remote module.");
                                                        }
                                                        gm2Var = new gm2((Context) objI);
                                                    }
                                                    if (jLongValue == 0) {
                                                        k.remove();
                                                    } else {
                                                        k.set(l2);
                                                    }
                                                    cursor = cn9Var4.a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    j.set(cn9Var3);
                                                    return gm2Var;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (RemoteException e2) {
                                        e = e2;
                                        throw new cm2("Failed to load remote module.", e);
                                    } catch (cm2 e3) {
                                        throw e3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        throw new cm2("Failed to load remote module.", th);
                                    }
                                } catch (RemoteException e4) {
                                    e = e4;
                                    throw new cm2("Failed to load remote module.", e);
                                } catch (cm2 e5) {
                                    throw e5;
                                } catch (Throwable th4) {
                                    th = th4;
                                    throw new cm2("Failed to load remote module.", th);
                                }
                            } catch (cm2 e6) {
                                e = e6;
                                r7 = biVar;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i2 = em2VarF.a;
                                if (i2 != 0 || fm2Var.f(r7, str, new ko6(i2)).c != -1) {
                                    throw new cm2("Remote load failed. No local fallback found.", e);
                                }
                                Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                                gm2Var = new gm2(applicationContext);
                            }
                        } catch (cm2 e7) {
                            e = e7;
                            r7 = context;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i2 = em2VarF.a;
                            if (i2 != 0) {
                            }
                            throw new cm2("Remote load failed. No local fallback found.", e);
                        }
                    }
                } else if (em2VarF.a != 0) {
                    i7 = -1;
                    if (i7 == 1) {
                    }
                    if (i7 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                        gm2 gm2Var3 = new gm2(applicationContext);
                        if (jLongValue == 0) {
                            biVar.remove();
                        } else {
                            biVar.set(l2);
                        }
                        cursor2 = cn9Var4.a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(cn9Var3);
                        return gm2Var3;
                    }
                    if (i7 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i7).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i7);
                        throw new cm2(sb7.toString());
                    }
                    i3 = em2VarF.b;
                    synchronized (gm2.class) {
                        if (e(context)) {
                            throw new cm2("Remote loading disabled");
                        }
                        bool = e;
                        if (bool != null) {
                            throw new cm2("Failed to determine which loading route to use.");
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i3);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (gm2.class) {
                                wt9Var = n;
                                if (wt9Var != null) {
                                    throw new cm2("DynamiteLoaderV2 was not cached.");
                                }
                                cn9Var2 = (cn9) threadLocal.get();
                                if (cn9Var2 != null) {
                                }
                                throw new cm2("No result cursor");
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i3).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i3);
                        Log.i("DynamiteModule", sb9.toString());
                        pr9VarH = h(context);
                        if (pr9VarH != null) {
                            throw new cm2("Failed to create IDynamiteLoader.");
                        }
                        Parcel parcelB2 = pr9VarH.b(pr9VarH.d(), 6);
                        i4 = parcelB2.readInt();
                        parcelB2.recycle();
                        if (i4 >= 3) {
                            cn9Var = (cn9) threadLocal.get();
                            if (cn9Var != null) {
                                throw new cm2("No cached result cursor holder");
                            }
                            wp3VarI = pr9VarH.l(new e95(context), str, i3, new e95(cn9Var.a));
                        } else if (i4 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            wp3VarI = pr9VarH.j(new e95(context), str, i3);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            wp3VarI = pr9VarH.i(new e95(context), str, i3);
                        }
                        objI = e95.i(wp3VarI);
                        if (objI != null) {
                            throw new cm2("Failed to load remote module.");
                        }
                        gm2Var = new gm2((Context) objI);
                        if (jLongValue == 0) {
                            k.remove();
                        } else {
                            k.set(l2);
                        }
                        cursor = cn9Var4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        j.set(cn9Var3);
                        return gm2Var;
                    }
                }
            }
            int i8 = em2VarF.a;
            int i9 = em2VarF.b;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i8).length() + 23 + String.valueOf(i9).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i8);
            sb10.append(" and remote version is ");
            sb10.append(i9);
            sb10.append(".");
            throw new cm2(sb10.toString());
        } catch (Throwable th5) {
            if (jLongValue == 0) {
                k.remove();
            } else {
                k.set(l2);
            }
            Cursor cursor4 = cn9Var4.a;
            if (cursor4 != null) {
                cursor4.close();
            }
            j.set(cn9Var3);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009c A[Catch: all -> 0x003b, TryCatch #8 {all -> 0x003b, blocks: (B:10:0x002b, B:12:0x0037, B:49:0x00a5, B:17:0x0040, B:19:0x0046, B:21:0x004c, B:26:0x0053, B:28:0x0057, B:31:0x0060, B:33:0x0068, B:36:0x006f, B:40:0x0084, B:41:0x008c, B:39:0x0076, B:44:0x008f, B:47:0x0092, B:48:0x009c, B:18:0x0043), top: B:144:0x002b, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0175  */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        int i2;
        Cursor cursor;
        try {
            synchronized (gm2.class) {
                Boolean bool = e;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (cm2 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (g) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z, true);
                                                String str2 = f;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderD = um8.d();
                                                    if (classLoaderD == null) {
                                                        String str3 = f;
                                                        ni9.e(str3);
                                                        classLoaderD = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    }
                                                    g(classLoaderD);
                                                    declaredField.set(null, classLoaderD);
                                                    e = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (cm2 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                e = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (cm2 e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                pr9 pr9VarH = h(context);
                try {
                    if (pr9VarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelB = pr9VarH.b(pr9VarH.d(), 6);
                        int i3 = parcelB.readInt();
                        parcelB.recycle();
                        if (i3 >= 3) {
                            ThreadLocal threadLocal = j;
                            cn9 cn9Var = (cn9) threadLocal.get();
                            if (cn9Var != null && (cursor = cn9Var.a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) e95.i(pr9VarH.k(new e95(context), str, z, ((Long) k.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i2 = cursor3.getInt(0);
                                        if (i2 > 0) {
                                            cn9 cn9Var2 = (cn9) threadLocal.get();
                                            if (cn9Var2 == null || cn9Var2.a != null) {
                                                z2 = false;
                                            } else {
                                                cn9Var2.a = cursor3;
                                            }
                                            cursor2 = z2 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e4) {
                                    remoteException = e4;
                                    cursor2 = cursor3;
                                    String message2 = remoteException.getMessage();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb3.append("Failed to retrieve remote module version: ");
                                    sb3.append(message2);
                                    Log.w("DynamiteModule", sb3.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i3 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            e95 e95Var = new e95(context);
                            Parcel parcelD = pr9VarH.d();
                            rq8.b(parcelD, e95Var);
                            parcelD.writeString(str);
                            parcelD.writeInt(z ? 1 : 0);
                            Parcel parcelB2 = pr9VarH.b(parcelD, 5);
                            i2 = parcelB2.readInt();
                            parcelB2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            e95 e95Var2 = new e95(context);
                            Parcel parcelD2 = pr9VarH.d();
                            rq8.b(parcelD2, e95Var2);
                            parcelD2.writeString(str);
                            parcelD2.writeInt(z ? 1 : 0);
                            Parcel parcelB3 = pr9VarH.b(parcelD2, 3);
                            i2 = parcelB3.readInt();
                            parcelB3.recycle();
                        }
                        return i2;
                    } catch (RemoteException e5) {
                        remoteException = e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                ni9.e(context);
                throw th5;
            } catch (Exception e6) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e6);
                throw th5;
            }
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(i)) {
            return true;
        }
        boolean z = false;
        if (i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 268435456);
            if (cf3.b.c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            i = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                g = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a A[PHI: r3
      0x013a: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:58:0x00f1, B:83:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Exception exc;
        Throwable th;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) k.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i2 = 0; i2 < count; i2++) {
                                    if (!cursorQuery.moveToPosition(i2)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i3 = 0; i3 < columnCount; i3++) {
                                        int type = cursorQuery.getType(i3);
                                        if (type == 0) {
                                            objArr[i3] = null;
                                        } else if (type == 1) {
                                            objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                                        } else if (type == 2) {
                                            objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                                        } else if (type == 3) {
                                            objArr[i3] = cursorQuery.getString(i3);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i3] = cursorQuery.getBlob(i3);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i4 = matrixCursor.getInt(0);
                            if (i4 > 0) {
                                synchronized (gm2.class) {
                                    try {
                                        f = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            h = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = matrixCursor.getInt(columnIndex2) != 0;
                                            g = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                cn9 cn9Var = (cn9) j.get();
                                if (cn9Var == null || cn9Var.a != null) {
                                    z4 = false;
                                } else {
                                    cn9Var.a = matrixCursor;
                                }
                                z5 = z3;
                                matrixCursor2 = z4 ? null : matrixCursor;
                            }
                            if (z2 && z5) {
                                throw new cm2("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i4;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof cm2) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new cm2(sb.toString(), exc);
                    } catch (Throwable th6) {
                        th = th6;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th;
                        }
                        matrixCursor2.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new cm2("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e3) {
            exc = e3;
        }
    }

    public static void g(ClassLoader classLoader) throws cm2 {
        try {
            wt9 wt9Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                wt9Var = iInterfaceQueryLocalInterface instanceof wt9 ? (wt9) iInterfaceQueryLocalInterface : new wt9(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
            }
            n = wt9Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new cm2("Failed to instantiate dynamite loader", e2);
        }
    }

    public static pr9 h(Context context) {
        pr9 pr9Var;
        synchronized (gm2.class) {
            pr9 pr9Var2 = m;
            if (pr9Var2 != null) {
                return pr9Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    pr9Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    pr9Var = iInterfaceQueryLocalInterface instanceof pr9 ? (pr9) iInterfaceQueryLocalInterface : new pr9(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (pr9Var != null) {
                    m = pr9Var;
                    return pr9Var;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new cm2("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
