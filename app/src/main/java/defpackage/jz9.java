package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jz9 {
    public static int a(Context context, String str) {
        if (str == null) {
            b66.d("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new o75(context).a.areNotificationsEnabled() ? 0 : -1;
    }

    public static Parcelable b(Parcel parcel, int i, Parcelable.Creator creator) {
        int iN = n(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iN);
        return parcelable;
    }

    public static String c(Parcel parcel, int i) {
        int iN = n(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iN);
        return string;
    }

    public static String[] d(Parcel parcel, int i) {
        int iN = n(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iN);
        return strArrCreateStringArray;
    }

    public static Object[] e(Parcel parcel, int i, Parcelable.Creator creator) {
        int iN = n(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iN);
        return objArrCreateTypedArray;
    }

    public static ArrayList f(Parcel parcel, int i, Parcelable.Creator creator) {
        int iN = n(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iN);
        return arrayListCreateTypedArrayList;
    }

    public static void g(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new ii1(kq5.l(i, "Overread allowed size end=", new StringBuilder(String.valueOf(i).length() + 26)), parcel);
        }
    }

    public static final float h(ix4 ix4Var, ix4 ix4Var2, float f) {
        int iNextInt;
        int i;
        ix4Var.getClass();
        ix4Var2.getClass();
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f).toString());
        }
        Iterator it = xu9.i(0, ix4Var.b).iterator();
        while (true) {
            if (!((nx3) it).X) {
                b66.l("Collection contains no element matching the predicate.");
                return 0.0f;
            }
            iNextInt = ((m91) it).nextInt();
            float fB = ix4Var.b(iNextInt);
            i = iNextInt + 1;
            float fB2 = ix4Var.b(i % ix4Var.b);
            if (fB2 >= fB) {
                if (fB <= f && f <= fB2) {
                    break;
                }
            } else if (f >= fB || f <= fB2) {
                break;
            }
        }
        int i2 = i % ix4Var.b;
        float fC = qq7.c(ix4Var.b(i2) - ix4Var.b(iNextInt));
        return qq7.c((qq7.c(ix4Var2.b(i2) - ix4Var2.b(iNextInt)) * (fC < 0.001f ? 0.5f : qq7.c(f - ix4Var.b(iNextInt)) / fC)) + ix4Var2.b(iNextInt));
    }

    public static final float i(float f, float f2) {
        float fAbs = Math.abs(f - f2);
        return Math.min(fAbs, 1.0f - fAbs);
    }

    public static boolean j(Parcel parcel, int i) {
        t(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder k(Parcel parcel, int i) {
        int iN = n(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iN);
        return strongBinder;
    }

    public static int l(Parcel parcel, int i) {
        t(parcel, i, 4);
        return parcel.readInt();
    }

    public static long m(Parcel parcel, int i) {
        t(parcel, i, 8);
        return parcel.readLong();
    }

    public static int n(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static Intent o(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str) {
        return Build.VERSION.SDK_INT >= 33 ? context.registerReceiver(broadcastReceiver, intentFilter, str, null, 2) : context.registerReceiver(broadcastReceiver, intentFilter, str, null, 0);
    }

    public static void p(Activity activity, String[] strArr, int i) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (TextUtils.isEmpty(strArr[i2])) {
                ev2.o(kq5.q(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (!hashSet.contains(Integer.valueOf(i4))) {
                    strArr2[i3] = strArr[i4];
                    i3++;
                }
            }
        }
        activity.requestPermissions(strArr, i);
    }

    public static void q(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + n(parcel, i));
    }

    public static int r(Parcel parcel) {
        int i = parcel.readInt();
        int iN = n(parcel, i);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new ii1("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iN + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i2).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new ii1(sb.toString(), parcel);
    }

    public static final void s(ix4 ix4Var) {
        ix4Var.getClass();
        int i = ix4Var.b;
        if (i == 0) {
            b66.l("FloatList is empty.");
            return;
        }
        float f = ix4Var.a[i - 1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            float fB = ix4Var.b(i2);
            if (fB < 0.0f || fB >= 1.0f) {
                ev2.g("FloatMapping - Progress outside of range: ".concat(ix4.c(ix4Var, 31)));
                return;
            }
            if (i(fB, f) <= 1.0E-4f) {
                ev2.g("FloatMapping - Progress repeats a value: ".concat(ix4.c(ix4Var, 31)));
                return;
            } else if (fB < f && (i3 = i3 + 1) > 1) {
                ev2.g("FloatMapping - Progress wraps more than once: ".concat(ix4.c(ix4Var, 31)));
                return;
            } else {
                i2++;
                f = fB;
            }
        }
    }

    public static void t(Parcel parcel, int i, int i2) {
        int iN = n(parcel, i);
        if (iN == i2) {
            return;
        }
        String hexString = Integer.toHexString(iN);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iN).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iN);
        throw new ii1(kq5.r(sb, " (0x", hexString, ")"), parcel);
    }
}
