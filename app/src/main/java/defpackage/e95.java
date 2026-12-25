package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e95 extends f28 implements wp3 {
    public final Object e;

    public e95(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 3);
        this.e = obj;
    }

    public static wp3 h(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof wp3 ? (wp3) iInterfaceQueryLocalInterface : new tm8(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    public static Object i(wp3 wp3Var) {
        if (wp3Var instanceof e95) {
            return ((e95) wp3Var).e;
        }
        IBinder iBinderAsBinder = wp3Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            int length = declaredFields.length;
            ev2.o(kq5.l(length, "Unexpected number of IObjectWrapper declared fields: ", new StringBuilder(String.valueOf(length).length() + 53)));
            return null;
        }
        ni9.e(field);
        if (field.isAccessible()) {
            ev2.o("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
