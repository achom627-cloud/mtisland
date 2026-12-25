package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oj0 implements f95 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [gb] */
    /* JADX WARN: Type inference failed for: r4v0, types: [kr2] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.f95
    public final void a(Object obj) {
        pj0 pj0Var;
        ?? r1;
        uj0 uj0Var;
        kl0 kl0Var;
        ?? arrayList;
        int i;
        switch (this.a) {
            case 0:
                List list = (List) obj;
                if (!((pj0) this.b).l.get() || (r1 = (pj0Var = (pj0) this.b).f) == 0 || (uj0Var = pj0Var.g) == null || (kl0Var = pj0Var.i) == null) {
                    return;
                }
                if (list != null) {
                    arrayList = new ArrayList(ye1.r(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ji0) it.next()).a());
                    }
                } else {
                    arrayList = kr2.U;
                }
                try {
                    List list2 = ((pj0) this.b).k;
                    Iterable<String> iterableM0 = ((AtomicBoolean) r1.k).get() ? kr2.U : df1.m0(r1.d(arrayList));
                    ArrayList arrayList2 = new ArrayList(ye1.r(iterableM0, 10));
                    for (String str : iterableM0) {
                        str.getClass();
                        arrayList2.add(z9a.a(str, null, null));
                    }
                    Set setD = wm6.d(df1.r0(list2), df1.r0(arrayList2));
                    if (!setD.isEmpty() && kl0Var.f(uj0Var.c(), setD)) {
                        cba.g("CameraPresencePrvdr", "Camera removal update invalid. Aborting.");
                        return;
                    }
                } catch (Exception e) {
                    cba.h("CameraPresencePrvdr", "Failed to interrogate camera factory. Falling back to full update.", e);
                }
                try {
                    r1.l(arrayList);
                    Set<String> setH = r1.h();
                    ArrayList arrayList3 = new ArrayList(ye1.r(setH, 10));
                    for (String str2 : setH) {
                        str2.getClass();
                        arrayList3.add(z9a.a(str2, null, null));
                    }
                    if (arrayList3.equals(((pj0) this.b).k)) {
                        return;
                    }
                    pj0 pj0Var2 = (pj0) this.b;
                    List listM0 = df1.m0(pj0Var2.k);
                    if (arrayList3.equals(listM0)) {
                        return;
                    }
                    synchronized (pj0Var2.d) {
                        i = 0;
                        if (pj0Var2.e != null) {
                            cba.b("CameraPresencePrvdr", "Camera list updated. Cancelling any pending retries.");
                            ScheduledFuture scheduledFuture = pj0Var2.e;
                            scheduledFuture.getClass();
                            scheduledFuture.cancel(false);
                            pj0Var2.e = null;
                        }
                        break;
                    }
                    Set setR0 = df1.r0(listM0);
                    Set setR1 = df1.r0(arrayList3);
                    Set setD2 = wm6.d(setR1, setR0);
                    Set setD3 = wm6.d(setR0, setR1);
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList(ye1.r(arrayList3, 10));
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        arrayList5.add(((ji0) obj2).a());
                    }
                    try {
                        Iterator it2 = setD3.iterator();
                        while (it2.hasNext()) {
                            pj0Var2.c(((ji0) it2.next()).a());
                        }
                        uj0 uj0Var2 = pj0Var2.g;
                        if (uj0Var2 != null) {
                            cba.b("CameraPresencePrvdr", "Updating CameraRepository...");
                            uj0Var2.a(arrayList5);
                            arrayList4.add(uj0Var2);
                            cba.b("CameraPresencePrvdr", "CameraRepository updated successfully.");
                        }
                        if (!pj0Var2.m.isEmpty()) {
                            cba.b("CameraPresencePrvdr", "Updating " + pj0Var2.m.size() + " dependent listeners...");
                            for (zy3 zy3Var : pj0Var2.m) {
                                zy3Var.a(arrayList5);
                                arrayList4.add(zy3Var);
                            }
                        }
                        pj0Var2.k = arrayList3;
                        Iterator it3 = setD2.iterator();
                        while (it3.hasNext()) {
                            pj0Var2.a(((ji0) it3.next()).a());
                        }
                        pj0Var2.b(setD2, setD3);
                        return;
                    } catch (Exception e2) {
                        cba.d("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e2);
                        ArrayList arrayList6 = new ArrayList(ye1.r(listM0, 10));
                        Iterator it4 = listM0.iterator();
                        while (it4.hasNext()) {
                            arrayList6.add(((ji0) it4.next()).a());
                        }
                        Iterator it5 = new y66(arrayList4).iterator();
                        while (true) {
                            x66 x66Var = (x66) it5;
                            if (!((ListIterator) x66Var.V).hasPrevious()) {
                                Iterator it6 = setD3.iterator();
                                while (it6.hasNext()) {
                                    pj0Var2.a(((ji0) it6.next()).a());
                                }
                                Iterator it7 = setD2.iterator();
                                while (it7.hasNext()) {
                                    pj0Var2.c(((ji0) it7.next()).a());
                                }
                                return;
                            }
                            zy3 zy3Var2 = (zy3) ((ListIterator) x66Var.V).previous();
                            try {
                                zy3Var2.a(arrayList6);
                            } catch (Exception e3) {
                                cba.d("CameraPresencePrvdr", "Failed to rollback listener: " + zy3Var2, e3);
                            }
                        }
                    }
                } catch (Exception e4) {
                    cba.h("CameraPresencePrvdr", "CameraFactory failed to update. The camera list may be stale until the next update.", e4);
                    return;
                }
                break;
            default:
                ((on1) this.b).accept(obj);
                return;
        }
    }

    @Override // defpackage.f95
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                th.getClass();
                pj0 pj0Var = (pj0) this.b;
                if (pj0Var.l.get()) {
                    cba.d("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", th);
                    jl5 jl5Var = pj0Var.h;
                    if (jl5Var != null) {
                        jl5Var.a();
                    }
                    break;
                }
                break;
            default:
                cba.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
                break;
        }
    }
}
