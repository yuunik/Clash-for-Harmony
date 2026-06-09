package androidx.compose.ui.text.input;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class TextInputServiceAndroid implements PlatformTextInputService {
    public final Lazy baseInputConnection$delegate;
    public Rect focusedRect;
    public ComponentActivity$$ExternalSyntheticLambda0 frameCallback;
    public final ArrayList ics;
    public ImeOptions imeOptions;
    public final Executor inputCommandProcessorExecutor;
    public final InputMethodManagerImpl inputMethodManager;
    public Function1 onEditCommand;
    public Function1 onImeActionPerformed;
    public final PlatformTextInputPluginRegistryImpl.AdapterInput platformTextInput;
    public TextFieldValue state;
    public final MutableVector textInputCommandQueue;
    public final View view;

    public enum TextInputCommand {
        StartInput,
        StopInput,
        ShowKeyboard,
        HideKeyboard
    }

    public TextInputServiceAndroid(AndroidComposeView androidComposeView, PlatformTextInputPluginRegistryImpl.AdapterInput adapterInput) {
        InputMethodManagerImpl inputMethodManagerImpl = new InputMethodManagerImpl(androidComposeView);
        final Choreographer choreographer = Choreographer.getInstance();
        Executor executor = new Executor() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                choreographer.postFrameCallback(new TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1(runnable, 0));
            }
        };
        this.view = androidComposeView;
        this.inputMethodManager = inputMethodManagerImpl;
        this.platformTextInput = adapterInput;
        this.inputCommandProcessorExecutor = executor;
        this.onEditCommand = SaversKt$ColorSaver$2.INSTANCE$25;
        this.onImeActionPerformed = SaversKt$ColorSaver$2.INSTANCE$26;
        this.state = new TextFieldValue("", TextRange.Zero, 4);
        this.imeOptions = ImeOptions.Default;
        this.ics = new ArrayList();
        this.baseInputConnection$delegate = Utf8.lazy(3, new LayoutNode$_foldedChildren$1(27, this));
        this.textInputCommandQueue = new MutableVector(new TextInputCommand[16]);
    }

    public final void sendInputCommand(TextInputCommand textInputCommand) {
        this.textInputCommandQueue.add(textInputCommand);
        if (this.frameCallback == null) {
            ComponentActivity$$ExternalSyntheticLambda0 componentActivity$$ExternalSyntheticLambda0 = new ComponentActivity$$ExternalSyntheticLambda0(7, this);
            this.inputCommandProcessorExecutor.execute(componentActivity$$ExternalSyntheticLambda0);
            this.frameCallback = componentActivity$$ExternalSyntheticLambda0;
        }
    }
}
