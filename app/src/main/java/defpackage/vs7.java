package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vs7 {
    public final ys a;
    public final ys b;
    public final ys c;

    public vs7(ys ysVar, ys ysVar2, ys ysVar3) {
        this.a = ysVar;
        this.b = ysVar2;
        this.c = ysVar3;
    }

    public abstract ws7 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        ys ysVar = this.c;
        Class cls2 = (Class) ysVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        ysVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        ys ysVar = this.a;
        Method method = (Method) ysVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, vs7.class.getClassLoader()).getDeclaredMethod("read", vs7.class);
        ysVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        ys ysVar = this.b;
        Method method = (Method) ysVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, vs7.class);
        ysVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((ws7) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((ws7) this).e.readParcelable(ws7.class.getClassLoader());
    }

    public final xs7 h() {
        String string = ((ws7) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (xs7) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            e83.p("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            e83.p("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            e83.p("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            e83.p("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((ws7) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((ws7) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(xs7 xs7Var) {
        if (xs7Var == null) {
            ((ws7) this).e.writeString(null);
            return;
        }
        try {
            ((ws7) this).e.writeString(b(xs7Var.getClass()).getName());
            ws7 ws7VarA = a();
            try {
                d(xs7Var.getClass()).invoke(null, xs7Var, ws7VarA);
                Parcel parcel = ws7VarA.e;
                int i = ws7VarA.i;
                if (i >= 0) {
                    int i2 = ws7VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                e83.p("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                e83.p("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                e83.p("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                e83.p("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            e83.p(xs7Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
