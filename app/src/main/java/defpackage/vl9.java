package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vl9 implements jx5 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ vl9(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.jx5
    public final Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((uu4) obj).P("FIREBASE_ML_SDK", new as2("json"), g68.e0);
            case 1:
                return ((uu4) obj).P("FIREBASE_ML_SDK", new as2("proto"), fa6.i0);
            case 2:
                return ((uu4) obj).P("FIREBASE_ML_SDK", new as2("json"), new k6a(29));
            case 3:
                return ((uu4) obj).P("FIREBASE_ML_SDK", new as2("proto"), new tm9(29));
            default:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new a04("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new a04(kq5.o("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new a04(kq5.o("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new a04(hi0.k("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new a04(hi0.k("Could not instantiate ", str), e4);
                }
        }
    }
}
