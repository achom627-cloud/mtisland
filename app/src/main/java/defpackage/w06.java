package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w06 {
    public static final /* synthetic */ int f = 0;
    public final t06 a;
    public final lc0 b = l69.a(e69.h(e7a.a(), new lr1(g68.X, 2)));
    public final i86 c;
    public final cj1 d;
    public volatile /* synthetic */ int e;

    static {
        AtomicIntegerFieldUpdater.newUpdater(w06.class, "e");
    }

    public w06(t06 t06Var) {
        this.a = t06Var;
        jh jhVar = new jh();
        jhVar.b = new WeakReference(this);
        jhVar.c = new hh(jhVar, this);
        jhVar.d = new ih(jhVar);
        int i = 6;
        i86 i86Var = new i86(i, this);
        this.c = i86Var;
        kf1 kf1Var = new kf1(t06Var.f);
        ArrayList arrayList = (ArrayList) kf1Var.X;
        ArrayList arrayList2 = (ArrayList) kf1Var.Y;
        ArrayList arrayList3 = (ArrayList) kf1Var.W;
        ArrayList arrayList4 = (ArrayList) kf1Var.Z;
        at3 at3Var = t06Var.b;
        Object obj = at3Var.n.a.get(d99.a);
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            arrayList2.add(new ba5(16));
            arrayList4.add(new ba5(17));
        }
        int i2 = 0;
        kf1Var.n(new hi(i2), m26.a(Uri.class));
        int i3 = 3;
        kf1Var.n(new hi(i3), m26.a(Integer.class));
        arrayList3.add(new ch5(new ug(0), m26.a(ko7.class)));
        kf1Var.p(new mt(i2), m26.a(ko7.class));
        kf1Var.p(new mt(4), m26.a(ko7.class));
        kf1Var.p(new mt(9), m26.a(ko7.class));
        kf1Var.p(new mt(i), m26.a(Drawable.class));
        yx2 yx2Var = ns3.a;
        Object obj2 = at3Var.n.a.get(ns3.a);
        int iIntValue = ((Number) (obj2 == null ? 4 : obj2)).intValue();
        int i4 = fl6.a;
        el6 el6Var = new el6(iIntValue);
        Object obj3 = at3Var.n.a.get(ns3.c);
        boolean zBooleanValue = ((Boolean) (obj3 == null ? Boolean.TRUE : obj3)).booleanValue();
        int i5 = 1;
        Object obj4 = xw2.a;
        if (zBooleanValue) {
            Object obj5 = at3Var.n.a.get(ns3.b);
            if (((xw2) (obj5 == null ? obj4 : obj5)).equals(obj4)) {
                arrayList4.add(new bj1(new e07(el6Var), i5));
            }
        }
        Object obj6 = at3Var.n.a.get(ns3.b);
        arrayList4.add(new bj1(new f40(el6Var, (xw2) (obj6 != null ? obj6 : obj4)), i5));
        kf1Var.n(new hi(i5), m26.a(File.class));
        kf1Var.p(new mt(8), m26.a(ko7.class));
        kf1Var.p(new mt(i3), m26.a(ByteBuffer.class));
        kf1Var.n(new hi(4), m26.a(String.class));
        int i6 = 2;
        kf1Var.n(new hi(i6), m26.a(aj5.class));
        arrayList3.add(new ch5(new ug(1), m26.a(ko7.class)));
        arrayList3.add(new ch5(new ug(2), m26.a(ko7.class)));
        kf1Var.p(new mt(7), m26.a(ko7.class));
        kf1Var.p(new mt(i6), m26.a(byte[].class));
        kf1Var.p(new mt(5), m26.a(ko7.class));
        kf1Var.p(new mt(i5), m26.a(Bitmap.class));
        arrayList.add(new hs2(this, jhVar, i86Var));
        this.d = new cj1(n09.f(arrayList), n09.f((ArrayList) kf1Var.V), n09.f(arrayList3), n09.f(arrayList2), n09.f(arrayList4));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x017e  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b5 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:140:0x022c, B:142:0x023c, B:141:0x0230, B:143:0x0243, B:145:0x0247, B:148:0x0253, B:149:0x0258, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:175:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01bf A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:140:0x022c, B:142:0x023c, B:141:0x0230, B:143:0x0243, B:145:0x0247, B:148:0x0253, B:149:0x0258, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:175:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:134:0x0213  */
    /* JADX WARN: Code duplicated, block: B:137:0x021d A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:140:0x022c, B:142:0x023c, B:141:0x0230, B:143:0x0243, B:145:0x0247, B:148:0x0253, B:149:0x0258, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:175:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:139:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0230 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:140:0x022c, B:142:0x023c, B:141:0x0230, B:143:0x0243, B:145:0x0247, B:148:0x0253, B:149:0x0258, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:175:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0243 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:140:0x022c, B:142:0x023c, B:141:0x0230, B:143:0x0243, B:145:0x0247, B:148:0x0253, B:149:0x0258, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:175:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0247 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:140:0x022c, B:142:0x023c, B:141:0x0230, B:143:0x0243, B:145:0x0247, B:148:0x0253, B:149:0x0258, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:175:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0253 A[Catch: all -> 0x003f, TRY_ENTER, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:140:0x022c, B:142:0x023c, B:141:0x0230, B:143:0x0243, B:145:0x0247, B:148:0x0253, B:149:0x0258, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:175:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:158:0x026d A[Catch: all -> 0x027a, TRY_LEAVE, TryCatch #2 {all -> 0x027a, blocks: (B:156:0x0269, B:158:0x026d, B:163:0x027c, B:164:0x0282), top: B:170:0x0269 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x027c A[Catch: all -> 0x027a, TRY_ENTER, TryCatch #2 {all -> 0x027a, blocks: (B:156:0x0269, B:158:0x026d, B:163:0x027c, B:164:0x0282), top: B:170:0x0269 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a5, code lost:
    
        if (r1.a(r9) == r14) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, w06] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25, types: [ct3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [sv4] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object, sv4] */
    /* JADX WARN: Type inference failed for: r3v18, types: [ct3] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.Object, sv4] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, sv4] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13, types: [ct3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, sv4] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [ct3] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ct3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v9, types: [ct3] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ct3] */
    /* JADX WARN: Type inference failed for: r5v1, types: [u46] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r6v13, types: [z83] */
    /* JADX WARN: Type inference failed for: r6v8, types: [z83] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v19 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ct3 r18, int r19, defpackage.sp1 r20) {
        /*
            Method dump skipped, instruction units count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w06.a(ct3, int, sp1):java.lang.Object");
    }

    public final Object b(ct3 ct3Var, sp1 sp1Var) {
        return ((ct3Var.c instanceof pb3) || (ct3Var.o instanceof i16) || ((ic4) gx9.b(ct3Var, ft3.e)) != null) ? l69.d(new zx5(this, ct3Var, null, 2), sp1Var) : a(ct3Var, 1, sp1Var);
    }

    public final b16 c() {
        return (b16) this.a.d.getValue();
    }

    public final void d(tt2 tt2Var, j87 j87Var, sv4 sv4Var) {
        ct3 ct3Var = tt2Var.b;
        lr3 lr3Var = tt2Var.a;
        if (!(j87Var instanceof pb3)) {
            if (j87Var != null) {
            }
            sv4Var.getClass();
            ct3Var.getClass();
        }
        ((n45) gx9.b(ct3Var, ft3.a)).getClass();
        j87Var.onError(lr3Var);
        sv4Var.getClass();
        ct3Var.getClass();
    }
}
