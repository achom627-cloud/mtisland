package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fu7 extends hu7 {
    public static fu7 c;
    public static final m7a d = new m7a(25);
    public final Application b;

    public fu7(Application application) {
        this.b = application;
    }

    @Override // defpackage.hu7, defpackage.gu7
    public final cu7 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        b66.o("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // defpackage.hu7, defpackage.gu7
    public final cu7 b(Class cls, gx4 gx4Var) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) gx4Var.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!ti.class.isAssignableFrom(cls)) {
            return b7a.b(cls);
        }
        ev2.o("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final cu7 d(Class cls, Application application) {
        if (!ti.class.isAssignableFrom(cls)) {
            return b7a.b(cls);
        }
        try {
            cu7 cu7Var = (cu7) cls.getConstructor(Application.class).newInstance(application);
            cu7Var.getClass();
            return cu7Var;
        } catch (IllegalAccessException e) {
            b66.i("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            b66.i("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            b66.i("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            b66.i("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
