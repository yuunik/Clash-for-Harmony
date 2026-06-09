package androidx.compose.ui.graphics.vector;

import android.graphics.Path;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPathMeasure;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.drawscope.Stroke;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class PathComponent extends VNode {
    public Brush fill;
    public float fillAlpha = 1.0f;
    public boolean isPathDirty;
    public boolean isStrokeDirty;
    public boolean isTrimPathDirty;
    public final PathParser parser;
    public final AndroidPath path;
    public List pathData;
    public final Lazy pathMeasure$delegate;
    public final AndroidPath renderPath;
    public Brush stroke;
    public float strokeAlpha;
    public int strokeLineCap;
    public int strokeLineJoin;
    public float strokeLineMiter;
    public float strokeLineWidth;
    public Stroke strokeStyle;
    public float trimPathEnd;
    public float trimPathOffset;
    public float trimPathStart;

    public PathComponent() {
        int i = VectorKt.$r8$clinit;
        this.pathData = EmptyList.INSTANCE;
        this.strokeAlpha = 1.0f;
        this.strokeLineCap = 0;
        this.strokeLineJoin = 0;
        this.strokeLineMiter = 4.0f;
        this.trimPathEnd = 1.0f;
        this.isPathDirty = true;
        this.isStrokeDirty = true;
        this.isTrimPathDirty = true;
        this.path = Matrix.Path();
        this.renderPath = Matrix.Path();
        this.pathMeasure$delegate = Utf8.lazy(3, ShapesKt$LocalShapes$1.INSTANCE$21);
        this.parser = new PathParser();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 ??, still in use, count: 1, list:
          (r1v1 ?? I:androidx.compose.ui.graphics.drawscope.Stroke) from 0x005d: IPUT 
          (r1v1 ?? I:androidx.compose.ui.graphics.drawscope.Stroke)
          (r14v0 'this' ?? I:androidx.compose.ui.graphics.vector.PathComponent A[IMMUTABLE_TYPE, THIS])
         (LINE:94) androidx.compose.ui.graphics.vector.PathComponent.strokeStyle androidx.compose.ui.graphics.drawscope.Stroke
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void draw(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 ??, still in use, count: 1, list:
          (r1v1 ?? I:androidx.compose.ui.graphics.drawscope.Stroke) from 0x005d: IPUT 
          (r1v1 ?? I:androidx.compose.ui.graphics.drawscope.Stroke)
          (r14v0 'this' ?? I:androidx.compose.ui.graphics.vector.PathComponent A[IMMUTABLE_TYPE, THIS])
         (LINE:94) androidx.compose.ui.graphics.vector.PathComponent.strokeStyle androidx.compose.ui.graphics.drawscope.Stroke
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:88)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
        */

    public final String toString() {
        return this.path.toString();
    }

    public final void updateRenderPath() {
        Path path;
        AndroidPath androidPath = this.renderPath;
        androidPath.reset();
        boolean z = this.trimPathStart == 0.0f;
        AndroidPath androidPath2 = this.path;
        if (z) {
            if (this.trimPathEnd == 1.0f) {
                androidx.compose.ui.graphics.Path.m278addPathUv8p0NA$default(androidPath, androidPath2);
                return;
            }
        }
        Lazy lazy = this.pathMeasure$delegate;
        AndroidPathMeasure androidPathMeasure = (AndroidPathMeasure) lazy.getValue();
        if (androidPath2 != null) {
            androidPathMeasure.getClass();
            path = androidPath2.internalPath;
        } else {
            path = null;
        }
        androidPathMeasure.internalPathMeasure.setPath(path, false);
        float length = ((AndroidPathMeasure) lazy.getValue()).internalPathMeasure.getLength();
        float f = this.trimPathStart;
        float f2 = this.trimPathOffset;
        float f3 = ((f + f2) % 1.0f) * length;
        float f4 = ((this.trimPathEnd + f2) % 1.0f) * length;
        if (f3 <= f4) {
            ((AndroidPathMeasure) lazy.getValue()).getSegment(f3, f4, androidPath);
        } else {
            ((AndroidPathMeasure) lazy.getValue()).getSegment(f3, length, androidPath);
            ((AndroidPathMeasure) lazy.getValue()).getSegment(0.0f, f4, androidPath);
        }
    }
}
