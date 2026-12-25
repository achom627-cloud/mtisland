package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w7a {
    public static kt3 a;
    public static kt3 b;

    public static final Bundle a(ch5... ch5VarArr) {
        Bundle bundle = new Bundle(ch5VarArr.length);
        for (ch5 ch5Var : ch5VarArr) {
            String str = (String) ch5Var.U;
            Object obj = ch5Var.V;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        ev2.o(j33.o("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\""));
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    ev2.o(j33.o("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\""));
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Language", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.99f, 2.0f);
        bj5VarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        bj5VarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        bj5VarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        hi0.t(bj5VarI, 18.92f, 8.0f, -2.95f);
        bj5VarI.e(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
        bj5VarI.e(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 4.04f);
        bj5VarI.e(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
        bj5VarI.g(-3.82f);
        bj5VarI.e(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
        bj5VarI.c();
        bj5VarI.j(4.26f, 14.0f);
        bj5VarI.d(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        bj5VarI.m(0.1f, -1.36f, 0.26f, -2.0f);
        bj5VarI.g(3.38f);
        bj5VarI.e(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
        bj5VarI.m(0.06f, 1.34f, 0.14f, 2.0f);
        hi0.z(bj5VarI, 4.26f, 14.0f, 5.08f, 16.0f);
        bj5VarI.g(2.95f);
        bj5VarI.e(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
        bj5VarI.e(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
        hi0.y(bj5VarI, 8.03f, 8.0f, 5.08f, 8.0f);
        bj5VarI.e(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
        bj5VarI.d(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 19.96f);
        bj5VarI.e(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
        bj5VarI.g(3.82f);
        bj5VarI.e(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
        hi0.y(bj5VarI, 14.34f, 14.0f, 9.66f, 14.0f);
        bj5VarI.e(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
        bj5VarI.m(0.07f, -1.35f, 0.16f, -2.0f);
        bj5VarI.g(4.68f);
        bj5VarI.e(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
        bj5VarI.m(-0.07f, 1.34f, -0.16f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(14.59f, 19.56f);
        bj5VarI.e(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
        bj5VarI.g(2.95f);
        bj5VarI.e(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
        bj5VarI.c();
        bj5VarI.j(16.36f, 14.0f);
        bj5VarI.e(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
        bj5VarI.m(-0.06f, -1.34f, -0.14f, -2.0f);
        bj5VarI.g(3.38f);
        bj5VarI.e(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
        bj5VarI.m(-0.1f, 1.36f, -0.26f, 2.0f);
        bj5VarI.g(-3.38f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(12.0f, 4.0f, 12.0f, 1.0f);
        bj5VarK.h(8.0f, 5.0f);
        bj5VarK.i(4.0f, 4.0f);
        bj5VarK.h(12.0f, 6.0f);
        bj5VarK.e(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        bj5VarK.e(0.0f, 1.01f, -0.25f, 1.97f, -0.7f, 2.8f);
        bj5VarK.i(1.46f, 1.46f);
        bj5VarK.d(19.54f, 15.03f, 20.0f, 13.57f, 20.0f, 12.0f);
        bj5VarK.e(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 18.0f);
        bj5VarK.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        bj5VarK.e(0.0f, -1.01f, 0.25f, -1.97f, 0.7f, -2.8f);
        bj5VarK.h(5.24f, 7.74f);
        bj5VarK.d(4.46f, 8.97f, 4.0f, 10.43f, 4.0f, 12.0f);
        bj5VarK.e(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        bj5VarK.o(3.0f);
        bj5VarK.i(4.0f, -4.0f);
        bj5VarK.i(-4.0f, -4.0f);
        bj5VarK.o(3.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
